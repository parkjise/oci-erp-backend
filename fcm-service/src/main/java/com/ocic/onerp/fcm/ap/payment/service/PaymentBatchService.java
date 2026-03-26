/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchService.java
 * 설명        : 지급처리(일괄) 서비스
 * 변경이력    :
 * - 2026.02.26 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchSaveRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchDetailResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchListResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.PaymentBatchMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentBatchService {

    private final PaymentBatchMapper paymentBatchMapper;
    private final ApPaymentService apPaymentService;

    /**
     * 지급처리(일괄) 목록 조회
     */
    @Transactional(readOnly = true)
    public List<PaymentBatchListResponse> selectPaymentBatchInqireList(PaymentBatchSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return paymentBatchMapper.selectPaymentBatchInqireList(request);
    }

    /**
     * 지급처리(일괄) 상세 목록 조회
     */
    @Transactional(readOnly = true)
    public List<PaymentBatchDetailResponse> selectPaymentBatchDetailList(PaymentBatchSrchRequest request) {
        if (request == null || request.getAsPayTempId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return paymentBatchMapper.selectPaymentBatchDetailList(request);
    }

    /**
     * 지급처리(일괄) 헤더 저장
     */
    @Transactional
    public void savePaymentBatchHder(PaymentBatchSaveRequest request) {
        if (request == null || request.getHeaderList() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        for (PaymentBatchListResponse header : request.getHeaderList()) {
            String rowStatus = header.getRowStatus();
            if ("C".equals(rowStatus)) {
                paymentBatchMapper.insertPaymentBatchHder(header);
            } else if ("U".equals(rowStatus)) {
                paymentBatchMapper.updatePaymentBatchHder(header);
            } else if ("D".equals(rowStatus)) {
                paymentBatchMapper.deletePaymentBatchHder(header.getPayTempId());
            }
        }
    }

    /**
     * 지급 배치 임시 데이터 생성
     */
    @Transactional
    public Map<String, Object> callCrtPaymentBatchT(Map<String, Object> params) {
        return apPaymentService.crtBatchPayT(params);
    }

    /**
     * 지급 배치 임시 데이터 삭제
     */
    @Transactional
    public Map<String, Object> callDelPaymentBatchT(Map<String, Object> params) {
        return apPaymentService.delBatchPayT(params);
    }

    /**
     * 지급내역 삭제
     */
    @Transactional
    public void callDelApPayMain(Map<String, Object> params) {
        String officeId = (String) params.get("pOfficeId");
        String paymentId = String.valueOf(params.get("pPaymentId"));
        String lang = (String) params.get("pLang");
        String gCurr = (String) params.get("pGCurr");
        String userId = (String) params.get("pUserId");
        String clientInfo = (String) params.get("pClientInfo");
        String screen = (String) params.get("pScreen");

        apPaymentService.delApPayMain(officeId, paymentId, lang, gCurr, userId, clientInfo, screen);
    }

    /**
     * 지급 배치 확정 처리
     */
    @Transactional
    public Map<String, Object> callCrtPaymentBatch(Map<String, Object> params) {
        return apPaymentService.crtBatchPay(params);
    }

    /**
     * 사원 부서 코드 조회
     */
    public String getEmpDeptCode(Map<String, Object> params) {
        return paymentBatchMapper.getEmpDeptCode(params);
    }

    /**
     * 귀속 부서 조회
     */
    public String getPssnDept(Map<String, Object> params) {
        return paymentBatchMapper.getPssnDept(params);
    }

    /**
     * DVS 코드 조회
     */
    public String getDvsCode(Map<String, Object> params) {
        return paymentBatchMapper.getDvsCode(params);
    }

    /**
     * 조직 코드 조회
     */
    public String getOrgCode(Map<String, Object> params) {
        return paymentBatchMapper.getOrgCode(params);
    }

    /**
     * 공통 코드 명 조회
     */
    public String getCmetcName(Map<String, Object> params) {
        return paymentBatchMapper.getCmetcName(params);
    }

    /**
     * 계정 명 조회
     */
    public String getAccName(Map<String, Object> params) {
        return paymentBatchMapper.getAccName(params);
    }

    /**
     * 기본 은행 데이터 조회
     */
    public Map<String, Object> getCmbankData(Map<String, Object> params) {
        return paymentBatchMapper.getCmbankData(params);
    }

    /**
     * 지급 그룹 계정 코드 조회
     */
    public String getPayGroupAccCode(Map<String, Object> params) {
        return paymentBatchMapper.getPayGroupAccCode(params);
    }

    /**
     * 어음 번호 데이터 조회
     */
    public Map<String, Object> getCrtNoteNumData(Map<String, Object> params) {
        return paymentBatchMapper.getCrtNoteNumData(params);
    }

    /**
     * 결재 승인 정보 조회
     */
    public Map<String, Object> selectApprConfmInfo(Map<String, Object> params) {
        return paymentBatchMapper.selectApprConfmInfo(params);
    }
}
