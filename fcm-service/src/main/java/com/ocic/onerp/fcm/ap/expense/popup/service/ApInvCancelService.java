package com.ocic.onerp.fcm.ap.expense.popup.service;

import com.ocic.onerp.fcm.ap.expense.popup.mapper.ApInvCancelMapper;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseCanclPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.ExpenseCanclPopupResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import com.ocic.onerp.common.exception.OnerpBizException;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ApInvCancelService.java (fcm-service)
 * 설명 : AP 인보이스 취소 처리 서비스 (AP_INV_CANCEL_PKG 로직 이관)
 * 변경이력 :
 * - 2026.02.12 : LeeSangChan (최초 작성)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApInvCancelService {

    private final ApInvCancelMapper apInvCancelMapper;

    /**
     * AP 인보이스 취소 처리 (Legacy: AP_INV_CANCEL_PKG.P_CANCEL_AP_INV)
     */
    @Transactional
    public ExpenseCanclPopupResponse cancelApInv(ExpenseCanclPopupSearchRequest request) {
        ExpenseCanclPopupResponse response = new ExpenseCanclPopupResponse();

        try {
            String invoiceId = request.getInvoiceId();

            // 1. 원본 데이터 및 상태 조회
            Map<String, Object> header = apInvCancelMapper.selectApInvHeader(invoiceId);
            if (header == null) {
                throw new OnerpBizException("원본 인보이스를 찾을 수 없습니다: " + invoiceId);
            }

            // 2. 상태 체크 (Legacy: P_CHK_STATUS_AP_INV)
            checkStatus(header, request);

            // 3. 신규 취소(마이너스) 데이터 생성 준비
            String newInvoiceId = apInvCancelMapper.selectInvoiceIdNextVal();

            Map<String, Object> nextSerParams = new HashMap<>();
            nextSerParams.put("glDate", request.getGlDate());
            String newMkSer = apInvCancelMapper.selectApInvNextSer(nextSerParams);

            String newInvoiceNo = request.getDept() + "-" + request.getGlDate() + "-" + newMkSer;

            // 4. 새로운 인보이스 데이터 삽입 (Legacy: P_INS_MINUS_AP_INV)
            Map<String, Object> insertParams = new HashMap<>();
            insertParams.put("oriInvoiceId", invoiceId);
            insertParams.put("invoiceId", newInvoiceId);
            insertParams.put("invoiceNo", newInvoiceNo);
            insertParams.put("mkOfficeId", request.getOfficeId());
            insertParams.put("dept", request.getDept());
            insertParams.put("glDate", request.getGlDate());
            insertParams.put("ser", newMkSer);
            insertParams.put("userId", request.getUserId());
            insertParams.put("exType", request.getExType());
            insertParams.put("exRate", request.getExRate());
            insertParams.put("exDate", request.getExDate());
            insertParams.put("curr", request.getCurr());

            apInvCancelMapper.insertHeaderCancel(insertParams);

            // 5. 라인 및 부가세 처리 (Legacy: P_INS_MINUS_AP_INV_LINE / VAT)
            processLinesAndVat(invoiceId, newInvoiceId, insertParams);

            // 6. 원본 데이터 업데이트 (Legacy: P_UPDATE_AP_INV)
            updateOriginalRecords(invoiceId, insertParams);

            response.setNewMkSer(newMkSer);
            response.setNewInvoiceId(newInvoiceId);
            response.setResult("OK!");

        } catch (OnerpBizException e) {
            throw e;
        } catch (Exception e) {
            log.error("AP 인보이스 취소 처리 중 오류 발생: {}", e.getMessage(), e);
            throw new RuntimeException(e.getMessage(), e);
        }

        return response;
    }

    /**
     * 인보이스 상태 체크 (Legacy: AP_INV_CANCEL_PKG.P_CHK_STATUS_AP_INV)
     */
    private void checkStatus(Map<String, Object> header, ExpenseCanclPopupSearchRequest request) {
        // 01. 지급 금액 (Paid Amount)
        BigDecimal paidAmount = (BigDecimal) header.get("PAID_AMOUNT");
        if (paidAmount != null && paidAmount.compareTo(BigDecimal.ZERO) != 0) {
            throw new OnerpBizException("인보이스가 이미 지급되어 취소할 수 없습니다.");
        }

        // 02. 회계 전표 생성 및 전기 여부 (Made GL Slip / Posting)
        Object accSlpId = header.get("ACC_SLP_ID");
        if (accSlpId == null || (accSlpId instanceof BigDecimal && ((BigDecimal) accSlpId).longValue() < 1)) {
            throw new OnerpBizException("회계 전표가 생성되지 않아 취소할 수 없습니다.");
        }

        Map<String, Object> acAckSlpH = apInvCancelMapper.selectAcAckSlpH(accSlpId);
        if (acAckSlpH == null || !"Y".equals(acAckSlpH.get("EXPTN_TGT"))) {
            throw new OnerpBizException("회계 전표가 전기되지 않아 취소할 수 없습니다.");
        }

        // 04. AP/GL 월 마감 여부 (Monthly Closing of AP/GL)
        Map<String, Object> closingParams = new HashMap<>();
        closingParams.put("officeId", request.getOfficeId());
        closingParams.put("glDate", request.getGlDate());

        closingParams.put("module", "AP");
        if ("Y".equals(apInvCancelMapper.checkClosingModule(closingParams))) {
            throw new OnerpBizException("AP 마감 기간입니다.");
        }

        closingParams.put("module", "GL"); // 레거시 프로시저 내 F_CHK_CLOSING 로직 대응
        if ("Y".equals(apInvCancelMapper.checkClosingModule(closingParams))) {
            throw new OnerpBizException("GL 마감 기간입니다.");
        }
    }

    /**
     * 라인 및 부가세 반전 레코드 생성 및 매칭 처리 (Legacy: AP_INV_CANCEL_PKG.P_INS_MINUS_AP_INV_LINE
     * / VAT / MATCH)
     */
    private void processLinesAndVat(String oriInvoiceId, String newInvoiceId, Map<String, Object> insertParams) {
        List<Map<String, Object>> lines = apInvCancelMapper.selectApInvLineList(oriInvoiceId);

        for (Map<String, Object> line : lines) {
            String matchOption = (String) line.get("IN_CODE");
            if (matchOption == null) {
                matchOption = "NONE";
            }

            String newInvoiceLineId = apInvCancelMapper.selectInvoiceLineIdNextVal();

            Map<String, Object> matchParams = new HashMap<>();
            matchParams.put("invoiceId", newInvoiceId);
            matchParams.put("newInvoiceLineId", newInvoiceLineId);
            matchParams.put("oriInvoiceLineId", line.get("INVOICE_LINE_ID"));
            matchParams.put("oriInvoiceId", line.get("INVOICE_ID"));
            matchParams.put("mkOfficeId", line.get("MK_OFFICE_ID"));
            matchParams.put("dept", insertParams.get("dept"));
            matchParams.put("glDate", insertParams.get("glDate"));
            matchParams.put("ser", insertParams.get("ser"));
            matchParams.put("seq", line.get("SEQ_PAY_CERTF"));
            matchParams.put("invoiceQty",
                    line.get("INVOICE_QTY") != null ? ((BigDecimal) line.get("INVOICE_QTY")).negate()
                            : BigDecimal.ZERO);
            matchParams.put("userId", insertParams.get("userId"));

            // Ref_id / Slp_no 처리 (PO/RC/CN 매칭용)
            matchParams.put("serRfndSlp", line.get("SER_RFND_SLP"));
            matchParams.put("seqRfndSlp", line.get("SEQ_RFND_SLP"));

            // 매칭 로직 (Matching logic)
            Map<String, Object> lineInsertParams = new HashMap<>(matchParams);
            lineInsertParams.put("ccInterfaceId", line.get("CC_INTERFACE_ID"));

            switch (matchOption) {
                case "PO MATCH":
                    matchParams.put("invoiceLineId", newInvoiceLineId);
                    apInvCancelMapper.updatePoMatchLoadShip(matchParams);
                    apInvCancelMapper.updatePoMatchPurkpo(matchParams);
                    break;
                case "RC MATCH":
                    matchParams.put("invoiceLineId", newInvoiceLineId);
                    apInvCancelMapper.updateRcMatchInputSheet(matchParams);
                    apInvCancelMapper.updateRcMatchPurkpo(matchParams);
                    break;
                case "CN MATCH":
                    apInvCancelMapper.updateCnMatchPurkpo(matchParams);
                    break;
                case "VAT MATCH":
                case "VAT MATCH(M)":
                    apInvCancelMapper.updateVatMatchTaxHead(line.get("INVOICE_LINE_ID"));
                    break;
                case "APPLY":
                    String newApplySeq = processApplyMatch(matchParams, line, insertParams);
                    lineInsertParams.put("ccInterfaceId", newApplySeq);
                    break;
                case "POEXPENSE":
                    apInvCancelMapper.updatePoExpenseHeader(matchParams);
                    break;
                case "USANCE_EXPENSE":
                    apInvCancelMapper.deleteUsanceInterface(matchParams);
                    apInvCancelMapper.updateUsanceInterest(matchParams);
                    break;
                case "IMEXPENSE":
                    apInvCancelMapper.updateExportExpense(matchParams);
                    break;
                case "OM_FREIGHT":
                    apInvCancelMapper.updateOmFreightDetail(matchParams);
                    break;
                case "NONE":
                default:
                    break;
            }

            // 인보이스 상세 취소 데이터 삽입
            apInvCancelMapper.insertDetailLineCancel(lineInsertParams);

            // 부가세 데이터가 있는 경우 취소 데이터 삽입 (Legacy: P_INS_MINUS_AP_INV_VAT)
            apInvCancelMapper.insertVatLineCancel(matchParams);
        }
    }

    /**
     * 원본 데이터 취소 상태 업데이트 (Legacy: AP_INV_CANCEL_PKG.P_UPDATE_AP_INV)
     */
    private void updateOriginalRecords(String oriInvoiceId, Map<String, Object> insertParams) {
        apInvCancelMapper.updateOriginalHeader(insertParams);
        apInvCancelMapper.updateOriginalLines(oriInvoiceId);
        apInvCancelMapper.updateOriginalVats(oriInvoiceId);
    }

    /**
     * 선급금 상계 취소 처리 (Legacy: AP_INV_CANCEL_PKG.P_CANCEL_MATCH_APPLY)
     */
    private String processApplyMatch(Map<String, Object> matchParams, Map<String, Object> line,
            Map<String, Object> insertParams) {
        Object applySeq = line.get("CC_INTERFACE_ID");
        if (applySeq == null) {
            return null;
        }

        Map<String, Object> rAcprepayApply = apInvCancelMapper.selectPrepayApply(applySeq);
        if (rAcprepayApply == null) {
            String preInvNo = line.get("BLT_DEPT_TRR_SLP") + "-" + line.get("BLT_DATE_TRR_SLP") + "-"
                    + line.get("SER_TRR_SLP");
            throw new OnerpBizException(preInvNo + " 선급지결 내역이 존재하지 않습니다.");
        }

        Map<String, Object> applyCancelParams = new HashMap<>(rAcprepayApply);
        applyCancelParams.put("mkOfficeId", line.get("MK_OFFICE_ID"));
        applyCancelParams.put("mkDept", line.get("MK_DEPT_PAY_CERTF"));
        applyCancelParams.put("mkDate", line.get("MK_DATE_PAY_CERTF"));
        applyCancelParams.put("ser", line.get("SER_PAY_CERTF"));
        applyCancelParams.put("seq", line.get("SEQ_PAY_CERTF"));

        applyCancelParams.put("applyOfficeId", line.get("MK_OFFICE_ID"));
        applyCancelParams.put("applyDept", insertParams.get("dept"));
        applyCancelParams.put("applyDate", insertParams.get("glDate"));
        applyCancelParams.put("applySer", insertParams.get("ser"));
        applyCancelParams.put("applySeqNum", line.get("SEQ_PAY_CERTF"));

        applyCancelParams.put("invoiceNo", insertParams.get("invoiceNo"));
        applyCancelParams.put("userId", insertParams.get("userId"));
        applyCancelParams.put("programId", "ApInvCancel");
        applyCancelParams.put("terminalId", "ApInvCancel");

        apInvCancelMapper.insertPrepayApplyCancel(applyCancelParams);

        // 원본 선급금 헤더의 적용 금액 복구
        Map<String, Object> prepayHeaderUpdate = new HashMap<>();
        prepayHeaderUpdate.put("mkOfficeId", rAcprepayApply.get("MK_OFFICE_ID"));
        prepayHeaderUpdate.put("mkDept", rAcprepayApply.get("MK_DEPT_PAY_CERTF"));
        prepayHeaderUpdate.put("mkDate", rAcprepayApply.get("MK_DATE_PAY_CERTF"));
        prepayHeaderUpdate.put("ser", rAcprepayApply.get("SER_PAY_CERTF"));
        prepayHeaderUpdate.put("appliedAmount", rAcprepayApply.get("APPLIED_AMOUNT"));
        prepayHeaderUpdate.put("appliedFrgnAmount", rAcprepayApply.get("APPLIED_FRGN_AMOUNT"));

        apInvCancelMapper.updatePrepayHeader(prepayHeaderUpdate);

        // selectKey에 의해 applyCancelParams에 담긴 newApplySeq 반환
        Object newApplySeq = applyCancelParams.get("newApplySeq");
        return newApplySeq != null ? String.valueOf(newApplySeq) : null;
    }
}
