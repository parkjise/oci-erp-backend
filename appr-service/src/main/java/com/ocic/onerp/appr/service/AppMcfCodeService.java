package com.ocic.onerp.appr.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.ocic.onerp.appr.dto.AppMcfCodeDto;
import com.ocic.onerp.appr.dto.AppMcfCodeTreeDto;
import com.ocic.onerp.appr.mapper.AppMcfCodeMapper;

@Slf4j
@Service
@RequiredArgsConstructor
public class AppMcfCodeService {

    private final AppMcfCodeMapper appMcfCodeMapper;

    /**
     * 전체 결재 레이아웃 코드를 조회하여 계층형(Tree) 구조로 반환한다.
     */
    @Transactional(readOnly = true)
    public List<AppMcfCodeTreeDto> selectMcfCodeTree() {
        List<AppMcfCodeDto> flatList = appMcfCodeMapper.selectMcfCodeAll();
        return buildTree(flatList);
    }

    /**
     * 부모-자식 관계의 평면 리스트를 트리 구조 배열로 변환하는 알고리즘
     */
    private List<AppMcfCodeTreeDto> buildTree(List<AppMcfCodeDto> flatList) {
        List<AppMcfCodeTreeDto> tree = new ArrayList<>();
        Map<String, AppMcfCodeTreeDto> map = new HashMap<>();

        // 1. 모든 노드를 Map에 담기
        for (AppMcfCodeDto dto : flatList) {
            AppMcfCodeTreeDto treeDto = AppMcfCodeTreeDto.builder()
                    .key(dto.getMcfCode())
                    .title(dto.getMcfCodeName() != null ? dto.getMcfCodeName() : dto.getMcfCodeId())
                    .parentKey(dto.getMcfParentCode())
                    .data(dto)
                    .children(new ArrayList<>())
                    .build();
            map.put(dto.getMcfCode(), treeDto);
        }

        // 2. 부모를 찾아서 자식 목록에 추가하기
        for (AppMcfCodeDto dto : flatList) {
            AppMcfCodeTreeDto node = map.get(dto.getMcfCode());
            String parentCode = dto.getMcfParentCode();

            if (parentCode == null || parentCode.trim().isEmpty() || parentCode.equals("RO") || parentCode.equals("ROOT")) {
                // 루트 노드인 경우
                node.setLevel(1);
                tree.add(node);
            } else {
                AppMcfCodeTreeDto parentNode = map.get(parentCode);
                if (parentNode != null) {
                    node.setLevel((parentNode.getLevel() != null ? parentNode.getLevel() : 1) + 1);
                    parentNode.getChildren().add(node);
                } else {
                    // 고아 노드 (부모가 DB에 존재하지 않음) - 루트성 노드로 취급
                    node.setLevel(1);
                    tree.add(node);
                }
            }
        }
        return tree;
    }

    /**
     * 특정 코드 상세 조회
     */
    @Transactional(readOnly = true)
    public AppMcfCodeDto selectMcfCodeDetail(String mcfCode) {
        return appMcfCodeMapper.selectMcfCode(mcfCode);
    }

    /**
     * 코드 등록 / 수정 (Upsert)
     */
    @Transactional
    public AppMcfCodeDto saveMcfCode(AppMcfCodeDto dto) {
        if ("C".equals(dto.getRowStatus()) || dto.getMcfCode() == null || dto.getMcfCode().isEmpty()) {
            // 신규 채번 및 등록
            String newCode = appMcfCodeMapper.generateNextMcfCode();
            dto.setMcfCode(newCode);
            appMcfCodeMapper.insertMcfCode(dto);
        } else {
            // 수정
            AppMcfCodeDto existing = appMcfCodeMapper.selectMcfCode(dto.getMcfCode());
            if (existing == null) {
                // 커스텀 예외 대신 표준 IllegalArgumentException 처리 (상황에 맞게)
                throw new IllegalArgumentException("해당 양식 코드를 찾을 수 없습니다: " + dto.getMcfCode());
            }
            appMcfCodeMapper.updateMcfCode(dto);
        }
        return dto;
    }

    @Transactional
    public void deleteMcfCode(String mcfCode) {
        log.info("Starting recursive delete for mcfCode: {}", mcfCode);
        recursiveDelete(mcfCode);
    }

    private void recursiveDelete(String mcfCode) {
        // 자식 노드들 조회 및 재귀 삭제 (Bottom-up 방식)
        List<AppMcfCodeDto> children = appMcfCodeMapper.selectMcfCodeListByParent(mcfCode);
        for (AppMcfCodeDto child : children) {
            recursiveDelete(child.getMcfCode());
        }

        // 본인 삭제
        appMcfCodeMapper.deleteMcfCode(mcfCode);
        log.debug("Deleted mcfCode: {}", mcfCode);
    }

    /**
     * 특정 노드와 그 하위 노드들을 모두 모바일용('M' 접두사)으로 복제한다.
     */
    @Transactional
    public void cloneToMobile(String sourceMcfCode) {
        log.info("Starting recursive mobile clone for source code: {}", sourceMcfCode);
        AppMcfCodeDto sourceDto = appMcfCodeMapper.selectMcfCode(sourceMcfCode);
        if (sourceDto == null) {
            throw new IllegalArgumentException("복제할 소스 양식 코드를 찾을 수 없습니다: " + sourceMcfCode);
        }

        // 최상위 노드 복제 시작 (부모는 기존 소스의 부모 유지)
        recursiveClone(sourceMcfCode, sourceDto.getMcfParentCode(), true);
    }

    private void recursiveClone(String sourceCode, String targetParentCode, boolean isTopLevel) {
        AppMcfCodeDto sourceDto = appMcfCodeMapper.selectMcfCode(sourceCode);
        if (sourceDto == null) return;

        // 1. 새로운 모바일 코드 생성 (M + 뒷 7자리)
        String mobileCode = toMobileCode(sourceCode);

        // 2. 이미 존재하는지 확인 (멱등성 보장 또는 에러 처리 - 여기선 덮어쓰지 않고 이미 있으면 패스하거나 로직 조정 가능)
        AppMcfCodeDto existing = appMcfCodeMapper.selectMcfCode(mobileCode);
        if (existing == null) {
            String newCodeName = isTopLevel ? sourceDto.getMcfCodeName() + " (Mobile)" : sourceDto.getMcfCodeName();
            
            // 3. 데이터 복제 및 저장
            AppMcfCodeDto newDto = sourceDto.toBuilder()
                    .mcfCode(mobileCode)
                    .mcfParentCode(targetParentCode)
                    .mcfCodeName(newCodeName)
                    .rowStatus("C")
                    .build();
            appMcfCodeMapper.insertMcfCode(newDto);
            log.debug("Cloned {} to {} (parent: {})", sourceCode, mobileCode, targetParentCode);
        } else {
            log.warn("Mobile code {} already exists, skipping insert and continuing for children", mobileCode);
        }

        // 4. 자식 노드들 조회 및 재귀 복제
        List<AppMcfCodeDto> children = appMcfCodeMapper.selectMcfCodeListByParent(sourceCode);
        for (AppMcfCodeDto child : children) {
            recursiveClone(child.getMcfCode(), mobileCode, false);
        }
    }

    private String toMobileCode(String originalCode) {
        if (originalCode == null || originalCode.isEmpty()) return "";
        String code = originalCode.trim();
        if (code.length() < 8) {
            return "M" + code;
        }
        // 8자리 제한: M + 2번째~8번째 글자
        return "M" + code.substring(1, 8);
    }
}
