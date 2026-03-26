/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApPaymentService.java (backend-project)
 * 설명        : 지급 처리 서비스
 * 변경이력    :
 * - 2026.02.25 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ap.payment.mapper.ApPaymentMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(rollbackFor = Exception.class)
public class ApPaymentService {

    private final ApPaymentMapper apPaymentMapper;
    private final GlInterfaceService glInterfaceService;

    /**
     * <pre>
     * 1. MethodName : createApPaySlip
     * 2. Description: 지급처리 전표(GL Slip)를 생성합니다. (AS-IS P_CRT_AP_PAY_SLIP 포팅)
     * </pre>
     * 
     * @param params 파라미터 맵 (paymentId, gCurr, userId 등)
     * @return 생성 결과 정보 (accSlpId 포함)
     */
    public Map<String, Object> createApPaySlip(Map<String, Object> params) {
        String paymentId = getString(params, "paymentId");
        String gCurr = getString(params, "gCurr");
        String userId = getString(params, "userId");

        // Audit 정보 파싱
        if (userId == null || userId.isEmpty()) {
            @SuppressWarnings("unchecked")
            Map<String, String> audit = (Map<String, String>) params.get("audit");
            if (audit != null)
                userId = audit.get("user");
        }

        Map<String, Object> result = new HashMap<>();

        // 00. AP 지급 헤더 정보 조회
        Map<String, Object> acpayment = apPaymentMapper.selectAcpaymentForSlip(params);
        if (acpayment == null) {
            throw new RuntimeException("지급내역이 존재하지 않습니다!!");
        }

        // userId가 없을 경우 DB 정보에서 보완
        if (userId == null || userId.isEmpty()) {
            userId = getString(acpayment, "userId");
        }

        String officeId = getString(acpayment, "officeId");
        if (officeId == null || officeId.isEmpty())
            officeId = getString(acpayment, "OFFICEID");
        if (officeId == null || officeId.isEmpty())
            officeId = getString(acpayment, "OFFICE_ID");

        if (officeId == null || officeId.isEmpty()) {
            officeId = getString(params, "officeId");
            if (officeId == null || officeId.isEmpty())
                officeId = getString(params, "OFFICE_ID");
        }

        Object payDateObj = acpayment.get("payDate");
        if (payDateObj == null)
            payDateObj = acpayment.get("PAYDATE");
        if (payDateObj == null)
            payDateObj = acpayment.get("PAY_DATE");
        String payDateStr = formatDate(payDateObj);

        // 00.3 GL 마감 여부 체크
        String closingYn = apPaymentMapper.checkClosing(officeId, payDateStr);
        if ("Y".equals(closingYn)) {
            throw new RuntimeException("GL " + payDateStr.substring(0, 4) + "년 " + payDateStr.substring(4, 6)
                    + "월 Period Closing 되었습니다!!");
        }

        // 적용 유형 및 지급 그룹명 조회
        String apApplyType = apPaymentMapper.selectCmetcName(officeId, "BASICD", "AP_APPLY_TYPE");
        String payGrpName = apPaymentMapper.selectCmetcName(officeId, "PAYGRP", getString(acpayment, "cstPayMthd"));
        if (apApplyType == null || apApplyType.isEmpty())
            apApplyType = "S";

        // 01. GL 전표 헤더 설정
        long jobIdNum = apPaymentMapper.selectGlInterfaceSeq();
        String jobId = "AP" + String.format("%09d", jobIdNum);

        Map<String, Object> glIf = new HashMap<>();
        glIf.put("jobId", jobId);
        glIf.put("userId", userId);
        glIf.put("hBltOfficeId", officeId);
        glIf.put("hBltDeptAckSlp", "MSD");
        glIf.put("hBltDateAckSlp", payDateStr);
        glIf.put("hMakeDept", getString(acpayment, "mkDept"));
        glIf.put("hOrgId", getString(acpayment, "orgId"));
        glIf.put("hSlipType", "P");
        glIf.put("hSlipSrc", "P02");
        glIf.put("hSourceTable", "ACCT.ACPAYMENT");
        glIf.put("hKeyFieldNames", "PAYMENT_ID");
        glIf.put("hKeyDataType", "NUMBER");
        glIf.put("hKeyValue", paymentId);
        glIf.put("hReference1", paymentId);
        glIf.put("hCurrUnit", getString(acpayment, "curr"));
        glIf.put("hDescription", getString(acpayment, "description"));
        glIf.put("status", "N");

        int cnt = 1;

        // 02. GL 전표 대변(Cr) 설정
        String cstPayMthd = getString(acpayment, "cstPayMthd");
        BigDecimal accountedAmt = getBigDecimal(acpayment, "accountedAmt");
        BigDecimal enteredAmt = getBigDecimal(acpayment, "enteredAmt");

        String dDrCrType = "C";
        BigDecimal dAmount = accountedAmt;
        BigDecimal dAmountFr = enteredAmt;
        if ("99".equals(cstPayMthd)) { // 환불/반제
            dDrCrType = "D";
            dAmount = accountedAmt.negate();
            dAmountFr = enteredAmt.negate();
        }

        glIf.put("dLineNumber", cnt);
        glIf.put("dGlDate", payDateStr);
        glIf.put("dDrCrType", dDrCrType);
        glIf.put("dAmount", dAmount);
        glIf.put("dAmountFr", dAmountFr);
        glIf.put("dCurr", acpayment.get("curr"));
        glIf.put("dExchgRate", getBigDecimal(acpayment, "exRate"));
        glIf.put("dExRateType", getString(acpayment, "exType") != null ? getString(acpayment, "exType") : "User");
        glIf.put("dFromSource", "ACCT.ACPAYMENT");
        glIf.put("dSourceId", paymentId);
        glIf.put("dPssnDept", getString(acpayment, "attribute8"));
        glIf.put("dDvs", getString(acpayment, "dvs"));
        glIf.put("dOrgId", getString(acpayment, "orgId"));
        glIf.put("dAccMgmtNbr3", getString(acpayment, "custno"));
        glIf.put("dDescription",
                "(" + payGrpName + ")"
                        + (getString(acpayment, "description") != null ? getString(acpayment, "description") : ""));
        glIf.put("serActCertf", paymentId);
        glIf.put("dAccountCode", getString(acpayment, "accCode"));

        Map<String, Object> mgmtOpts = apPaymentMapper.selectAcacccdeMgmtOpts(officeId,
                getString(acpayment, "accCode"));
        String accMgmtNbr1Type = getString(mgmtOpts, "accMgmtNbr1Type");
        String accMgmtNbr2Type = getString(mgmtOpts, "accMgmtNbr2Type");
        String occurDateOpt = getString(mgmtOpts, "occurDateOpt");
        String maturDateOpt = getString(mgmtOpts, "maturDateOpt");

        if ("01".equals(accMgmtNbr1Type)) {
            glIf.put("dAccMgmtNbr1Type", "01");
            glIf.put("dAccMgmtNbr1", getString(acpayment, "bankCode"));
            glIf.put("dAccMgmtNbr2Type", "06");
            glIf.put("dAccMgmtNbr2", getString(acpayment, "acctNbr"));
        } else {
            glIf.put("dAccMgmtNbr1Type", "03");
            glIf.put("dAccMgmtNbr1", getString(acpayment, "custno"));
            if ("16".equals(accMgmtNbr2Type)) {
                glIf.put("dAccMgmtNbr2Type", "16");
                glIf.put("dAccMgmtNbr2", getString(acpayment, "payNoteNo"));
            } else {
                glIf.put("dAccMgmtNbr2Type", null);
                glIf.put("dAccMgmtNbr2", null);
            }
        }

        if ("75".equals(cstPayMthd)) {
            Map<String, Object> noteMap = apPaymentMapper
                    .selectCtrNoteReceivableForSlip(getString(acpayment, "payNoteNo"));
            if (noteMap != null) {
                if ("1".equals(occurDateOpt == null ? "2" : occurDateOpt)) {
                    glIf.put("dOccurDate", formatDate(noteMap.get("issueDate")));
                }
                if ("1".equals(maturDateOpt == null ? "2" : maturDateOpt)) {
                    glIf.put("dMaturDate", formatDate(noteMap.get("matureDate")));
                }
            }
        }

        apPaymentMapper.insertGlInterface(glIf);

        // 03. AP 송장 헤더(차변/DR) 설정
        List<Map<String, Object>> invList = apPaymentMapper.selectAcinvpaymentForSlip(params);
        BigDecimal sumGainLoss = BigDecimal.ZERO;
        BigDecimal sumEvaluGainLoss = BigDecimal.ZERO;

        for (Map<String, Object> inv : invList) {
            cnt++;
            String invCurr = getString(inv, "invCurr");
            String invGlDateStr = formatDate(inv.get("invGlDate"));
            BigDecimal evaluInvAcctAmt = getBigDecimal(inv, "evaluInvAcctAmt");
            BigDecimal invAcctAmt = getBigDecimal(inv, "invAcctAmt");
            BigDecimal invEntAmt = getBigDecimal(inv, "invEntAmt");
            BigDecimal evaluExRate = getBigDecimal(inv, "evaluExRate");
            BigDecimal invExRate = getBigDecimal(inv, "invExRate");
            String invExType = getString(inv, "invExType");
            String custno = getString(inv, "custno");
            String billToCust = apPaymentMapper.selectCdCustomerBillToCust(custno);
            if (billToCust == null || billToCust.isEmpty())
                billToCust = custno;

            sumGainLoss = sumGainLoss.add(getBigDecimal(inv, "gainLossAmt"));
            sumEvaluGainLoss = sumEvaluGainLoss.add(getBigDecimal(inv, "evaluGainLossAmt"));

            glIf.put("dLineNumber", cnt);
            glIf.put("dDrCrType", "99".equals(cstPayMthd) ? "C" : "D");

            boolean isEvalu = !invCurr.equals(gCurr) && "E".equals(apApplyType)
                    && payDateStr.substring(0, 4).compareTo(invGlDateStr.substring(0, 4)) > 0;

            if (isEvalu) {
                glIf.put("dAmount", "99".equals(cstPayMthd) ? evaluInvAcctAmt.negate() : evaluInvAcctAmt);
            } else {
                glIf.put("dAmount", "99".equals(cstPayMthd) ? invAcctAmt.negate() : invAcctAmt);
            }
            glIf.put("dAmountFr", "99".equals(cstPayMthd) ? invEntAmt.negate() : invEntAmt);
            glIf.put("dCurr", invCurr);
            glIf.put("mkOfficeId", getString(inv, "mkOfficeId"));
            glIf.put("mkDeptActCertf", getString(inv, "mkDept"));
            glIf.put("mkDateActCertf", getString(inv, "mkDate"));
            glIf.put("serActCertf", getString(inv, "mkSer"));

            if (invCurr.equals(gCurr)) {
                glIf.put("dExchgRate", 1);
                glIf.put("dExRateType", "User");
            } else {
                if (isEvalu) {
                    glIf.put("dExchgRate", evaluExRate);
                    glIf.put("dExRateType", "Daily Rate");
                } else {
                    glIf.put("dExchgRate", invExRate);
                    glIf.put("dExRateType", invExType != null ? invExType : "User");
                }
            }

            glIf.put("dPssnDept", getString(inv, "pssnDept"));
            glIf.put("dDvs", getString(inv, "dvs"));
            glIf.put("dOrgId", getString(inv, "hOrgId"));
            glIf.put("dAccMgmtNbr3", billToCust);
            glIf.put("dDescription",
                    "(" + payGrpName + ")"
                            + (getString(inv, "description") != null ? getString(inv, "description") : ""));
            glIf.put("dFromSource", "ACCT.ACPAYMENT");
            glIf.put("dSourceId", paymentId);
            glIf.put("dAccountCode", getString(inv, "invAccCode"));

            glIf.put("dAccMgmtNbr1Type", "03");
            glIf.put("dAccMgmtNbr1", billToCust);
            glIf.put("dAccMgmtNbr2Type", getString(inv, "accMgmtNbr2Type"));
            glIf.put("dAccMgmtNbr2", getString(inv, "accMgmtNbr2"));

            glIf.put("dOccurDate", null);
            glIf.put("dMaturDate", null);

            apPaymentMapper.insertGlInterface(glIf);
        }

        // 04. 외환차손익 처리
        if ("99".equals(cstPayMthd)) {
            sumGainLoss = sumGainLoss.negate();
            sumEvaluGainLoss = sumEvaluGainLoss.negate();
        }

        boolean hasGainLoss = ("S".equals(apApplyType) && sumGainLoss.compareTo(BigDecimal.ZERO) != 0) ||
                ("E".equals(apApplyType) && sumGainLoss.compareTo(BigDecimal.ZERO) != 0) ||
                (sumEvaluGainLoss.compareTo(BigDecimal.ZERO) != 0 && "E".equals(apApplyType));

        if (hasGainLoss) {
            cnt++;
            glIf.put("dLineNumber", cnt);
            glIf.put("dGlDate", payDateStr);
            glIf.put("dFromSource", "ACCT.ACPAYMENT");
            glIf.put("dSourceId", paymentId);
            glIf.put("dDescription", "(" + payGrpName + ")Gain/Loss");
            glIf.put("dCurr", gCurr);
            glIf.put("dExchgRate", 1);
            glIf.put("dExRateType", "User");
            glIf.put("dAccMgmtNbr1Type", null);
            glIf.put("dAccMgmtNbr1", null);
            glIf.put("dAccMgmtNbr2Type", null);
            glIf.put("dAccMgmtNbr2", null);

            glIf.put("mkOfficeId", null);
            glIf.put("mkDeptActCertf", null);
            glIf.put("mkDateActCertf", null);
            glIf.put("serActCertf", null);

            Map<String, Object> firstInv = !invList.isEmpty() ? invList.get(0) : null;
            if (firstInv != null) {
                glIf.put("dPssnDept", getString(firstInv, "pssnDept"));
                glIf.put("dDvs", getString(firstInv, "dvs"));
                glIf.put("dOrgId", getString(firstInv, "hOrgId"));
                String billToCust = apPaymentMapper.selectCdCustomerBillToCust(getString(firstInv, "custno"));
                if (billToCust == null || billToCust.isEmpty())
                    billToCust = getString(firstInv, "custno");
                glIf.put("dAccMgmtNbr3", billToCust);
            } else {
                glIf.put("dAccMgmtNbr3", null);
            }

            BigDecimal fxAmt = BigDecimal.ZERO;
            if ("S".equals(apApplyType)
                    || ("E".equals(apApplyType) && sumEvaluGainLoss.compareTo(BigDecimal.ZERO) == 0)) {
                fxAmt = sumGainLoss;
            } else if ("E".equals(apApplyType) && sumEvaluGainLoss.compareTo(BigDecimal.ZERO) != 0) {
                fxAmt = sumEvaluGainLoss;
            }

            if (fxAmt.compareTo(BigDecimal.ZERO) < 0) {
                if ("99".equals(cstPayMthd)) {
                    glIf.put("dDrCrType", "C");
                    glIf.put("dAccountCode",
                            apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXG", "*DEFAULT"));
                } else {
                    glIf.put("dDrCrType", "D");
                    glIf.put("dAccountCode",
                            apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXL", "*DEFAULT"));
                }
                glIf.put("dAmount", fxAmt.negate());
                glIf.put("dAmountFr", fxAmt.negate());
            } else {
                if ("99".equals(cstPayMthd)) {
                    glIf.put("dDrCrType", "D");
                    glIf.put("dAccountCode",
                            apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXL", "*DEFAULT"));
                } else {
                    glIf.put("dDrCrType", "C");
                    glIf.put("dAccountCode",
                            apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXG", "*DEFAULT"));
                }
                glIf.put("dAmount", fxAmt);
                glIf.put("dAmountFr", fxAmt);
            }

            apPaymentMapper.insertGlInterface(glIf);
        }

        // 05. GL 임포트 호출
        GlInterfaceImportRequest importRequest = GlInterfaceImportRequest.builder()
                .jobId(jobId)
                .delIfTable("N")
                .commit("Y")
                .build();
        GlInterfaceResultResponse importResponse = glInterfaceService.importGlInterface(importRequest);

        if ("S".equals(importResponse.getPResult())) {
            // 성공
            Long accSlpId = importResponse.getSlpHeaderId();
            Map<String, Object> updateParams = new HashMap<>();
            updateParams.put("paymentId", paymentId);
            updateParams.put("accSlpId", accSlpId);
            apPaymentMapper.updateAcpaymentAccSlpId(updateParams);

            result.put("success", true);
            result.put("accSlpId", accSlpId);
        } else {
            throw new RuntimeException("GL 분개 임포트 실패: " + importResponse.getPErrbuff());
        }

        return result;
    }

    /**
     * <pre>
     * 1. MethodName : createApPaySlipBatch
     * 2. Description: 일괄결재(formId 61) 지급처리 전표(GL Slip)를 생성합니다.
     *                 (AS-IS P_CRT_AP_PAY_SLIP_BATCH 포팅)
     *
     * 구소스와의 차이점:
     *   - 건별결재(createApPaySlip): payment_id를 키로 단건 처리
     *   - 일괄결재(createApPaySlipBatch): doc_id를 키로 복수 payment를
     *     단일 job_id / 단일 GL 헤더 아래 묶어서 일괄 전표생성
     *
     * 전표 생성 흐름:
     *   00. 전표 중복 방지 체크 (acc_slp_id != 0 이면 오류)
     *   01. GL 헤더 설정 (MIN pay_date, 집약된 description, MIN payment_id 기준)
     *   02. 각 payment_id 루프
     *       - CR 라인 (지급 대변)
     *       - 연결된 acinvpayment DR 라인 (지결 차변)
     *       - 외환차손익 라인 (해당 시)
     *   03. GL Import 호출
     *   04. doc_id 기준 acc_slp_id 일괄 업데이트
     * </pre>
     *
     * @param docId 결재 문서 ID (acpayment.doc_id)
     * @param gCurr 기준 통화 (예: "KRW")
     * @return 생성 결과 정보 (accSlpId 포함)
     */
    public Map<String, Object> createApPaySlipBatch(Long docId, String gCurr) {
        log.info("[AP-BATCH] P_CRT_AP_PAY_SLIP_BATCH 시작: docId={}, gCurr={}", docId, gCurr);

        // 00. 전표 중복 생성 방지 체크 (구소스: IF nvl(r_acpayment.acc_slp_id, 0) <> 0)
        List<Map<String, Object>> acpaymentList = apPaymentMapper.selectAcpaymentListByDocId(docId);
        if (acpaymentList == null || acpaymentList.isEmpty()) {
            throw new RuntimeException("[AP-BATCH] doc_id=" + docId + " 에 해당하는 지급내역이 없습니다.");
        }
        for (Map<String, Object> acpay : acpaymentList) {
            int existSlpId = getInt(acpay, "accSlpId");
            if (existSlpId != 0) {
                throw new RuntimeException("[AP-BATCH] 이미 전표가 생성된 지급건이 포함되어 있습니다. paymentId="
                        + getString(acpay, "paymentId") + ", accSlpId=" + existSlpId);
            }
        }

        // 01. 배치 GL 헤더 집계 정보 조회
        // 구소스: SELECT MIN(pay_date), MIN(desc)||' 외 '||count||'건', MIN(payment_id) FROM
        // acpayment WHERE doc_id=p_doc_id
        Map<String, Object> batchHeader = apPaymentMapper.selectAcpaymentBatchHeader(docId);
        if (batchHeader == null) {
            throw new RuntimeException("[AP-BATCH] 배치 헤더 집계 조회 실패: docId=" + docId);
        }

        String officeId = getString(batchHeader, "officeId");
        String payDateStr = formatDate(batchHeader.get("minPayDate"));
        String description = getString(batchHeader, "description");
        String hPaymentId = getString(batchHeader, "minPaymentId"); // 헤더 기준 representative payment_id

        // GL 마감 여부 체크
        String closingYn = apPaymentMapper.checkClosing(officeId, payDateStr);
        if ("Y".equals(closingYn)) {
            throw new RuntimeException("[AP-BATCH] GL " + payDateStr.substring(0, 4) + "년 "
                    + payDateStr.substring(4, 6) + "월 Period Closing 되었습니다.");
        }

        // 적용 유형 조회
        String apApplyType = apPaymentMapper.selectCmetcName(officeId, "BASICD", "AP_APPLY_TYPE");
        if (apApplyType == null || apApplyType.isEmpty())
            apApplyType = "S";

        // 01. GL Interface Job ID 채번 (단일 job_id로 전체 일괄 처리)
        long jobIdNum = apPaymentMapper.selectGlInterfaceSeq();
        String jobId = "AP" + String.format("%09d", jobIdNum);

        // GL 헤더 공통 값 설정 (구소스 P_CRT_AP_PAY_SLIP_BATCH GL 헤더 설정 참고)
        Map<String, Object> glIf = new HashMap<>();
        glIf.put("jobId", jobId);
        glIf.put("status", "N");
        glIf.put("hBltOfficeId", officeId);
        glIf.put("hBltDeptAckSlp", "MSD");
        glIf.put("hBltDateAckSlp", payDateStr);
        glIf.put("hMakeDept", "102"); // 구소스: '102' 하드코딩(일괄결재)
        glIf.put("hOrgId", getString(batchHeader, "orgId"));
        glIf.put("hSlipType", "P");
        glIf.put("hSlipSrc", "P02");
        glIf.put("hSourceTable", "ACCT.ACPAYMENT");
        glIf.put("hKeyFieldNames", "PAYMENT_ID");
        glIf.put("hKeyDataType", "NUMBER");
        glIf.put("hKeyValue", hPaymentId);
        glIf.put("hReference1", hPaymentId);
        glIf.put("hCurrUnit", getString(batchHeader, "curr"));
        glIf.put("hDescription", description);

        int cnt = 0;

        // 02. 각 payment_id 루프 처리 (구소스: CURSOR c_acpayment LOOP)
        for (Map<String, Object> acpayment : acpaymentList) {
            String paymentId = getString(acpayment, "paymentId");
            String cstPayMthd = getString(acpayment, "cstPayMthd");
            String payGrpName = apPaymentMapper.selectCmetcName(officeId, "PAYGRP", cstPayMthd);
            if (payGrpName == null)
                payGrpName = "";

            BigDecimal accountedAmt = getBigDecimal(acpayment, "accountedAmt");
            BigDecimal enteredAmt = getBigDecimal(acpayment, "enteredAmt");
            String payLineDateStr = formatDate(acpayment.get("payDate"));
            glIf.put("userId", getString(acpayment, "userId"));

            // ─ 02-A. CR 라인 (지급 대변): 구소스 02. "Setting GL Slip Cr." ─
            cnt++;
            String dDrCrType = "C";
            BigDecimal dAmount = accountedAmt;
            BigDecimal dAmountFr = enteredAmt;
            if ("99".equals(cstPayMthd)) { // Refund
                dDrCrType = "D";
                dAmount = accountedAmt.negate();
                dAmountFr = enteredAmt.negate();
            }

            glIf.put("dLineNumber", cnt);
            glIf.put("dGlDate", payLineDateStr);
            glIf.put("dDrCrType", dDrCrType);
            glIf.put("dAmount", dAmount);
            glIf.put("dAmountFr", dAmountFr);
            glIf.put("dCurr", getString(acpayment, "curr"));
            glIf.put("dExchgRate", getBigDecimal(acpayment, "exRate"));
            glIf.put("dExRateType", getString(acpayment, "exType") != null ? getString(acpayment, "exType") : "User");
            glIf.put("dFromSource", "ACCT.ACPAYMENT");
            glIf.put("dSourceId", paymentId);
            glIf.put("dPssnDept", getString(acpayment, "attribute8"));
            glIf.put("dDvs", getString(acpayment, "dvs"));
            glIf.put("dOrgId", getString(acpayment, "orgId"));
            glIf.put("dAccMgmtNbr3", getString(acpayment, "custno"));
            glIf.put("dDescription", "(" + payGrpName + ")" + getString(acpayment, "description"));
            glIf.put("serActCertf", paymentId);
            glIf.put("dAccountCode", getString(acpayment, "accCode"));
            glIf.put("mkOfficeId", null);
            glIf.put("mkDeptActCertf", null);
            glIf.put("mkDateActCertf", null);
            glIf.put("dOccurDate", null);
            glIf.put("dMaturDate", null);

            // 계정과목 관리옵션 조회
            Map<String, Object> mgmtOpts = apPaymentMapper.selectAcacccdeMgmtOpts(officeId,
                    getString(acpayment, "accCode"));
            String accMgmtNbr1Type = getString(mgmtOpts, "accMgmtNbr1Type");
            String accMgmtNbr2Type = getString(mgmtOpts, "accMgmtNbr2Type");
            String occurDateOpt = getString(mgmtOpts, "occurDateOpt");
            String maturDateOpt = getString(mgmtOpts, "maturDateOpt");

            if ("01".equals(accMgmtNbr1Type)) {
                glIf.put("dAccMgmtNbr1Type", "01");
                glIf.put("dAccMgmtNbr1", getString(acpayment, "bankCode"));
                glIf.put("dAccMgmtNbr2Type", "06");
                glIf.put("dAccMgmtNbr2", getString(acpayment, "acctNbr"));
            } else {
                glIf.put("dAccMgmtNbr1Type", "03");
                glIf.put("dAccMgmtNbr1", getString(acpayment, "custno"));
                if ("16".equals(accMgmtNbr2Type)) {
                    glIf.put("dAccMgmtNbr2Type", "16");
                    glIf.put("dAccMgmtNbr2", getString(acpayment, "payNoteNo"));
                } else {
                    glIf.put("dAccMgmtNbr2Type", null);
                    glIf.put("dAccMgmtNbr2", null);
                }
            }

            // 배서어음(75) 처리 (구소스: 어음정보로 occur_date/matur_date 설정)
            if ("75".equals(cstPayMthd)) {
                Map<String, Object> noteMap = apPaymentMapper
                        .selectCtrNoteReceivableForSlip(getString(acpayment, "payNoteNo"));
                if (noteMap != null) {
                    if ("1".equals(occurDateOpt == null ? "2" : occurDateOpt)) {
                        glIf.put("dOccurDate", formatDate(noteMap.get("issueDate")));
                    }
                    if ("1".equals(maturDateOpt == null ? "2" : maturDateOpt)) {
                        glIf.put("dMaturDate", formatDate(noteMap.get("matureDate")));
                    }
                }
            }

            apPaymentMapper.insertGlInterface(glIf);
            log.debug("[AP-BATCH] CR 라인 INSERT 완료: paymentId={}, cnt={}", paymentId, cnt);

            // ─ 02-B. DR 라인 (지결 차변): 구소스 CURSOR c_inv LOOP ─
            Map<String, Object> invSlipParams = new HashMap<>();
            invSlipParams.put("paymentId", paymentId);
            List<Map<String, Object>> invList = apPaymentMapper.selectAcinvpaymentForSlip(invSlipParams);

            BigDecimal sumGainLoss = BigDecimal.ZERO;
            BigDecimal sumEvaluGainLoss = BigDecimal.ZERO;

            for (Map<String, Object> inv : invList) {
                cnt++;
                String invCurr = getString(inv, "invCurr");
                String invGlDateStr = formatDate(inv.get("invGlDate"));
                BigDecimal evaluInvAcctAmt = getBigDecimal(inv, "evaluInvAcctAmt");
                BigDecimal invAcctAmt = getBigDecimal(inv, "invAcctAmt");
                BigDecimal invEntAmt = getBigDecimal(inv, "invEntAmt");
                BigDecimal evaluExRate = getBigDecimal(inv, "evaluExRate");
                BigDecimal invExRate = getBigDecimal(inv, "invExRate");
                String invExType = getString(inv, "invExType");

                sumGainLoss = sumGainLoss.add(getBigDecimal(inv, "gainLossAmt"));
                sumEvaluGainLoss = sumEvaluGainLoss.add(getBigDecimal(inv, "evaluGainLossAmt"));

                String billToCust = apPaymentMapper.selectCdCustomerBillToCust(getString(inv, "invCustno"));
                if (billToCust == null || billToCust.isEmpty())
                    billToCust = getString(inv, "invCustno");

                boolean isEvalu = invCurr != null && !invCurr.equals(gCurr)
                        && "E".equals(apApplyType)
                        && invGlDateStr != null
                        && payLineDateStr.substring(0, 4).compareTo(invGlDateStr.substring(0, 4)) > 0;

                glIf.put("dLineNumber", cnt);
                glIf.put("dGlDate", payLineDateStr);
                glIf.put("dDrCrType", "99".equals(cstPayMthd) ? "C" : "D");
                if (isEvalu) {
                    glIf.put("dAmount", "99".equals(cstPayMthd) ? evaluInvAcctAmt.negate() : evaluInvAcctAmt);
                } else {
                    glIf.put("dAmount", "99".equals(cstPayMthd) ? invAcctAmt.negate() : invAcctAmt);
                }
                glIf.put("dAmountFr", "99".equals(cstPayMthd) ? invEntAmt.negate() : invEntAmt);
                glIf.put("dCurr", invCurr);
                glIf.put("mkOfficeId", getString(inv, "mkOfficeId"));
                glIf.put("mkDeptActCertf", getString(inv, "mkDept"));
                glIf.put("mkDateActCertf", getString(inv, "mkDate"));
                glIf.put("serActCertf", getString(inv, "mkSer"));

                if (invCurr != null && invCurr.equals(gCurr)) {
                    glIf.put("dExchgRate", 1);
                    glIf.put("dExRateType", "User");
                } else {
                    if (isEvalu) {
                        glIf.put("dExchgRate", evaluExRate);
                        glIf.put("dExRateType", "Daily Rate");
                    } else {
                        glIf.put("dExchgRate", invExRate);
                        glIf.put("dExRateType", invExType != null ? invExType : "User");
                    }
                }

                glIf.put("dPssnDept", getString(inv, "pssnDept"));
                glIf.put("dDvs", getString(inv, "dvs"));
                glIf.put("dOrgId", getString(inv, "hOrgId"));
                glIf.put("dAccMgmtNbr3", billToCust);
                glIf.put("dDescription", "(" + payGrpName + ")" + getString(inv, "description"));
                glIf.put("dFromSource", "ACCT.ACPAYMENT");
                glIf.put("dSourceId", paymentId);
                glIf.put("dAccountCode", getString(inv, "invAccCode"));
                glIf.put("dAccMgmtNbr1Type", "03");
                glIf.put("dAccMgmtNbr1", billToCust);
                glIf.put("dAccMgmtNbr2Type", getString(inv, "accMgmtNbr2Type"));
                glIf.put("dAccMgmtNbr2", getString(inv, "accMgmtNbr2"));
                glIf.put("dOccurDate", null);
                glIf.put("dMaturDate", null);

                apPaymentMapper.insertGlInterface(glIf);
                log.debug("[AP-BATCH] DR 라인 INSERT 완료: paymentId={}, mkSer={}, cnt={}", paymentId,
                        getString(inv, "mkSer"), cnt);
            }

            // ─ 02-C. 외환차손익 라인 (구소스: 외환차손익 계산 로직) ─
            if ("99".equals(cstPayMthd)) {
                sumGainLoss = sumGainLoss.negate();
                sumEvaluGainLoss = sumEvaluGainLoss.negate();
            }

            boolean hasGainLoss = ("S".equals(apApplyType) && sumGainLoss.compareTo(BigDecimal.ZERO) != 0)
                    || ("E".equals(apApplyType) && sumGainLoss.compareTo(BigDecimal.ZERO) != 0)
                    || ("E".equals(apApplyType) && sumEvaluGainLoss.compareTo(BigDecimal.ZERO) != 0);

            if (hasGainLoss) {
                cnt++;
                BigDecimal fxAmt = BigDecimal.ZERO;
                if ("S".equals(apApplyType)
                        || ("E".equals(apApplyType) && sumEvaluGainLoss.compareTo(BigDecimal.ZERO) == 0)) {
                    fxAmt = sumGainLoss;
                } else if ("E".equals(apApplyType) && sumEvaluGainLoss.compareTo(BigDecimal.ZERO) != 0) {
                    fxAmt = sumEvaluGainLoss;
                }

                glIf.put("dLineNumber", cnt);
                glIf.put("dGlDate", payLineDateStr);
                glIf.put("dFromSource", "ACCT.ACPAYMENT");
                glIf.put("dSourceId", paymentId);
                glIf.put("dDescription", "(" + payGrpName + ")Gain/Loss");
                glIf.put("dCurr", gCurr);
                glIf.put("dExchgRate", 1);
                glIf.put("dExRateType", "User");
                glIf.put("dAccMgmtNbr1Type", null);
                glIf.put("dAccMgmtNbr1", null);
                glIf.put("dAccMgmtNbr2Type", null);
                glIf.put("dAccMgmtNbr2", null);
                glIf.put("mkOfficeId", null);
                glIf.put("mkDeptActCertf", null);
                glIf.put("mkDateActCertf", null);
                glIf.put("serActCertf", null);
                glIf.put("dOccurDate", null);
                glIf.put("dMaturDate", null);

                if (!invList.isEmpty()) {
                    Map<String, Object> firstInv = invList.get(0);
                    glIf.put("dPssnDept", getString(firstInv, "pssnDept"));
                    glIf.put("dDvs", getString(firstInv, "dvs"));
                    glIf.put("dOrgId", getString(firstInv, "hOrgId"));
                    String billToCust = apPaymentMapper.selectCdCustomerBillToCust(getString(firstInv, "invCustno"));
                    if (billToCust == null || billToCust.isEmpty())
                        billToCust = getString(firstInv, "invCustno");
                    glIf.put("dAccMgmtNbr3", billToCust);
                }

                if (fxAmt.compareTo(BigDecimal.ZERO) < 0) {
                    if ("99".equals(cstPayMthd)) {
                        glIf.put("dDrCrType", "C");
                        glIf.put("dAccountCode",
                                apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXG", "*DEFAULT"));
                    } else {
                        glIf.put("dDrCrType", "D");
                        glIf.put("dAccountCode",
                                apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXL", "*DEFAULT"));
                    }
                    glIf.put("dAmount", fxAmt.negate());
                    glIf.put("dAmountFr", fxAmt.negate());
                } else {
                    if ("99".equals(cstPayMthd)) {
                        glIf.put("dDrCrType", "D");
                        glIf.put("dAccountCode",
                                apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXL", "*DEFAULT"));
                    } else {
                        glIf.put("dDrCrType", "C");
                        glIf.put("dAccountCode",
                                apPaymentMapper.selectAutoAccCde(officeId, "AP", "PAYMENT", "FXG", "*DEFAULT"));
                    }
                    glIf.put("dAmount", fxAmt);
                    glIf.put("dAmountFr", fxAmt);
                }

                apPaymentMapper.insertGlInterface(glIf);
                log.debug("[AP-BATCH] 외환차손익 라인 INSERT 완료: paymentId={}, fxAmt={}", paymentId, fxAmt);
            }
        } // end payment loop

        // 03. GL Import 호출 (구소스: GL_INTERFACE_PKG.GL_IMPORT)
        log.info("[AP-BATCH] GL Import 시작: jobId={}, docId={}, 총 라인수={}", jobId, docId, cnt);
        GlInterfaceImportRequest importRequest = GlInterfaceImportRequest.builder()
                .jobId(jobId)
                .delIfTable("N")
                .commit("Y")
                .build();
        GlInterfaceResultResponse importResponse = glInterfaceService.importGlInterface(importRequest);

        if (!"S".equals(importResponse.getPResult())) {
            throw new RuntimeException("[AP-BATCH] GL 분개 임포트 실패: " + importResponse.getPErrbuff());
        }

        // 04. doc_id 기준 acc_slp_id 일괄 업데이트 (구소스: UPDATE ACCT.ACPAYMENT SET
        // DOC_ID=p_doc_id ... 처리 후)
        Long accSlpId = importResponse.getSlpHeaderId();
        Map<String, Object> updateParams = new HashMap<>();
        updateParams.put("docId", docId);
        updateParams.put("accSlpId", accSlpId);
        apPaymentMapper.updateAcpaymentAccSlpIdByDocId(updateParams);

        log.info("[AP-BATCH] P_CRT_AP_PAY_SLIP_BATCH 완료: docId={}, accSlpId={}, 처리 payment건수={}", docId, accSlpId,
                acpaymentList.size());

        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("accSlpId", accSlpId);
        result.put("count", acpaymentList.size());
        return result;
    }

    /**
     * <pre>
     * 1. MethodName : delApPayMain
     * 2. Description: 지급처리 내역을 삭제합니다. (AP_PAYMENT.P_DEL_AP_PAY_MAIN 포팅)
     * </pre>
     *
     * @param officeId   사업장 아이디
     * @param paymentId  지급 아이디
     * @param lang       국어
     * @param gCurr      기준 통화
     * @param userId     사용자 아이디
     * @param clientInfo 클라이언트 정보
     * @param screen     화면 명
     */

    public void delApPayMain(String officeId, String paymentId, String lang, String gCurr, String userId,
            String clientInfo, String screen) {
        Map<String, Object> params = new HashMap<>();
        params.put("officeId", officeId);
        params.put("paymentId", paymentId);
        params.put("lang", lang);
        params.put("gCurr", gCurr);

        // Audit params
        params.put("audit", new HashMap<String, String>() {
            {
                put("user", userId);
                put("screen", screen);
                put("clientInfo", clientInfo);
            }
        });

        // 00. 유효성 검증
        List<Map<String, Object>> validations = validateApPayForDelete(params);
        if (validations != null) {
            for (Map<String, Object> rec : validations) {
                int invApplyCnt = getInt(rec, "invApplyCnt");
                String desc = getString(rec, "description");
                String exptnTgt = getString(rec, "exptnTgt");
                int accSlpIdResult = getInt(rec, "accSlpId");
                String docIdStatus = getString(rec, "docIdStatus");
                String docId2Status = getString(rec, "docId2Status");
                int payNoteCnt = getInt(rec, "payNoteCnt");

                if (invApplyCnt > 0) {
                    throw new RuntimeException("지급된 선급금 Invoice 가 정산 되었습니다. 해당 Invoice를 먼저 삭제하세요.");
                } else if (desc != null && desc.toUpperCase().contains("CANCEL")) {
                    throw new RuntimeException("이미 캔슬된 지급건은 삭제할 수 없습니다.");
                } else if ("Y".equals(exptnTgt)) {
                    throw new RuntimeException("이미 전기되었습니다.");
                } else if (accSlpIdResult > 0) {
                    throw new RuntimeException("전표생성 되었습니다. 전표를 먼저 삭제해주세요.");
                } else if ("2".equals(docIdStatus)) {
                    throw new RuntimeException("지급처리 문서가 이미 결재중입니다.");
                } else if ("2".equals(docId2Status) || "3".equals(docId2Status)) {
                    throw new RuntimeException("자금집행 문서가 이미 결재중이거나 완료되었습니다.");
                } else if (payNoteCnt > 0) {
                    throw new RuntimeException("지급어음이 확정된 상태입니다. 확정취소후 진행하세요!");
                }
            }
        }

        Map<String, Object> acpaymentSummary = apPaymentMapper.selectAcpaymentSummary(params);
        if (acpaymentSummary == null) {
            throw new RuntimeException("지급내역이 존재하지 않습니다!!");
        }

        // 00-1. 마감 체크 (Closing Check 로직)
        String targetOfficeId = officeId;
        if (targetOfficeId == null || targetOfficeId.isEmpty()) {
            targetOfficeId = getString(acpaymentSummary, "officeId");
        }

        Object payDateObj = acpaymentSummary.get("payDate");
        String glDateStr = formatDate(payDateObj);

        if (glDateStr != null && glDateStr.length() >= 6) {
            // 모듈 마감 체크
            String closingModule = apPaymentMapper.checkClosingModule(targetOfficeId, "AP", glDateStr);
            if ("Y".equals(closingModule)) {
                throw new RuntimeException("AP " + glDateStr.substring(0, 4) + "년 " + glDateStr.substring(4, 6)
                        + "월 Period Closing 되었습니다!!");
            }

            // 마감 체크
            String closingGl = apPaymentMapper.checkClosing(targetOfficeId, glDateStr);
            if ("Y".equals(closingGl)) {
                throw new RuntimeException("GL " + glDateStr.substring(0, 4) + "년 " + glDateStr.substring(4, 6)
                        + "월 Period Closing 되었습니다!!");
            }
        }

        // History Backup
        apPaymentMapper.insertAcpaymentHistory(params);
        apPaymentMapper.insertAcinvpaymentHistory(params);

        Integer accSlpIdResult2 = (acpaymentSummary.get("accSlpId") == null) ? null
                : Integer.parseInt(acpaymentSummary.get("accSlpId").toString());

        // 01. GL전표 삭제
        if (accSlpIdResult2 != null && accSlpIdResult2 > 0) {
            delApPaySlip(officeId, accSlpIdResult2, lang);
            acpaymentSummary.put("accSlpId", null);
        }

        // 02. 지급지결자료 삭제 및 지결잔액 갱신
        List<Map<String, Object>> invList = apPaymentMapper.selectAcinvpaymentList(params);
        for (Map<String, Object> inv : invList) {
            Map<String, Object> invParams = new HashMap<>();
            invParams.put("paymentId", paymentId);
            invParams.put("mkOfficeId", inv.get("mkOfficeId"));
            invParams.put("mkDept", inv.get("mkDept"));
            invParams.put("mkDate", inv.get("mkDate"));
            invParams.put("mkSer", inv.get("mkSer"));
            invParams.put("gCurr", gCurr);

            delApInvPay(invParams);
            uptApInv(invParams);
        }

        // 03. 지급어음 삭제
        String payNoteNo = getString(acpaymentSummary, "payNoteNo");
        String cstPayMthd = getString(acpaymentSummary, "cstPayMthd");

        if (cstPayMthd != null) {
            Map<String, Object> noteParams = new HashMap<>();
            noteParams.put("officeId", officeId);
            noteParams.put("cstPayMthd", cstPayMthd);
            String noteYn = apPaymentMapper.selectNoteYn(noteParams);

            if ("Y".equals(noteYn) && payNoteNo != null && !payNoteNo.trim().isEmpty()) {
                Map<String, Object> delNoteParams = new HashMap<>();
                delNoteParams.put("officeId", officeId);
                delNoteParams.put("payNoteNo", payNoteNo);
                apPaymentMapper.deleteCtrNotePayable(delNoteParams);
            }
        }

        // 04. 지급삭제
        delApPay(paymentId);
    }

    /**
     * <pre>
     * 1. MethodName : validateApPayForDelete
     * 2. Description: 지급처리 삭제 유효성을 검증합니다.
     * </pre>
     * 
     * @param params 파라미터 맵
     * @return 유효성 검증 결과 리스트
     */
    private List<Map<String, Object>> validateApPayForDelete(Map<String, Object> params) {
        Map<String, Object> result = apPaymentMapper.validateApPayForDelete(params);
        return result != null ? List.of(result) : List.of();
    }

    /**
     * <pre>
     * 1. MethodName : delApPaySlip
     * 2. Description: 지급 전표를 삭제합니다. (P_DEL_AP_PAY_SLIP)
     * </pre>
     * 
     * @param officeId 사업장 아이디
     * @param accSlpId 전표 아이디
     * @param lang     언어
     */
    public void delApPaySlip(String officeId, int accSlpId, String lang) {
        Map<String, Object> params = new HashMap<>();
        params.put("officeId", officeId);
        params.put("accSlpId", accSlpId);
        params.put("lang", lang);

        // 00. 유효성 검증
        List<Map<String, Object>> validations = validateApPayForDelete(params);
        if (validations != null) {
            for (Map<String, Object> rec : validations) {
                int invApplyCnt = getInt(rec, "invApplyCnt");
                String desc = getString(rec, "description");
                String exptnTgt = getString(rec, "exptnTgt");
                String docIdStatus = getString(rec, "docIdStatus");
                String docId2Status = getString(rec, "docId2Status");
                int payNoteCnt = getInt(rec, "payNoteCnt");

                if (invApplyCnt > 0) {
                    throw new RuntimeException("지급된 선급금 Invoice 가 정산 되었습니다. 해당 Invoice를 먼저 삭제하세요.");
                } else if (desc != null && desc.toUpperCase().contains("CANCEL")) {
                    throw new RuntimeException("이미 캔슬된 지급건은 삭제할 수 없습니다.");
                } else if ("Y".equals(exptnTgt)) {
                    throw new RuntimeException("이미 전기되었습니다.");
                } else if ("2".equals(docIdStatus)) {
                    throw new RuntimeException("지급처리 문서가 이미 결재중입니다.");
                } else if ("2".equals(docId2Status) || "3".equals(docId2Status)) {
                    throw new RuntimeException("자금집행 문서가 이미 결재중이거나 완료되었습니다.");
                } else if (payNoteCnt > 0) {
                    throw new RuntimeException("지급어음이 확정된 상태입니다. 확정취소후 진행하세요!");
                }
            }
        }

        String posted = apPaymentMapper.selectPostYn(params);
        if ("Y".equals(posted)) {
            throw new RuntimeException("전표가 Posted 되었습니다!!");
        }

        apPaymentMapper.deleteApPaySlipLines(params);
        apPaymentMapper.deleteApPaySlipHeaders(params);
        apPaymentMapper.updateAcpaymentSlipIdNull(params);
    }

    /**
     * <pre>
     * 1. MethodName : delApInvPay
     * 2. Description: 지결 지급 내역을 삭제합니다. (P_DEL_AP_INV_PAY)
     * </pre>
     * 
     * @param params 파라미터 맵
     */
    public void delApInvPay(Map<String, Object> params) {
        apPaymentMapper.deleteAcinvpayment(params);
    }

    /**
     * <pre>
     * 1. MethodName : uptApInv
     * 2. Description: 지결 잔액을 갱신합니다. (P_UPT_AP_INV)
     * </pre>
     * 
     * @param params 파라미터 맵
     */
    public void uptApInv(Map<String, Object> params) {
        apPaymentMapper.updateAcpayctfhBalance(params);
        invStatus(params);
    }

    /**
     * <pre>
     * 1. MethodName : invStatus
     * 2. Description: 지결 상태를 갱신합니다. (P_INV_STATUS)
     * </pre>
     * 
     * @param params 파라미터 맵
     */
    public void invStatus(Map<String, Object> params) {
        Map<String, Object> payctfhInfo = apPaymentMapper.selectAcpayctfhInfo(params);
        if (payctfhInfo == null)
            return;

        String payHopeMthd = getString(payctfhInfo, "payHopeMthd");
        Object payCertfAckDate = payctfhInfo.get("payCertfAckDate");
        String currUnit = getString(payctfhInfo, "currUnit");
        String gCurr = getString(params, "gCurr");

        BigDecimal paidAmount = getBigDecimal(payctfhInfo, "paidAmount");
        BigDecimal reqAmt = getBigDecimal(payctfhInfo, "reqAmt");
        BigDecimal paidFrgnAmount = getBigDecimal(payctfhInfo, "paidFrgnAmount");
        BigDecimal frgnCurrAmt = getBigDecimal(payctfhInfo, "frgnCurrAmt");

        String status = "";

        if ("2".equals(payHopeMthd)) { // Prepayment
            if (payCertfAckDate == null) {
                status = apPaymentMapper.selectApInvStatus(params);
            } else {
                if (gCurr != null && gCurr.equals(currUnit)) {
                    if (paidAmount.compareTo(BigDecimal.ZERO) == 0) {
                        status = "A1";
                    } else if (paidAmount.compareTo(reqAmt) == 0) {
                        status = "FP";
                    } else {
                        status = "PP";
                    }
                } else {
                    if (paidFrgnAmount.compareTo(BigDecimal.ZERO) == 0) {
                        status = "A1";
                    } else if (paidFrgnAmount.compareTo(frgnCurrAmt) == 0) {
                        status = "FP";
                    } else {
                        status = "PP";
                    }
                }
            }

            Map<String, Object> prepayApply = apPaymentMapper.selectAcprepayApplySumsForPrepay(params);
            BigDecimal appliedAmount = getBigDecimal(prepayApply, "appliedAmount");
            BigDecimal appliedFrgnAmount = getBigDecimal(prepayApply, "appliedFrgnAmount");

            if (gCurr != null && gCurr.equals(currUnit)) {
                if (appliedAmount.compareTo(BigDecimal.ZERO) > 0) {
                    if (appliedAmount.compareTo(reqAmt) == 0) {
                        status = "FA";
                    } else {
                        status = "PA";
                    }
                }
            } else {
                if (appliedFrgnAmount.compareTo(BigDecimal.ZERO) > 0) {
                    if (appliedFrgnAmount.compareTo(frgnCurrAmt) == 0) {
                        status = "FA";
                    } else {
                        status = "PA";
                    }
                }
            }

        } else if ("1".equals(payHopeMthd)) { // Invoice
            if (payCertfAckDate == null) {
                status = apPaymentMapper.selectApInvStatus(params);
            } else {
                if (gCurr != null && gCurr.equals(currUnit)) {
                    if (paidAmount.compareTo(BigDecimal.ZERO) == 0) {
                        status = "A1";
                    } else if (paidAmount.compareTo(reqAmt) == 0) {
                        status = "FP";
                    } else {
                        status = "PP";
                    }
                } else {
                    if (paidFrgnAmount.compareTo(BigDecimal.ZERO) == 0) {
                        status = "A1";
                    } else if (paidFrgnAmount.compareTo(frgnCurrAmt) == 0) {
                        status = "FP";
                    } else {
                        status = "PP";
                    }
                }
            }

            Map<String, Object> prepayApply = apPaymentMapper.selectAcprepayApplySumsForInv(params);
            BigDecimal appliedAmount = getBigDecimal(prepayApply, "appliedAmount");
            BigDecimal appliedFrgnAmount = getBigDecimal(prepayApply, "appliedFrgnAmount");

            if (gCurr != null && gCurr.equals(currUnit)) {
                if (appliedAmount.compareTo(BigDecimal.ZERO) > 0) {
                    if (appliedAmount.compareTo(reqAmt) == 0) {
                        status = "FA";
                    } else {
                        status = "PA";
                    }
                }
            } else {
                if (appliedFrgnAmount.compareTo(BigDecimal.ZERO) > 0) {
                    if (appliedFrgnAmount.compareTo(frgnCurrAmt) == 0) {
                        status = "FA";
                    } else {
                        status = "PA";
                    }
                }
            }
        }

        if (!status.isEmpty()) {
            params.put("status", status);
            apPaymentMapper.updateAcpayctfhStatus(params);
        }
    }

    /**
     * <pre>
     * 1. MethodName : delApPay
     * 2. Description: 지급 자료를 삭제합니다. (P_DEL_AP_PAY)
     * </pre>
     * 
     * @param paymentId 지급 아이디
     */
    public void delApPay(String paymentId) {
        Map<String, Object> params = new HashMap<>();
        params.put("paymentId", paymentId);
        apPaymentMapper.deleteAcpayment(params);
    }

    /**
     * 지급 배치 임시 데이터 생성
     * (AS-IS P_CRT_BATCH_PAY_T 포팅)
     */
    public Map<String, Object> crtBatchPayT(Map<String, Object> params) {

        String pssnDept = getString(params, "asPssnDept");
        String userId = getString(params, "asUserTempId");
        String mkUser = getString(params, "asMkUser");
        String rbEach = getString(params, "asRbEach");

        apPaymentMapper.deleteAcinvpaymentTempPast(userId);
        apPaymentMapper.deleteAcpaymentTempPast(userId);
        apPaymentMapper.deleteAckc107TempPast(userId);

        apPaymentMapper.insertAckc107Temp(params);

        List<Map<String, Object>> groupedList = apPaymentMapper.selectAckc107TempGrouped(params);

        for (Map<String, Object> acpay : groupedList) {
            long payTempId = apPaymentMapper.selectAcpaymentTempSeq();

            Map<String, Object> custAcctInfo = apPaymentMapper.selectCustomerAcctInfo(
                    getString(acpay, "officeId"), getString(acpay, "custno"), getString(acpay, "curr"));

            Map<String, Object> insertAcpayParams = new HashMap<>(acpay);
            insertAcpayParams.put("payTempId", payTempId);
            insertAcpayParams.put("mkDept", pssnDept);
            insertAcpayParams.put("mkUser", mkUser);
            insertAcpayParams.put("userId", userId);
            insertAcpayParams.put("crAcct", getString(params, "asCrAcct"));

            if (custAcctInfo != null) {
                insertAcpayParams.put("custBnkCde", custAcctInfo.get("bankCode"));
                insertAcpayParams.put("custAcctNbr", custAcctInfo.get("acctNbr"));
                insertAcpayParams.put("custDepositor", custAcctInfo.get("depositor"));
                insertAcpayParams.put("custSwiftCode", custAcctInfo.get("swiftCode"));
            }

            apPaymentMapper.insertAcpaymentTemp(insertAcpayParams);

            Map<String, Object> insertInvParams = new HashMap<>();
            insertInvParams.put("payTempId", payTempId);
            insertInvParams.put("mkUser", mkUser);
            insertInvParams.put("userId", userId);
            insertInvParams.put("payDate", acpay.get("payDate"));
            insertInvParams.put("cstPayMthd", getString(acpay, "cstPayMthd"));
            insertInvParams.put("bnkCde", getString(acpay, "bnkCde"));
            insertInvParams.put("acctNbr", getString(acpay, "acctNbr"));
            insertInvParams.put("curr", getString(acpay, "curr"));
            insertInvParams.put("exType", getString(acpay, "exType"));
            insertInvParams.put("exRate", acpay.get("exRate"));
            insertInvParams.put("custno", getString(acpay, "custno"));
            insertInvParams.put("custBnkCde", insertAcpayParams.get("custBnkCde"));
            insertInvParams.put("custAcctNbr", insertAcpayParams.get("custAcctNbr"));
            insertInvParams.put("rbEach", rbEach);
            insertInvParams.put("invoiceId", acpay.get("invoiceId"));

            apPaymentMapper.insertAcinvpaymentTempSelect(insertInvParams);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("AS_RESULT", "OK");
        return result;
    }

    /**
     * 지급 배치 임시 데이터 삭제
     * (AS-IS P_DEL_BATCH_PAY_T 포팅)
     */
    public Map<String, Object> delBatchPayT(Map<String, Object> params) {
        String userId = getString(params, "asUserTempId");

        apPaymentMapper.deleteAcinvpaymentTempPast(userId);
        apPaymentMapper.deleteAcpaymentTempPast(userId);

        List<Map<String, Object>> acpayList = apPaymentMapper.selectAcpaymentForDelBatch(params);

        for (Map<String, Object> acpay : acpayList) {
            long payTempId = apPaymentMapper.selectAcpaymentTempSeq();

            Map<String, Object> insertAcpayParams = new HashMap<>(acpay);
            insertAcpayParams.put("payTempId", payTempId);
            insertAcpayParams.put("targetUserId", userId);

            apPaymentMapper.insertAcpaymentTempForDel(insertAcpayParams);

            Map<String, Object> insertInvParams = new HashMap<>();
            insertInvParams.put("payTempId", payTempId);
            insertInvParams.put("paymentId", acpay.get("paymentId"));

            apPaymentMapper.insertAcinvpaymentTempForDel(insertInvParams);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("AS_RESULT", "OK");
        return result;
    }

    /**
     * 지급 배치 확정 처리
     * (AS-IS P_CRT_BATCH_PAY 포팅)
     */
    public Map<String, Object> crtBatchPay(Map<String, Object> params) {
        String userId = getString(params, "asUserId");
        String pssnDept = getString(params, "asPssnDept");
        String payTempId = getString(params, "asPayTempId");
        String gCurr = getString(params, "asGCurr");

        Map<String, Object> payTemp = apPaymentMapper.selectAcpaymentTemp(payTempId);
        if (payTemp == null) {
            throw new RuntimeException("지급 임시 데이터가 존재하지 않습니다.");
        }

        String officeId = getString(payTemp, "officeId");
        String payDateStr = formatDate(payTemp.get("payDate"));

        String closingYn = apPaymentMapper.checkClosingModule(officeId, "AP", payDateStr);
        if ("Y".equals(closingYn)) {
            throw new RuntimeException("AP " + payDateStr.substring(0, 4) + "년 " + payDateStr.substring(4, 6)
                    + "월 Period Closing 되었습니다!!");
        }

        long paymentId = apPaymentMapper.selectAcpaymentSeq();

        Map<String, Object> insertAcpayParams = new HashMap<>(payTemp);
        insertAcpayParams.put("paymentId", paymentId);
        insertAcpayParams.put("targetUserId", userId);
        insertAcpayParams.put("pssnDept", pssnDept);

        apPaymentMapper.insertAcpaymentFromTemp(insertAcpayParams);

        // 지급어음(Note Payables) 생성은 별도의 p_crt_note_payable 로직 처리 필요 시 추가

        List<Map<String, Object>> invTempList = apPaymentMapper.selectAcinvpaymentTemp(payTempId);
        for (Map<String, Object> invTemp : invTempList) {
            Map<String, Object> insertInvParams = new HashMap<>(invTemp);
            insertInvParams.put("paymentId", paymentId);
            insertInvParams.put("targetUserId", userId);

            apPaymentMapper.insertAcinvpaymentFromTemp(insertInvParams);

            Map<String, Object> uptParams = new HashMap<>();
            uptParams.put("mkOfficeId", invTemp.get("mkOfficeId"));
            uptParams.put("mkDept", invTemp.get("mkDept"));
            uptParams.put("mkDate", invTemp.get("mkDate"));
            uptParams.put("mkSer", invTemp.get("mkSer"));
            uptParams.put("gCurr", gCurr);

            uptApInv(uptParams);
        }

        Map<String, Object> result = new HashMap<>();
        result.put("AS_RESULT", "OK");
        return result;
    }

    // Helper functions

    /**
     * Map에서 Integer 값을 추출합니다.
     * 키의 대소문자를 구분하지 않고 찾습니다.
     *
     * @param map 대상 Map
     * @param key 추출할 키
     * @return 추출된 Integer 값 (없을 경우 0)
     */
    private int getInt(Map<String, Object> map, String key) {
        if (map == null)
            return 0;
        Object val = map.get(key);
        if (val == null)
            val = map.get(key.toUpperCase());
        if (val == null)
            val = map.get(key.toLowerCase());
        return (val == null) ? 0 : ((Number) val).intValue();
    }

    /**
     * Map에서 String 값을 추출합니다.
     * 키의 대소문자를 구분하지 않고 찾습니다.
     *
     * @param map 대상 Map
     * @param key 추출할 키
     * @return 추출된 String 값 (없을 경우 null)
     */
    private String getString(Map<String, Object> map, String key) {
        if (map == null)
            return null;
        Object val = map.get(key);
        if (val == null)
            val = map.get(key.toUpperCase());
        if (val == null)
            val = map.get(key.toLowerCase());
        if (val == null) {
            String snake = key.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase();
            val = map.get(snake);
        }
        return val == null ? null : val.toString();
    }

    /**
     * Map에서 BigDecimal 값을 추출합니다.
     * 키의 대소문자를 구분하지 않고 찾습니다.
     *
     * @param map 대상 Map
     * @param key 추출할 키
     * @return 추출된 BigDecimal 값 (없을 경우 BigDecimal.ZERO)
     */
    private BigDecimal getBigDecimal(Map<String, Object> map, String key) {
        if (map == null)
            return BigDecimal.ZERO;
        Object val = map.get(key);
        if (val == null)
            val = map.get(key.toUpperCase());
        if (val == null)
            val = map.get(key.toLowerCase());
        if (val == null) {
            String snake = key.replaceAll("([a-z])([A-Z])", "$1_$2").toUpperCase();
            val = map.get(snake);
        }
        return (val == null) ? BigDecimal.ZERO : new BigDecimal(val.toString());
    }

    /**
     * 오브젝트 형식의 날짜를 YYYYMMDD 포맷의 문자열로 변환합니다.
     *
     * @param date 대상 날짜 객체 (String 또는 Date)
     * @return 변환된 숫자만 포함된 날짜 문자열
     */
    private String formatDate(Object date) {
        if (date == null)
            return null;
        if (date instanceof String) {
            return ((String) date).replaceAll("[^0-9]", "");
        }
        if (date instanceof java.util.Date) {
            return new java.text.SimpleDateFormat("yyyyMMdd").format((java.util.Date) date);
        }
        return date.toString();
    }
}
