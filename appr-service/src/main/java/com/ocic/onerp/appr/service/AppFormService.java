/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppFormService.java (appr-service)
 * 설명        : 결재 양식 관리 서비스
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

import com.ocic.onerp.appr.dto.AppFormDto;
import com.ocic.onerp.appr.dto.AppFormReceiverDto;
import com.ocic.onerp.appr.enums.RowStatus;
import com.ocic.onerp.appr.mapper.AppFormMapper;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 결재 양식(AppForm)의 관리 기능을 담당하는 서비스 클래스입니다.
 * 양식의 등록, 수정, 복사, 삭제 및 수신자 설정 기능을 제공합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AppFormService {

    private final AppFormMapper appFormMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 기존 양식을 복사하여 새로운 양식을 생성합니다.
     * 원본 양식의 내용을 유지하되, 일부 메타데이터(제목, 작성자 등)는 초기화됩니다.
     * 
     * @param formId 복사할 원본 양식 ID
     * @return 생성된 새 양식 ID
     * @throws OnerpBizException 원본 양식이 존재하지 않을 경우 발생
     */
    @Transactional
    public Long copyAppForm(Long formId) {
        AppFormDto sourceForm = Optional.ofNullable(appFormMapper.selectAppFormDetail(formId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        // 복사본 데이터 준비
        sourceForm.setFormId(null); // ID 초기화 (Auto Increment)
        sourceForm.setFormName(sourceForm.getFormName() + " (복사본)");
        sourceForm.setCreatedBy(securityContextUtils.getCurrentEmpCode().orElse("SYSTEM"));
        
        // 메타데이터 초기화
        sourceForm.setCreatedAt(null);
        sourceForm.setUpdatedBy(null);
        sourceForm.setUpdatedAt(null);
        
        // RowStatus를 CREATE로 설정하여 저장 호출
        sourceForm.setRowStatus(RowStatus.CREATE.getCode());

        // 신규 등록
        return saveAppForm(sourceForm);
    }

    /**
     * 검색 조건에 맞는 양식 목록을 조회합니다.
     * 
     * @param request 검색 조건 (양식명, 사용여부 등)
     * @return 양식 목록
     */
    @Transactional(readOnly = true)
    public List<AppFormDto> selectAppFormList(AppFormDto request) {
        return appFormMapper.selectAppFormList(request);
    }

    /**
     * 양식 ID로 양식의 상세 정보를 조회합니다.
     * 
     * @param formId 양식 ID
     * @return 양식 상세 정보
     * @throws OnerpBizException 양식이 존재하지 않을 경우 발생
     */
    @Transactional(readOnly = true)
    public AppFormDto selectAppFormDetail(Long formId) {
        return Optional.ofNullable(appFormMapper.selectAppFormDetail(formId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));
    }

    /**
     * 특정 양식에 설정된 수신자 목록을 조회합니다.
     * 
     * @param formId 양식 ID
     * @return 수신자 목록
     */
    @Transactional(readOnly = true)
    public List<AppFormReceiverDto> selectAppFormReceiverList(Long formId) {
        return appFormMapper.selectAppFormReceiverList(formId);
    }

    /**
     * 양식 정보를 저장합니다 (등록, 수정 또는 삭제).
     * RowStatus 값에 따라 적절한 데이터베이스 작업을 수행합니다.
     * 
     * @param appForm 저장할 양식 정보
     * @return 저장된 양식 ID (삭제 시 null 반환)
     * @throws OnerpBizException 필수 입력값 누락 시 발생
     */
    @Transactional
    public Long saveAppForm(AppFormDto appForm) {
        if (appForm == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        RowStatus status = Optional.ofNullable(RowStatus.of(appForm.getRowStatus()))
                .orElse((appForm.getFormId() == null || appForm.getFormId() == 0) ? RowStatus.CREATE : RowStatus.UPDATE);

        if (status == RowStatus.DELETE) {
            deleteAppForm(appForm.getFormId());
            return null;
        }

        Long formId = processFormMaster(appForm, status);
        
        // 수신결재자 목록 동기화 (삭제 후 재등록)
        syncFormReceivers(appForm, formId);

        return formId;
    }

    /**
     * 양식을 삭제합니다 (단건).
     * 양식에 연결된 수신자 정보도 함께 삭제됩니다.
     * 
     * @param formId 양식 ID
     * @throws OnerpBizException formId가 null일 경우 발생
     */
    @Transactional
    public void deleteAppForm(Long formId) {
        if (formId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        appFormMapper.deleteAppFormReceivers(formId); // 수신결재자 삭제 Cascade
        appFormMapper.deleteAppForm(formId);
    }

    /**
     * 양식 마스터 데이터의 등록 또는 수정을 처리합니다.
     * 
     * @param appForm 양식 DTO
     * @param status 상태 (Create/Update)
     * @return 처리된 양식 ID
     */
    private Long processFormMaster(AppFormDto appForm, RowStatus status) {
        if (status == RowStatus.CREATE) {
            appFormMapper.insertAppForm(appForm);
        } else {
            appFormMapper.updateAppForm(appForm);
        }
        return appForm.getFormId();
    }

    /**
     * 양식의 수신자 목록을 동기화합니다.
     * 기존 수신자를 삭제하고 현재 요청된 목록으로 재등록합니다.
     * 
     * @param appForm 양식 DTO
     * @param formId 양식 ID
     */
    private void syncFormReceivers(AppFormDto appForm, Long formId) {
        // 기존 수신자 삭제
        appFormMapper.deleteAppFormReceivers(formId);

        if (appForm.getReceiverList() != null && !appForm.getReceiverList().isEmpty()) {
            AtomicInteger sortOrder = new AtomicInteger(1);
            String creator = appForm.getCreatedBy(); // Parent creator context
            
            appForm.getReceiverList().forEach(receiver -> {
                receiver.setFormId(formId);
                receiver.setSortOrder(sortOrder.getAndIncrement());
                receiver.setCreatedBy(creator);
                // Note: Mapper might support batch insert or single insert
                // Assuming batch insert is supported by `insertAppFormReceivers` accepting List
            });
            appFormMapper.insertAppFormReceivers(appForm.getReceiverList());
        }
    }
}
