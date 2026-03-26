/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MaturityDateConfirmService.java (fcm-service)
 * 설명        : 만기일자확정 입력 서비스
 * 변경이력    :
 * - 2026.03.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmSaveRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmSaveRequest.MaturityDateConfirmItemRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.MaturityDateConfirmSrchRequest;
import com.ocic.onerp.tr.notes.notespayable.mapper.MaturityDateConfirmMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 만기일자확정 입력 서비스
 *
 * <pre>
 * 주요 기능:
 *   - 만기일자확정 목록 조회 (사무소, 발행일자, 사업부, 매입구분, 지급방법, 등록/취소 구분)
 *   - 만기일자확정 일괄 저장 (선택된 행의 MATURE_DATE, MATURE_DATE_CONFIRM UPDATE)
 *
 * 비즈니스 로직:
 *   - asChkYn = 'Y' : 미확정(MATURE_DATE_CONFIRM = 'N') 건 조회 (등록 모드)
 *   - asChkYn = 'N' : 확정(MATURE_DATE_CONFIRM = 'Y') 건 조회 (취소 모드)
 *   - 저장 후 자동 재조회는 프론트엔드에서 처리
 * </pre>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MaturityDateConfirmService {

    private final SecurityContextUtils securityContextUtils;
    private final MaturityDateConfirmMapper maturityDateConfirmMapper;

    /**
     * 만기일자확정 목록 조회
     *
     * @param request 검색 조건 (사무소 ID, 발행일자, 사업부, 매입구분, 지급방법, 등록/취소 구분)
     * @return 지급어음 만기일자 목록
     */
    @Transactional(readOnly = true)
    public List<MaturityDateConfirmResponse> selectMaturityDateConfirmList(MaturityDateConfirmSrchRequest request) {
        if (request == null || request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        if (request.getAsIssuDe() == null || request.getAsIssuDe().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return maturityDateConfirmMapper.selectMaturityDateConfirmList(request);
    }

    /**
     * 만기일자확정 일괄 저장
     *
     * <pre>
     * - 전달받은 목록의 각 항목에 대해 CTR_NOTE_PAYABLE UPDATE
     * - 변경 컬럼: MATURE_DATE, MATURE_DATE_CONFIRM, LAST_UPDATE_DATE, LAST_UPDATED_BY
     * - 저장 후 프론트엔드에서 자동 재조회를 수행 (구소스 ue_save → ue_retrieve 패턴 동일)
     * </pre>
     *
     * @param request 저장 요청 (지급어음 ID, 만기일자, 확정여부 목록)
     */
    @Transactional
    public void saveMaturityDateConfirmList(MaturityDateConfirmSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String currentUser = getCurrentUser();

        for (MaturityDateConfirmItemRequest item : request.getList()) {
            if (item.getNotePayableId() == null) {
                throw new OnerpBizException(ErrorCode.INVALID_INPUT);
            }
            // 현재 로그인 사용자를 최종수정자로 세팅
            item.setLastUpdatedBy(currentUser);
            maturityDateConfirmMapper.saveMaturityDateConfirm(item);
        }
    }

    /**
     * 현재 로그인 사용자 코드 조회
     *
     * @return 현재 사용자 코드 (없으면 "SYSTEM")
     */
    private String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode()
                .orElse("SYSTEM");
    }
}
