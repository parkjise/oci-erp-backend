/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessCanclPopupService.java (fcm-service)
 * 설명        : 지급처리 취소 팝업 서비스 클래스
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.fcm.ap.payment.popup.dto.request.PaymentProcessCanclPopupRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.PaymentProcessCanclPopupResponse;
import com.ocic.onerp.fcm.ap.payment.popup.mapper.PaymentProcessCanclPopupMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentProcessCanclPopupService {

    private final PaymentProcessCanclPopupMapper paymentProcessCanclPopupMapper;
    private final com.ocic.onerp.com.closing.service.ClosingCheckService closingCheckService;

    /**
     * 지급처리 취소
     */
    @Transactional
    public PaymentProcessCanclPopupResponse cancelPaymentProcess(PaymentProcessCanclPopupRequest request) {

        // 1. 지급 정보 조회 (P_GET_AP_PAY)
        java.util.Map<String, Object> oriPay = paymentProcessCanclPopupMapper
                .selectPaymentHeader(request.getPaymentId());
        if (oriPay == null) {
            throw com.ocic.onerp.common.exception.OnerpBizException.withCombinedMessages("MSG_CM_1528", null,
                    new Object[] { request.getPaymentId() }, null);
        }

        // 2. 상태 체크 (P_CHK_STATUS_AP_PAY)
        // 2.1. 전표 생성 여부 체크
        java.math.BigDecimal accSlpId = (java.math.BigDecimal) oriPay.get("ACC_SLP_ID");
        if (accSlpId == null || accSlpId.longValue() < 1) {
            throw com.ocic.onerp.common.exception.OnerpBizException.withCombinedMessages("MSG_AC_0024", null,
                    new Object[] { request.getPaymentId() }, null);
        }

        // 2.2. 전표 전기 여부 체크
        java.util.Map<String, Object> slpHeader = paymentProcessCanclPopupMapper
                .selectGlSlipHeader(accSlpId.longValue());
        String glSlipNo = slpHeader.get("BLT_DEPT_ACK_SLP") + "-" + slpHeader.get("BLT_DATE_ACK_SLP") + "-"
                + slpHeader.get("SER_ACK_SLP");
        if (!"Y".equals(slpHeader.get("EXPTN_TGT"))) {
            throw com.ocic.onerp.common.exception.OnerpBizException.withCombinedMessages("MSG_AC_0025", null,
                    new Object[] { glSlipNo }, null);
        }

        // 2.3. 마감 여부 체크 (AP, GL)
        com.ocic.onerp.com.closing.dto.ClosingCheckRequest closingReq = new com.ocic.onerp.com.closing.dto.ClosingCheckRequest();
        closingReq.setOfficeId(request.getOfficeId());
        closingReq.setGlDate(request.getGlDate());

        // AP 마감 체크
        closingReq.setModule("AP");
        closingCheckService.checkClosingStatus(closingReq);

        // GL 마감 체크
        closingReq.setModule("GL");
        closingCheckService.checkClosingStatus(closingReq);

        // 2.4. 지급어음 확정 상태 체크 (03:전방대, 05:동반성장론)
        String cstPayMthd = (String) oriPay.get("CST_PAY_MTHD");
        String payNoteNo = (String) oriPay.get("PAY_NOTE_NO");
        if ("03".equals(cstPayMthd) || "05".equals(cstPayMthd)) {
            java.util.Map<String, Object> params = new java.util.HashMap<>();
            params.put("officeId", request.getOfficeId());
            params.put("payNoteNo", payNoteNo);
            java.util.Map<String, Object> note = paymentProcessCanclPopupMapper.selectPayableNote(params);
            if (note != null && "Y".equals(note.get("CONFIRM_FLAG"))) {
                throw com.ocic.onerp.common.exception.OnerpBizException.withCombinedMessages("MSG_CM_1530");
            }
        }

        // 3. 지급어음 삭제 (P_DEL_PAYABLE_NOTE)
        if (payNoteNo != null) {
            java.util.Map<String, Object> delParams = new java.util.HashMap<>();
            delParams.put("officeId", request.getOfficeId());
            delParams.put("payNoteNo", payNoteNo);
            paymentProcessCanclPopupMapper.deletePayableNote(delParams);
        }

        // 4. 신규 마이너스 지급 생성 (P_INS_MINUS_AP_PAY)
        Long newPaymentId = paymentProcessCanclPopupMapper.selectPaymentSequence();
        java.util.Map<String, Object> insPayParams = new java.util.HashMap<>();
        insPayParams.put("newPaymentId", newPaymentId);
        insPayParams.put("paymentId", request.getPaymentId());
        insPayParams.put("glDate", request.getGlDate());
        insPayParams.put("curr", request.getCurr());
        insPayParams.put("exType", request.getExType());
        insPayParams.put("exRate", request.getExRate());
        insPayParams.put("userId", request.getUserId());
        insPayParams.put("programId", "PaymentProcessCanclPopup");
        insPayParams.put("terminalId", "localhost"); // Should ideally come from request or audit context
        paymentProcessCanclPopupMapper.insertMinusPayment(insPayParams);

        // 5. 신규 마이너스 인보이스 지급 생성 (P_INS_MINUS_INV_PAY)
        java.util.Map<String, Object> insInvParams = new java.util.HashMap<>();
        insInvParams.put("newPaymentId", newPaymentId);
        insInvParams.put("paymentId", request.getPaymentId());
        insInvParams.put("userId", request.getUserId());
        insInvParams.put("programId", "PaymentProcessCanclPopup");
        insInvParams.put("terminalId", "localhost");
        paymentProcessCanclPopupMapper.insertMinusInvoicePayment(insInvParams);

        // 6. 인보이스 헤더 업데이트 (P_UPDATE_AP_INV)
        java.util.List<java.util.Map<String, Object>> invPayments = paymentProcessCanclPopupMapper
                .selectInvoicePayments(newPaymentId);
        if (invPayments == null || invPayments.isEmpty()) {
            throw com.ocic.onerp.common.exception.OnerpBizException.withCombinedMessages("MSG_AC_0026");
        }

        for (java.util.Map<String, Object> invPay : invPayments) {
            java.util.Map<String, Object> updInvParams = new java.util.HashMap<>();
            updInvParams.put("mkOfficeId", invPay.get("MK_OFFICE_ID"));
            updInvParams.put("mkDept", invPay.get("MK_DEPT"));
            updInvParams.put("mkDate", invPay.get("MK_DATE"));
            updInvParams.put("mkSer", invPay.get("MK_SER"));
            updInvParams.put("paymentId", request.getPaymentId());
            updInvParams.put("newPaymentId", newPaymentId);

            // 최대 지급일자 조회
            java.util.Date maxPaidDate = paymentProcessCanclPopupMapper.selectMaxPaidDate(updInvParams);

            updInvParams.put("invAcctAmt", invPay.get("INV_ACCT_AMT"));
            updInvParams.put("invEntAmt", invPay.get("INV_ENT_AMT"));
            updInvParams.put("invCurr", invPay.get("INV_CURR"));
            updInvParams.put("funcCurr", request.getFuncCurr());
            updInvParams.put("maxPaidDate", maxPaidDate);

            paymentProcessCanclPopupMapper.updateInvoiceHeaderPaidAmount(updInvParams);
        }

        // 7. 원본 지급 정보 업데이트 (P_UPDATE_AP_PAY)
        java.util.Map<String, Object> updOriParams = new java.util.HashMap<>();
        updOriParams.put("paymentId", request.getPaymentId());
        updOriParams.put("newPaymentId", newPaymentId);
        updOriParams.put("glDate", request.getGlDate());
        updOriParams.put("exType", request.getExType());
        updOriParams.put("exRate", request.getExRate());
        paymentProcessCanclPopupMapper.updateOriginalPaymentVoid(updOriParams);

        PaymentProcessCanclPopupResponse response = new PaymentProcessCanclPopupResponse();
        response.setNewPaymentId(newPaymentId);
        response.setResult("OK!");
        return response;
    }

    /**
     * 환율 조회
     */
    public java.math.BigDecimal selectExchangeRateInqire(String date, String curr) {
        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("date", date);
        params.put("curr", curr);
        return paymentProcessCanclPopupMapper.selectExchangeRateInqire(params);
    }
}
