/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalCallbackRouterService.java (fcm-service)
 * 설명        : formId 기반 결재 완료 후처리 라우터
 *               (추후 각 도메인 서비스로 분리 예정)
 * 변경이력    :
 * - 2026.02.24 : 신규 작성 (appr-service ApprovalProcessService 로직 이관)
 * - 2026.03.04 : 구소스 P_ONERP_APPROVAL_PKG.main 참고하여 각 formId별 전용 메서드로 분리 및 구현
 */
package com.ocic.onerp.com.approve.service;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.com.approve.mapper.ApprovalCallbackMapper;
import com.ocic.onerp.common.dto.integration.ApprovalCallbackRequest;
import com.ocic.onerp.common.service.EmailService;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSlipResponse;
import com.ocic.onerp.fcm.ap.expense.service.ApInvApprovePkgService;
import com.ocic.onerp.fcm.ap.payment.service.ApPaymentService;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesConfirmMakeSlipRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.SalesSlipTransferRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SalesSlipTransferResponse;
import com.ocic.onerp.fcm.ar.sales.service.SalesConfirmService;
import com.ocic.onerp.fcm.ar.sales.service.SalesSlipCreatService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * formId 를 기반으로 결재 완료 후처리를 각 도메인 핸들러 메서드로 라우팅하는 서비스.
 *
 * <p>
 * 현재는 fcm-service 에 통합되어 있으며, 향후 도메인별 서비스로 분리될 예정입니다.
 * 분리 시 해당 메서드를 각 도메인 서비스로 이관하고, appr-service 의 YAML 설정에서
 * 해당 formId 의 콜백 URL 을 업데이트하면 됩니다.
 *
 * <p>
 * <b>후처리 트리거 시점</b>
 * <ul>
 * <li>{@code statusCode = "3"} (결재완료): 수신 절차 없이 결재선 전체 완료 시</li>
 * <li>{@code statusCode = "7"} (수신완료): 수신처 결재까지 모두 완료 시</li>
 * </ul>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalCallbackRouterService {

    private final ApprovalCallbackMapper approvalCallbackMapper;
    private final ApInvApprovePkgService apInvApprovePkgService;
    private final SalesSlipCreatService salesSlipCreatService;
    private final SalesConfirmService salesConfirmService;
    private final ApPaymentService apPaymentService;
    private final EmailService emailService;

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMdd");

    /**
     * formId 에 따라 적합한 후처리 메서드로 라우팅합니다.
     *
     * @param request 결재 완료 콜백 요청
     */
    @Transactional
    public void route(ApprovalCallbackRequest request) {
        switch (request.getFormId()) {

            // ── HR ──────────────────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.hr_approve_vacation (formId 47, 52)
            case 47, 52 -> hrApproveVacation(request.getDocId());

            // ── 생산(WIP) ─────────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.wip_product (formId 3)
            case 3 -> wipProductApprove(request.getDocId());

            // ── 지출결의 ─────────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.ap_approve (formId 8)
            case 8 -> expenseApprove(request);

            // ── 구매요청 ─────────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.purreq_approve (formId 9)
            // → DB 처리 없음. apps.p_onerp_sendmail_pkg.purreq_approve 호출 (메일 발송)
            // → Java: ApprovalCallbackMapper 조회 + EmailService(common-lib) 메일 발송
            case 9 -> purreqApprove(request.getDocId());

            // ── 매출전표 ─────────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.ar_approve (formId 16)
            // → sale.saslsmst에서 sls_mst_id 조회 → APPS.AR_SALES.P_CRT_SALES_SLIP 호출
            // → Java: SalesConfirmService.makeSlip()
            case 16 -> arApprove(request.getDocId());

            // ── 매출 Interface ────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.ar_interface (formId 7)
            // → apps.saordshp_v 커서 순회 → apps.ar_sales.p_crt_sales_inv 호출
            // → Java: SalesSlipCreatService.transferSalesSlip()
            case 7 -> arInterface(request.getDocId());

            // ── 매출확정 Credit ───────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.ar_credit (formId 58)
            // → sale.saslsmst(DOC_ID2 = docId) 커서 → apps.ar_sales.p_credit_sales_inv 호출
            // → Java: SalesConfirmService.makeSlip() 반복 호출
            case 58 -> arCredit(request.getDocId());

            // ── 지급처리 건별 ─────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.payment_approve (formId 43)
            // → acct.acpayment.payment_id 조회 → AP_PAYMENT.P_CRT_AP_PAY_SLIP 호출
            // → Java: ApPaymentService.createApPaySlip()
            case 43 -> paymentApprove(request.getDocId(), 43);

            // ── 지급처리 일괄 ─────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.batch_payment_approve (formId 61)
            // → AP_PAYMENT.P_CRT_AP_PAY_SLIP_BATCH(doc_id, 'KRW', ...) 호출
            // → doc_id 기준 복수 payment 를 단일 GL 헤더/job_id 아래 일괄 전표 생성
            // → Java: ApPaymentService.createApPaySlipBatch(docId, "KRW")
            case 61 -> paymentApprove(request.getDocId(), 61);

            // ── 법인카드 거래처 ───────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.ap_card_cust (formId 31)
            // → accrdcrd.use_yn='Y' 업데이트 + cd_customer 존재 시 use_yno='Y' 업데이트
            case 31 -> creditCardCustApprove(request.getDocId());

            // ── 법인카드 지출결의 ─────────────────────────────────────────
            // 구소스: INSERT INTO GRWARE.approve_yn_temp VALUES(p_doc_id, SYSDATE, -2000)
            // → P_ONERP_APPROVAL_PKG.accrd_approve → APPS.p_accrd_approve 호출 (formId 62,
            // 63)
            case 62, 63 -> accrdApprove(request.getDocId());

            // ── TR 상품권/담보 ────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.tr_collateral_approv (formId 28)
            // 구소스: P_ONERP_APPROVAL_PKG.tr_collateral_return (formId 29)
            // 구소스: P_ONERP_APPROVAL_PKG.tr_invest_plan (formId 30)
            // 구소스: P_ONERP_APPROVAL_PKG.tr_cust_acct_nbr_chg (formId 32)
            // 구소스: P_ONERP_APPROVAL_PKG.tr_slip_approve (formId 35,37,38 출금/입금/대체)
            case 28 -> trCollateralApprove(request.getDocId());
            case 29 -> trCollateralReturn(request.getDocId());
            case 30 -> trInvestPlan(request.getDocId());
            case 32 -> trCustAcctNbrChg(request.getDocId());
            case 35, 37, 38 -> trSlipApprove(request.getDocId());

            // ── TR 내용증명(어음), L/C 협조전 ────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.tr_note_payable (formId 39)
            // 구소스: P_ONERP_APPROVAL_PKG.lc_coop_approve (formId 40)
            case 39 -> trNotePayable(request.getDocId());
            case 40 -> lcCoopApprove(request.getDocId());

            // ── 권한신청 ──────────────────────────────────────────────────
            // 구소스: P_ONERP_APPROVAL_PKG.appl_auth_approve (formId 42)
            case 42 -> applAuthApprove(request.getDocId());

            default -> log.debug("[ApprovalCallback] formId={}에 대한 후처리 로직 없음. docId={}",
                    request.getFormId(), request.getDocId());
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // HR (향후 hr-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * 휴가신청(formId 47) / 근무계획변경(formId 52) 승인 후처리.
     * 신청 기간 중 각 근무일의 상태를 "휴가"로 변경합니다.
     */
    private void hrApproveVacation(Long docId) {
        log.info("[HR][TODO] 휴가/근무 승인 처리 시작: docId={}", docId);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 생산(WIP) (향후 wip-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    private void wipProductApprove(Long docId) {
        log.info("[WIP][TODO] 생산 승인 처리 시작: docId={}", docId);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 지출결의 (fcm-service 내부, 향후 acct/ap-service 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    private void expenseApprove(ApprovalCallbackRequest request) {
        log.info("[AP] 지출결의 승인 처리: docId={}", request.getDocId());
        ExpenseSlipResponse response = apInvApprovePkgService.apApprove(request.getDocId(), request.getCompletedBy());
        if ("S".equals(response.getResult()) || "OK!".equals(response.getResult())) {
            log.info("[AP] 지출결의 승인 성공: docId={}", request.getDocId());
        } else {
            log.error("[AP] 지출결의 승인 실패: docId={}, message={}", request.getDocId(), response.getErrBuff());
            throw new RuntimeException("지출결의 전표 생성 실패: " + response.getErrBuff());
        }
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 구매요청 (향후 pur-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * 구매요청(formId 9) 승인 후처리.
     *
     * <p>
     * 구소스 참고: P_ONERP_APPROVAL_PKG.purreq_approve(p_doc_id, p_result, p_errbuff)
     * → DB 처리 없음. apps.p_onerp_sendmail_pkg.purreq_approve 로 메일 발송만 수행.
     * → Java: ApprovalCallbackMapper 조회 + EmailService(common-lib).sendHtmlEmail()
     * → appr-service ApprovalEmailService.sendPurreqApprovalEmail 과 동일 로직
     */
    private void purreqApprove(Long docId) {
        log.info("[PUR] 구매요청 승인 처리 시작: docId={}", docId);
        try {
            // 1. 구매요청 정보 조회 (메일 본문용)
            Map<String, Object> purreqData = approvalCallbackMapper.selectPurreqByDocId(docId);
            if (purreqData == null) {
                log.warn("[PUR] 구매요청 정보 없음: docId={}", docId);
                return;
            }

            // 2. 수신자 조회 (구매담당자 + 입고담당자)
            List<Map<String, Object>> recipients = approvalCallbackMapper.selectPurreqRecipients(docId);
            if (recipients == null || recipients.isEmpty()) {
                log.warn("[PUR] 구매요청 수신자 없음: docId={}", docId);
                return;
            }

            // 3. 메일 발송
            String subject = "구매요청 승인 완료";
            String htmlContent = buildPurreqApprovalHtml(purreqData);
            for (Map<String, Object> recipient : recipients) {
                String toEmail = String.valueOf(recipient.get("EMAIL_ID"));
                emailService.sendHtmlEmail(toEmail, subject, htmlContent);
                log.info("[PUR] 구매요청 승인 메일 발송: docId={}, to={}", docId, toEmail);
            }
            log.info("[PUR] 구매요청 승인 처리 완료: docId={}, 발송건수={}", docId, recipients.size());

        } catch (Exception e) {
            // 메일 발송 실패는 결재 진행에 영향 없음 (로그만 기록)
            log.error("[PUR] 구매요청 메일 발송 실패: docId={}, error={}", docId, e.getMessage());
        }
    }

    /**
     * 구매요청 승인 HTML 메일 템플릿 생성.
     * appr-service ApprovalEmailService.buildPurreqHtml 과 동일 로직.
     */
    private String buildPurreqApprovalHtml(Map<String, Object> data) {
        String reqNo = data.getOrDefault("REQ_NO", "-").toString();
        String requester = data.getOrDefault("REQUESTER", "-").toString();
        String matName = data.getOrDefault("MAT_NAME", "-").toString();
        return "<html><body style=\"font-family:맑은 고딕,Arial;font-size:12pt;\">" +
                "<div style=\"border:1px solid #ccc;padding:20px;border-radius:5px;\">" +
                "<h2 style=\"color:#333;border-bottom:2px solid #0066cc;padding-bottom:10px;\">구매요청 승인 완료</h2>" +
                "<table border=\"1\" cellpadding=\"10\" style=\"border-collapse:collapse;width:100%;margin:20px 0;\">" +
                "<tr style=\"background-color:#f5f5f5;\"><td style=\"width:30%;font-weight:bold;\">요청번호</td><td>"
                + reqNo + "</td></tr>" +
                "<tr><td style=\"font-weight:bold;\">요청자</td><td>" + requester + "</td></tr>" +
                "<tr style=\"background-color:#f5f5f5;\"><td style=\"font-weight:bold;\">요청품목</td><td>" + matName
                + "</td></tr>" +
                "</table>" +
                "<p>구매요청이 승인되었으니, 확인해 보시기 바랍니다.</p>" +
                "<hr style=\"border:none;border-top:1px solid #eee;margin:20px 0;\">" +
                "<p style=\"color:#666;font-size:10pt;\">이 메일은 자동으로 발송된 메시지입니다. 문의사항은 관리자에게 연락해주세요.</p>" +
                "</div></body></html>";
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 매출 (향후 ar-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * 매출전표(formId 16) 승인 후처리.
     *
     * <p>
     * 구소스 참고: P_ONERP_APPROVAL_PKG.ar_approve(p_doc_id, p_result, p_errbuff)
     * → sale.saslsmst에서 sls_mst_id, curr 조회 → APPS.AR_SALES.P_CRT_SALES_SLIP 호출
     * → Java: SalesConfirmService.makeSlip(slsMstId)
     */
    private void arApprove(Long docId) {
        log.info("[AR] 매출전표 승인 처리 시작: docId={}", docId);

        Long slsMstId = approvalCallbackMapper.selectSlsMstIdByDocId(docId);
        if (slsMstId == null) {
            log.warn("[AR] 매출전표 매핑 없음 (sls_mst_id 조회 결과 null): docId={}", docId);
            return;
        }

        SalesConfirmMakeSlipRequest req = new SalesConfirmMakeSlipRequest();
        req.setSlsMstId(slsMstId);
        req.setFCurr("KRW");
        req.setPgmId("APPROVAL_CALLBACK");
        req.setTerminalId("SYSTEM");

        Long slpHeaderId = salesConfirmService.makeSlip(req);
        log.info("[AR] 매출전표 전표 생성 완료: docId={}, slsMstId={}, slpHeaderId={}", docId, slsMstId, slpHeaderId);
    }

    /**
     * 매출 Interface(formId 7) 승인 후처리.
     *
     * <p>
     * 구소스 참고: P_ONERP_APPROVAL_PKG.ar_interface(p_doc_id, p_result, p_errbuff)
     * → apps.saordshp_v 커서 순회 → apps.ar_sales.p_crt_sales_inv 호출 (매출이관)
     * → Java: SalesSlipCreatService.transferSalesSlip(docId)
     */
    private void arInterface(Long docId) {
        log.info("[AR] 매출 Interface 승인 처리 시작: docId={}", docId);

        SalesSlipTransferRequest req = new SalesSlipTransferRequest();
        req.setDocId(docId);

        SalesSlipTransferResponse response = salesSlipCreatService.transferSalesSlip(req);
        if (!"S".equals(response.getResultCode())) {
            log.error("[AR] 매출 Interface 처리 실패: docId={}, message={}", docId, response.getResultMessage());
            throw new RuntimeException("매출 Interface 처리 실패: " + response.getResultMessage());
        }
        log.info("[AR] 매출 Interface 처리 완료: docId={}, 처리건수={}", docId, response.getProcessedCount());
    }

    /**
     * 매출확정 Credit Interface(formId 58) 승인 후처리.
     *
     * <p>
     * 구소스 참고: P_ONERP_APPROVAL_PKG.ar_credit(p_doc_id, v_temp, p_result, p_errbuff)
     * → sale.saslsmst(DOC_ID2 = docId) 커서 순회 → apps.ar_sales.p_credit_sales_inv 호출
     * → Java: 대상 목록 조회 후 SalesConfirmService.makeSlip() 반복 호출
     */
    private void arCredit(Long docId) {
        log.info("[AR] 매출확정 Credit 승인 처리 시작: docId={}", docId);

        List<Map<String, Object>> creditList = approvalCallbackMapper.selectArCreditList(docId);
        if (creditList == null || creditList.isEmpty()) {
            log.warn("[AR] Credit 처리 대상 없음: docId={}", docId);
            return;
        }

        for (Map<String, Object> row : creditList) {
            Long slsMstId = ((Number) row.get("SLS_MST_ID")).longValue();

            SalesConfirmMakeSlipRequest req = new SalesConfirmMakeSlipRequest();
            req.setSlsMstId(slsMstId);
            req.setFCurr("KRW");
            req.setPgmId("APPROVAL_CALLBACK");
            req.setTerminalId("SYSTEM");

            Long slpHeaderId = salesConfirmService.makeSlip(req);
            log.info("[AR] Credit 전표 생성 완료: docId={}, slsMstId={}, slpHeaderId={}", docId, slsMstId, slpHeaderId);
        }
        log.info("[AR] 매출확정 Credit 승인 처리 완료: docId={}, 처리건수={}", docId, creditList.size());
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 지급 처리 (향후 acct-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * 지급처리 승인 후처리.
     *
     * <p>
     * [formId 43 - 건별결재]
     * 구소스 참고: P_ONERP_APPROVAL_PKG.payment_approve(p_doc_id, p_result, p_errbuff)
     * → acpayment.payment_id 조회 → AP_PAYMENT.P_CRT_AP_PAY_SLIP(payment_id, 'KRW',
     * ...) 호출
     * → Java: ApPaymentService.createApPaySlip(params)
     *
     * <p>
     * [formId 61 - 일괄결재]
     * 구소스 참고: P_ONERP_APPROVAL_PKG.batch_payment_approve(p_doc_id, p_result,
     * p_errbuff)
     * → AP_PAYMENT.P_CRT_AP_PAY_SLIP_BATCH(doc_id, 'KRW', ...) 호출
     * → doc_id 기준 복수 payment 를 단일 GL 헤더/job_id 아래 일괄 전표 생성
     * → Java: ApPaymentService.createApPaySlipBatch(docId, gCurr)
     *
     * @param docId  결재 문서 ID
     * @param formId 43(건별) 또는 61(일괄)
     */

    private void paymentApprove(Long docId, int formId) {
        log.info("[PAYMENT] 지급처리 승인 처리 시작: docId={}, formId={}", docId, formId);

        if (formId == 43) {
            // 건별결재: 단일 payment_id
            Long paymentId = approvalCallbackMapper.selectPaymentIdByDocId(docId);
            if (paymentId == null) {
                log.warn("[PAYMENT] payment_id 없음: docId={}", docId);
                return;
            }
            Map<String, Object> params = new HashMap<>();
            params.put("paymentId", String.valueOf(paymentId));
            params.put("gCurr", "KRW");
            apPaymentService.createApPaySlip(params);
            log.info("[PAYMENT] 건별 지급 전표 생성 완료: docId={}, paymentId={}", docId, paymentId);

        } else {
            // 일괄결재(formId 61): P_CRT_AP_PAY_SLIP_BATCH 포팅
            // 구소스와 동일하게 doc_id 를 키로 복수 payment 를 단일 GL 전표로 일괄 생성
            // → ApPaymentService.createApPaySlipBatch(docId, gCurr) 로 위임
            Map<String, Object> batchResult = apPaymentService.createApPaySlipBatch(docId, "KRW");
            log.info("[PAYMENT] 일괄결재 전표 생성 완료: docId={}, accSlpId={}, 처리건수={}",
                    docId, batchResult.get("accSlpId"), batchResult.get("count"));
        }

    }

    // ─────────────────────────────────────────────────────────────────────────
    // 법인카드 거래처 (향후 acct-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * 법인카드 거래처(formId 31) 승인 후처리.
     *
     * <p>
     * 구소스 참고: P_ONERP_APPROVAL_PKG.ap_card_cust(p_doc_id, p_result, p_errbuff)
     * → acct.accrdcrd.use_yn = 'Y' 업데이트
     * → ACCT.ACCRDCRD에서 CARD_NBR로 apps.cd_customer 조회
     * - 있으면: use_yno='Y' 업데이트
     * - 없으면: 신규 거래처 INSERT (추후 구현 - 카드사명/번호 등 복수 조회 필요)
     */
    private void creditCardCustApprove(Long docId) {
        log.info("[CARD] 법인카드 거래처 승인 처리 시작: docId={}", docId);

        // 1. acct.accrdcrd.use_yn = 'Y' 업데이트
        approvalCallbackMapper.updateCreditCardCustYn(docId);
        log.info("[CARD] ACCRDCRD.USE_YN 업데이트 완료: docId={}", docId);

        // 2. 거래처(CD_CUSTOMER) 존재 여부 확인
        Integer custCnt = approvalCallbackMapper.selectCardCustCount(docId);
        if (custCnt != null && custCnt > 0) {
            // 기존 거래처 있음 → use_yno = 'Y' 활성화
            approvalCallbackMapper.updateCardCustUseYno(docId);
            log.info("[CARD] CD_CUSTOMER.USE_YNO 업데이트 완료: docId={}", docId);
        } else {
            // 신규 거래처 INSERT 필요 (카드사명/카드번호 기반)
            // 구소스: 카드사명(cmetc.code_name) + 카드번호 조합으로 거래처 생성
            // → INSERT 로직은 카드사명조회·custno채번 등 추가 구현 필요
            log.warn("[CARD] 신규 법인카드 거래처 INSERT 필요 (추후 구현): docId={}", docId);
        }
        log.info("[CARD] 법인카드 거래처 승인 처리 완료: docId={}", docId);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 법인카드 지출결의 (향후 acct-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * 법인카드 지출결의(formId 62, 63) 승인 후처리.
     *
     * <p>
     * 구소스 참고:
     * 
     * <pre>
     *   -- main() 에서 먼저 임시 테이블 등록
     *   INSERT INTO GRWARE.approve_yn_temp VALUES(p_doc_id, SYSDATE, -2000);
     *   -- accrd_approve 에서 프로시저 호출
     *   APPS.p_accrd_approve(p_doc_id, v_office_id, NULL, NULL);
     * </pre>
     */
    private void accrdApprove(Long docId) {
        log.info("[CARD] 법인카드 지출결의 승인 처리 시작: docId={}", docId);

        // 1. 법인코드 조회
        String officeId = approvalCallbackMapper.selectOfficeId();

        // 2. approve_yn_temp 임시 테이블 등록 (STATUS = -2000)
        approvalCallbackMapper.insertAccrdApproveTemp(docId);
        log.info("[CARD] approve_yn_temp 등록 완료: docId={}, STATUS=-2000", docId);

        // 3. APPS.P_ACCRD_APPROVE 프로시저 호출
        approvalCallbackMapper.callAccrdApprove(docId, officeId);
        log.info("[CARD] 법인카드 지출결의 승인 처리 완료: docId={}, officeId={}", docId, officeId);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // L/C 협조전 (향후 tr-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    /**
     * TR 내용증명(어음)(formId 39) 승인 후처리.
     *
     * <p>
     * 구소스 참고: P_ONERP_APPROVAL_PKG.tr_note_payable(p_doc_id, p_result, p_errbuff)
     * 
     * <pre>
     *   - acct.ctr_note_payable_approv 에서 issue_date 조회
     *   - acct.ctr_note_payable.approve_yn = 'Y' 업데이트
     * </pre>
     */
    private void trNotePayable(Long docId) {
        log.info("[TR][TODO] 내용증명(어음) 승인 처리 시작: docId={} - ctr_note_payable.approve_yn 업데이트 구현 필요", docId);
    }

    /**
     * L/C 협조전(formId 40) 승인 후처리.
     *
     * <p>
     * 구소스 참고: P_ONERP_APPROVAL_PKG.lc_coop_approve(p_doc_id, p_result, p_errbuff)
     * - 협조전 승인 시 L/C Amend의 경우 차수(차수) 변경 로직 포함
     */
    private void lcCoopApprove(Long docId) {
        log.info("[TR][TODO] L/C 협조전 승인 처리 시작: docId={} - L/C Amend 차수 변경 로직 구현 필요", docId);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // TR 업무 (향후 tr-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    private void trCollateralApprove(Long docId) {
        log.info("[TR][TODO] 담보 승인 처리 시작: docId={}", docId);
    }

    private void trCollateralReturn(Long docId) {
        log.info("[TR][TODO] 담보 반환 처리 시작: docId={}", docId);
    }

    private void trInvestPlan(Long docId) {
        log.info("[TR][TODO] 투자계획 승인 처리 시작: docId={}", docId);
    }

    private void trCustAcctNbrChg(Long docId) {
        log.info("[TR][TODO] 계좌번호 변경 승인 시작: docId={}", docId);
    }

    private void trSlipApprove(Long docId) {
        log.info("[TR][TODO] 슬립 승인 처리 시작: docId={}", docId);
    }

    // ─────────────────────────────────────────────────────────────────────────
    // 권한신청 (향후 system-service 로 분리 예정)
    // ─────────────────────────────────────────────────────────────────────────

    private void applAuthApprove(Long docId) {
        log.info("[AUTH][TODO] 권한신청 승인 시작: docId={}", docId);
    }
}
