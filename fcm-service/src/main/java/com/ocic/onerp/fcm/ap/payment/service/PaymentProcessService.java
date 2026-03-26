/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessService.java
 * 설명        : 지급처리 서비스 구현체
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.service;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentProcessSaveRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentProcessSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessDetailResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessHderResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessListResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.PaymentProcessMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class PaymentProcessService {

    private final PaymentProcessMapper paymentProcessMapper;
    private final ApPaymentService apPaymentService;

    /**
     * 지급처리 목록 조회
     */
    public List<PaymentProcessListResponse> selectPaymentProcessList(PaymentProcessSrchRequest request) {
        return paymentProcessMapper.selectPaymentProcessList(request);
    }

    /**
     * 지급처리 헤더 조회
     */
    public PaymentProcessHderResponse selectPaymentProcessHder(PaymentProcessSrchRequest request) {
        return paymentProcessMapper.selectPaymentProcessHder(request);
    }

    /**
     * 지급처리 상세 목록 조회
     */
    public List<PaymentProcessDetailResponse> selectPaymentProcessDetailList(PaymentProcessSrchRequest request) {
        return paymentProcessMapper.selectPaymentProcessDetailList(request);
    }

    /**
     * 지급처리 저장
     */
    public String savePaymentProcessHderDetail(PaymentProcessSaveRequest request) {
        PaymentProcessHderResponse header = request.getHeader();
        List<PaymentProcessDetailResponse> details = request.getDetails();

        String currentPaymentId = null;

        if (header != null) {
            String rowStatus = header.getRowStatus();
            if ("C".equals(rowStatus)) {
                // 신규 저장 시 시퀀스 생성 (기존 프론트엔드에서 처리하던 로직을 백엔드로 이동)
                int nextSeq = paymentProcessMapper.selectAcpaymentSeq(null);
                currentPaymentId = String.valueOf(nextSeq);
                header.setPaymentId(currentPaymentId);

                // 상세 내역의 paymentId도 동기화
                if (details != null) {
                    for (PaymentProcessDetailResponse detail : details) {
                        detail.setPaymentId(currentPaymentId);
                    }
                }

                paymentProcessMapper.insertPaymentProcessHder(header);
            } else if ("U".equals(rowStatus)) {
                currentPaymentId = header.getPaymentId();
                paymentProcessMapper.updatePaymentProcessHder(header);
            }
        }

        if (details != null && !details.isEmpty()) {
            for (PaymentProcessDetailResponse detail : details) {
                // 헤더가 전송되지 않았으나 상세 정보가 있을 경우를 대비해 기존 paymentId 사용
                if (currentPaymentId == null) {
                    currentPaymentId = detail.getPaymentId();
                }

                String rowStatus = detail.getRowStatus();
                if ("C".equals(rowStatus)) {
                    detail.setPaymentId(currentPaymentId);
                    paymentProcessMapper.insertPaymentProcessDetail(detail);
                } else if ("U".equals(rowStatus)) {
                    paymentProcessMapper.updatePaymentProcessDetail(detail);
                } else if ("D".equals(rowStatus)) {
                    paymentProcessMapper.deletePaymentProcessDetail(detail);
                }
            }
        }

        return currentPaymentId;
    }

    /**
     * 지급처리 삭제
     */
    public void deletePaymentProcessHderDetail(Map<String, Object> params) {
        @SuppressWarnings("unchecked")
        Map<String, Object> audit = (Map<String, Object>) params.get("audit");
        String userId = audit != null ? (String) audit.get("user") : null;
        String clientInfo = audit != null ? (String) audit.get("clientInfo") : null;
        String screen = audit != null ? (String) audit.get("screen") : null;

        String officeId = params.get("officeId") != null ? params.get("officeId").toString() : null;
        String paymentId = params.get("paymentId") != null ? params.get("paymentId").toString() : null;
        String lang = params.get("lang") != null ? params.get("lang").toString() : "KOR";
        String gCurr = params.get("asGCurr") != null ? params.get("asGCurr").toString() : "KRW";

        apPaymentService.delApPayMain(officeId, paymentId, lang, gCurr, userId, clientInfo, screen);
    }

    /**
     * 미지급 데이터 조회 (Unpaid Find)
     */
    public List<Map<String, Object>> selectUnpaidFind(PaymentProcessSrchRequest request) {
        return paymentProcessMapper.selectUnpaidFind(request);
    }

    /**
     * 지급 ID 시퀀스 조회
     */
    public int selectAcpaymentSeq(Map<String, Object> params) {
        return paymentProcessMapper.selectAcpaymentSeq(params);
    }

    /**
     * 지급 그룹 계정 코드 조회
     */
    public String selectGetPayGroupAccCde(Map<String, Object> params) {
        return paymentProcessMapper.selectGetPayGroupAccCde(params);
    }

    /**
     * 처리 부서 데이터 조회
     */
    public Map<String, Object> selectPssnDeptData(Map<String, Object> params) {
        return paymentProcessMapper.selectPssnDeptData(params);
    }

    /**
     * 일련번호 카운트 조회
     */
    public Map<String, Object> selectCntSer(Map<String, Object> params) {
        return paymentProcessMapper.selectCntSer(params);
    }

    /**
     * 계정명 조회
     */
    public String selectAccName(Map<String, Object> params) {
        return paymentProcessMapper.selectAccName(params);
    }

    /**
     * 전표생성 (AP Payment Slip 생성 - 구소스 crtApPaySlip 프로시저에 대응)
     */
    public Map<String, Object> createApPaySlip(Map<String, Object> params) {
        return apPaymentService.createApPaySlip(params);
    }

    /**
     * 전표삭제 (AP Payment Slip 삭제 - 구소스 delApPaySlip 프로시저에 대응)
     */
    public Map<String, Object> deleteApPaySlip(Map<String, Object> params) {
        String officeId = params.get("officeId") != null ? params.get("officeId").toString() : null;
        int accSlpId = params.get("accSlpId") != null ? Integer.parseInt(params.get("accSlpId").toString()) : 0;
        String lang = params.get("lang") != null ? params.get("lang").toString() : "KOR";

        apPaymentService.delApPaySlip(officeId, accSlpId, lang);

        Map<String, Object> result = new java.util.HashMap<>();
        result.put("success", true);
        return result;
    }
}
