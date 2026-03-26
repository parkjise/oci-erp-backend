/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocBoxService.java (appr-service)
 * 설명        : 결재 문서함 관리 서비스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Enums, Clean Code, Javadoc)
 */
package com.ocic.onerp.appr.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.appr.dto.AppDocBoxDto;
import com.ocic.onerp.appr.dto.AppDocBoxUserDto;
import com.ocic.onerp.appr.enums.RowStatus;
import com.ocic.onerp.appr.mapper.AppDocBoxMapper;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 결재 문서함(부서함, 개인함 등)의 관리 기능을 제공하는 서비스 클래스입니다.
 * 문서함의 생성, 조회, 수정, 삭제 및 문서함별 사용자 권한 구성을 담당합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AppDocBoxService {

    private final AppDocBoxMapper appDocBoxMapper;

    /**
     * 검색 조건에 맞는 문서함 목록을 조회합니다.
     * 
     * @param request 검색 조건 (문서함 명, 사용여부 등)
     * @return 문서함 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocBoxDto> selectAppDocBoxList(AppDocBoxDto request) {
        return appDocBoxMapper.selectAppDocBoxList(request);
    }

    /**
     * 문서함 ID로 문서함의 상세 정보를 조회합니다.
     * 
     * @param docBoxId 문서함 ID
     * @return 문서함 상세 정보
     * @throws OnerpBizException 문서함이 존재하지 않을 경우 발생
     */
    @Transactional(readOnly = true)
    public AppDocBoxDto selectAppDocBoxDetail(Long docBoxId) {
        return Optional.ofNullable(appDocBoxMapper.selectAppDocBoxDetail(docBoxId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));
    }

    /**
     * 문서함 정보를 저장합니다 (등록, 수정 또는 삭제).
     * RowStatus에 따라 처리를 분기하며, 등록 시 자동 채번된 ID를 반환합니다.
     * 
     * @param appDocBox 저장할 문서함 정보
     * @return 저장된 문서함 ID (삭제 시 null)
     * @throws OnerpBizException 필수 입력값 누락 시 발생
     */
    @Transactional
    public Long saveAppDocBox(AppDocBoxDto appDocBox) {
        if (appDocBox == null) throw new OnerpBizException(ErrorCode.INVALID_INPUT);

        RowStatus status = Optional.ofNullable(RowStatus.of(appDocBox.getRowStatus()))
                .orElse((appDocBox.getDocBoxId() == null || appDocBox.getDocBoxId() == 0) ? RowStatus.CREATE : RowStatus.UPDATE);

        if (status == RowStatus.DELETE) {
            deleteAppDocBox(appDocBox.getDocBoxId());
            return null;
        }

        if (status == RowStatus.CREATE) {
            appDocBoxMapper.insertAppDocBox(appDocBox);
        } else {
            appDocBoxMapper.updateAppDocBox(appDocBox);
        }

        return appDocBox.getDocBoxId();
    }

    /**
     * 문서함을 삭제합니다.
     * 문서함에 매핑된 사용자 권한 정보도 함께 삭제됩니다.
     * 
     * @param docBoxId 문서함 ID
     * @throws OnerpBizException docBoxId가 null일 경우 발생
     */
    @Transactional
    public void deleteAppDocBox(Long docBoxId) {
        if (docBoxId == null) throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        appDocBoxMapper.deleteAppDocBoxUsers(docBoxId);
        appDocBoxMapper.deleteAppDocBox(docBoxId);
    }

    /**
     * 특정 문서함에 권한이 부여된 사용자 목록을 조회합니다.
     * 
     * @param docBoxId 문서함 ID
     * @return 문서함 권한 사용자 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocBoxUserDto> selectAppDocBoxUserList(Long docBoxId) {
        return appDocBoxMapper.selectAppDocBoxUserList(docBoxId);
    }

    /**
     * 문서함의 권한 사용자를 저장합니다.
     * 기존 권한 사용자를 모두 삭제하고, 요청된 사용자 목록으로 재등록합니다 (Full Update).
     * 
     * @param docBoxId 문서함 ID
     * @param users 권한을 부여할 사용자 목록
     * @throws OnerpBizException docBoxId가 null일 경우 발생
     */
    @Transactional
    public void saveAppDocBoxUsers(Long docBoxId, List<AppDocBoxUserDto> users) {
        if (docBoxId == null) throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        
        appDocBoxMapper.deleteAppDocBoxUsers(docBoxId);
        
        if (users != null && !users.isEmpty()) {
            users.forEach(user -> {
                user.setDocBoxId(docBoxId);
                appDocBoxMapper.insertAppDocBoxUser(user);
            });
        }
    }
}
