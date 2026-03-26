/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppApprovalLineService.java (appr-service)
 * 설명        : 즐겨찾기 결재선 관리 서비스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Enums, Clean Code, Javadoc)
 */
package com.ocic.onerp.appr.service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.appr.dto.AppApprovalLineDto;
import com.ocic.onerp.appr.dto.AppApprovalLineUserDto;
import com.ocic.onerp.appr.enums.RowStatus;
import com.ocic.onerp.appr.mapper.AppApprovalLineMapper;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 사용자가 자주 사용하는 결재선(즐겨찾기 결재선)을 관리하는 서비스 클래스입니다.
 * 개인별 결재선 목록 조회, 상세 조회, 저장 및 삭제 기능을 제공합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AppApprovalLineService {

    private final AppApprovalLineMapper appApprovalLineMapper;

    /**
     * 사용자의 즐겨찾기 결재선 목록을 조회합니다.
     * 
     * @param userGuid 사용자 GUID
     * @param lineName 결재선 명칭 검색어 (Optional)
     * @return 즐겨찾기 결재선 목록
     */
    @Transactional(readOnly = true)
    public List<AppApprovalLineDto> selectMyApprovalLineList(String userGuid, String lineName) {
        AppApprovalLineDto param = AppApprovalLineDto.builder()
                .ownerGuid(userGuid)
                .lineName(lineName)
                .build();
        return appApprovalLineMapper.selectApprovalLineList(param);
    }

    /**
     * 결재선 ID로 상세 정보를 조회합니다.
     * 결재선 마스터 정보와 하위 결재자 목록을 함께 반환합니다.
     * 
     * @param lineId 결재선 ID
     * @return 결재선 상세 정보 (결재자 목록 포함)
     * @throws OnerpBizException 결재선이 존재하지 않을 경우 발생
     */
    @Transactional(readOnly = true)
    public AppApprovalLineDto selectApprovalLineDetail(Long lineId) {
        AppApprovalLineDto line = Optional.ofNullable(appApprovalLineMapper.selectApprovalLineDetail(lineId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        AppApprovalLineUserDto searchParam = AppApprovalLineUserDto.builder()
                .lineId(lineId)
                .build();
        
        List<AppApprovalLineUserDto> approvers = appApprovalLineMapper.selectApprovalLineUserList(searchParam);
        line.setApprovers(approvers);

        return line;
    }

    /**
     * 즐겨찾기 결재선을 저장합니다 (등록, 수정 또는 삭제).
     * 마스터 데이터와 상세 결재자 데이터를 트랜잭션 내에서 처리합니다.
     * 
     * @param lineDto 저장할 결재선 정보
     * @return 저장된 결재선 ID
     * @throws OnerpBizException 입력값이 유효하지 않을 경우 발생
     */
    @Transactional
    public Long saveApprovalLine(AppApprovalLineDto lineDto) {
        if (lineDto == null) throw new OnerpBizException(ErrorCode.INVALID_INPUT);

        RowStatus status = Optional.ofNullable(RowStatus.of(lineDto.getRowStatus()))
                .orElse((lineDto.getLineId() == null || lineDto.getLineId() == 0) ? RowStatus.CREATE : RowStatus.UPDATE);

        if (status == RowStatus.DELETE) {
            deleteApprovalLine(lineDto.getLineId());
            return null;
        }

        Long lineId = processLineMaster(lineDto, status);
        saveLineDetails(lineDto, lineId);

        return lineId;
    }

    /**
     * 결재선의 명칭만 별도로 수정합니다.
     * 
     * @param lineDto 결재선 정보 (ID, 변경할 명칭 포함)
     */
    @Transactional
    public void updateLineName(AppApprovalLineDto lineDto) {
        if (lineDto == null || lineDto.getLineId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        appApprovalLineMapper.updateApprovalLineName(lineDto);
    }

    /**
     * 결재선을 삭제합니다.
     * 하위 결재자 정보를 먼저 삭제한 후 마스터 정보를 삭제합니다.
     * 
     * @param lineId 결재선 ID
     */
    private void deleteApprovalLine(Long lineId) {
        appApprovalLineMapper.deleteApprovalLineUsers(lineId);
        appApprovalLineMapper.deleteApprovalLine(lineId);
    }

    /**
     * 결재선 마스터 정보의 등록 또는 수정을 처리합니다.
     * 
     * @param lineDto 결재선 DTO
     * @param status 상태 (Create/Update)
     * @return 결재선 ID
     */
    private Long processLineMaster(AppApprovalLineDto lineDto, RowStatus status) {
        if (status == RowStatus.CREATE) {
            appApprovalLineMapper.insertApprovalLine(lineDto);
        } else {
            appApprovalLineMapper.updateApprovalLine(lineDto);
            // 수정 시 자식 데이터 재입력을 위해 삭제 (Full Update 전략)
            appApprovalLineMapper.deleteApprovalLineUsers(lineDto.getLineId());
        }
        return lineDto.getLineId();
    }

    /**
     * 결재선에 포함된 결재자 상세 정보를 저장합니다.
     * 
     * @param lineDto 결재선 DTO
     * @param lineId 결재선 ID
     */
    private void saveLineDetails(AppApprovalLineDto lineDto, Long lineId) {
        if (lineDto.getApprovers() == null || lineDto.getApprovers().isEmpty()) return;

        AtomicInteger order = new AtomicInteger(1);
        lineDto.getApprovers().forEach(approver -> {
            approver.setLineId(lineId);
            if (approver.getApproverOrder() == null || approver.getApproverOrder() == 0) {
                approver.setApproverOrder(order.getAndIncrement());
            }
            appApprovalLineMapper.insertApprovalLineUser(approver);
        });
    }
}
