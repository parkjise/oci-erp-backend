/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ArReceiptsService.java (fcm-service)
 * 설명        : AR 수금 전표 처리 서비스 (P_CRT_RECEIPTS_SLIP, P_DEL_RECEIPTS_SLIP, P_UNAPPLY_ADJ 대체)
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 * - 2026.01.16 : LeeSangChan (PL/SQL P_CRT_RECEIPTS_SLIP 로직 100% 동기화)
 */
package com.ocic.onerp.fcm.ar.receipt.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.com.closing.dto.ClosingCheckRequest;
import com.ocic.onerp.com.closing.service.ClosingCheckService;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.ar.receipt.mapper.ArReceiptsMapper;
import com.ocic.onerp.fcm.gl.intrfc.mapper.GlInterfaceMapper;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.ar.receipt.mapper.ReceiptRegistMapper;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistDetailRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ArReceiptsService {

    private final ArReceiptsMapper arReceiptsMapper;
    private final ReceiptRegistMapper receiptRegistMapper;
    private final GlInterfaceMapper glInterfaceMapper;
    private final GlInterfaceService glInterfaceService;
    private final ClosingCheckService closingCheckService;

    /**
     * 수금 전표 생성 (P_CRT_RECEIPTS_SLIP 대체)
     */
    @Transactional
    public Map<String, Object> createReceiptsSlip(Long receiptId) {
        Map<String, Object> result = new HashMap<>();

        try {
            // 1. 수금 헤더 조회 (SACOLMST)
            Map<String, Object> header = arReceiptsMapper.selectReceiptHeader(receiptId);
            if (header == null) {
                throw new OnerpBizException("Receipt Header not found: " + receiptId);
            }
            log.info("Loaded Receipt Header: {}", header);

            String officeId = (String) header.get("officeId");
            String glDate = formatDate(header.get("glDate"));
            String receiptDate = formatDate(header.get("receiptDate"));
            BigDecimal accSlpIdDecimal = (BigDecimal) header.get("accSlpId");

            // 3-1. 마감 여부 체크
            closingCheckService.checkClosingStatus(ClosingCheckRequest.builder()
                    .officeId(officeId)
                    .glDate(glDate)
                    .module("AR")
                    .build());

            // 3-2. 전표 상태 체크 (기존 전표가 있는 경우 삭제 시도)
            if (accSlpIdDecimal != null) {
                deleteReceiptsSlip(accSlpIdDecimal.longValue());
            }

            // [PL/SQL 89-98] 세팅 정보 조회
            String vAccCdeUnapply = arReceiptsMapper.selectAutoAccCde(officeId, "AR", "PAYMENT", "UNAPPLY", "*DEFAULT");
            if (vAccCdeUnapply == null || vAccCdeUnapply.isEmpty()) {
                throw new OnerpBizException("계정 코드 설정이 누락되었습니다: AR-PAYMENT-UNAPPLY (가수금 계정)");
            }

            String vExGainAccCde = arReceiptsMapper.selectAutoAccCde(officeId, "AR", "PAYMENT", "FXG", "*DEFAULT");
            if (vExGainAccCde == null || vExGainAccCde.isEmpty()) {
                throw new OnerpBizException("계정 코드 설정이 누락되었습니다: AR-PAYMENT-FXG (외환차익 계정)");
            }

            String vExLossAccCde = arReceiptsMapper.selectAutoAccCde(officeId, "AR", "PAYMENT", "FXL", "*DEFAULT");
            if (vExLossAccCde == null || vExLossAccCde.isEmpty()) {
                throw new OnerpBizException("계정 코드 설정이 누락되었습니다: AR-PAYMENT-FXL (외환차손 계정)");
            }

            String vOnacctAccCde = arReceiptsMapper.selectAutoAccCde(officeId, "AR", "PAYMENT", "ONACCT", "*DEFAULT");
            if (vOnacctAccCde == null || vOnacctAccCde.isEmpty()) {
                throw new OnerpBizException("계정 코드 설정이 누락되었습니다: AR-PAYMENT-ONACCT (선수금 계정)");
            }

            String vLOnacctAccCde = arReceiptsMapper.selectAutoAccCde(officeId, "AR", "PAYMENT", "L-ONACCT",
                    "*DEFAULT");
            if (vLOnacctAccCde == null || vLOnacctAccCde.isEmpty()) {
                throw new OnerpBizException("계정 코드 설정이 누락되었습니다: AR-PAYMENT-L-ONACCT (장기선수금 계정)");
            }

            String vMiscAccCde = arReceiptsMapper.selectAutoAccCde(officeId, "AR", "PAYMENT", "MISC", "*DEFAULT");
            if (vMiscAccCde == null || vMiscAccCde.isEmpty()) {
                throw new OnerpBizException("계정 코드 설정이 누락되었습니다: AR-PAYMENT-MISC (잡이익 계정)");
            }

            String vArApplyType = arReceiptsMapper.selectCmetcName(officeId, "BASICD", "AR_APPLY_TYPE");
            if (vArApplyType == null || vArApplyType.isEmpty())
                vArApplyType = "S";

            String arColNme = "("
                    + arReceiptsMapper.selectSaetcName(officeId, "COLTYP", (String) header.get("receiptType")) + ")";

            // [PL/SQL 104-107] JOB_ID 생성
            String jobId = "AR"
                    + String.format("%09d", Long.parseLong(glInterfaceMapper.getNextGlJobId().substring(2)));

            // 4. GL_INTERFACE 헤더 공통 맵 생성 (v_gl_if.h_...)
            Map<String, Object> baseGlIf = new HashMap<>();
            baseGlIf.put("jobId", jobId);
            baseGlIf.put("hBltOfficeId", officeId);
            baseGlIf.put("hBltDeptAckSlp", "MSD");
            baseGlIf.put("hBltDateAckSlp", glDate);
            baseGlIf.put("hMakeDept", header.get("receiptDept"));
            baseGlIf.put("hSlipType", "R");
            baseGlIf.put("hSlipSrc", "R02");
            baseGlIf.put("hOrgId", header.get("orgId"));
            baseGlIf.put("hSourceTable", "SALE.SACOLMST");
            baseGlIf.put("hKeyFieldNames", "RECEIPT_ID");
            baseGlIf.put("hKeyDataType", "NUMBER");
            baseGlIf.put("hKeyValue", String.valueOf(receiptId));
            baseGlIf.put("hReference1", String.valueOf(receiptId));
            baseGlIf.put("hCurrUnit", header.get("curr"));
            baseGlIf.put("hDescription", header.get("remark"));
            baseGlIf.put("status", "N");
            baseGlIf.put("userId", header.get("userId"));
            baseGlIf.put("programId", "AR_RECEIPT");
            baseGlIf.put("terminalId", "INTERNAL");

            int lineCnt = 0;
            BigDecimal drTotal = BigDecimal.ZERO;
            BigDecimal crTotal = BigDecimal.ZERO;

            // [PL/SQL 145-233] Setting GL Slip Dr (수금 차변)
            lineCnt++;
            Map<String, Object> drGlIf = new HashMap<>(baseGlIf);
            drGlIf.put("dGlDate", glDate);
            drGlIf.put("dDrCrType", "D");
            drGlIf.put("dAmount", header.get("receiptAmtKr"));
            drGlIf.put("dAmountFr", header.get("receiptAmt"));
            drGlIf.put("dCurr", header.get("curr"));
            if ("KRW".equals(header.get("curr"))) {
                drGlIf.put("dExchgRate", BigDecimal.ONE);
                drGlIf.put("dExRateType", "User");
            } else {
                drGlIf.put("dExchgRate", header.get("exRate"));
                drGlIf.put("dExRateType", header.get("exType") != null ? header.get("exType") : "User");
            }
            drGlIf.put("dLineNumber", lineCnt);
            drGlIf.put("dPssnDept", header.get("receiptDept"));
            drGlIf.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, (String) header.get("receiptDept")));
            drGlIf.put("dOrgId", header.get("orgId"));
            drGlIf.put("dAccMgmtNbr3", header.get("custno"));
            drGlIf.put("dDescription", arColNme + header.get("remark"));
            drGlIf.put("dFromSource", "SALE.SACOLMST");
            drGlIf.put("dSourceId", receiptId);

            String accCodeDr = (String) header.get("accCodeDr");
            if (accCodeDr == null || accCodeDr.isEmpty()) {
                throw new OnerpBizException("수금 차변 계정 코드가 설정되지 않았습니다. 수금 등록 화면에서 계정 코드를 확인해주세요.");
            }
            drGlIf.put("dAccountCode", accCodeDr);

            fillAccountMgmtInfo(officeId, accCodeDr, drGlIf, header);
            glInterfaceMapper.insertGlInterface(drGlIf);
            drTotal = drTotal.add((BigDecimal) drGlIf.get("dAmount"));

            // [PL/SQL 236-244] 정산 자료 건수 확인
            List<Map<String, Object>> details = arReceiptsMapper.selectReceiptDetails(receiptId);

            if (details.isEmpty()) {
                // [PL/SQL 246-311] Unapply (대변) 생성
                lineCnt++;
                Map<String, Object> crGlIf = new HashMap<>(baseGlIf);
                crGlIf.put("dGlDate", glDate);
                crGlIf.put("dDrCrType", "C");
                crGlIf.put("dAmount", header.get("receiptAmtKr"));
                crGlIf.put("dAmountFr", header.get("receiptAmt"));
                crGlIf.put("dCurr", header.get("curr"));
                if ("KRW".equals(header.get("curr"))) {
                    crGlIf.put("dExchgRate", BigDecimal.ONE);
                    crGlIf.put("dExRateType", "User");
                } else {
                    crGlIf.put("dExchgRate", header.get("exRate"));
                    crGlIf.put("dExRateType", header.get("exType") != null ? header.get("exType") : "User");
                }
                crGlIf.put("dLineNumber", lineCnt);
                crGlIf.put("dPssnDept", header.get("receiptDept"));
                crGlIf.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, (String) header.get("receiptDept")));
                crGlIf.put("dOrgId", header.get("orgId"));
                crGlIf.put("dAccMgmtNbr3", header.get("custno"));
                crGlIf.put("dDescription", arColNme + header.get("remark"));
                crGlIf.put("dFromSource", "SALE.SACOLMST");
                crGlIf.put("dSourceId", receiptId);
                crGlIf.put("dFinGdsGrpCde", header.get("attribute4"));
                crGlIf.put("dAccountCode", vAccCdeUnapply);

                fillAccountMgmtInfo(officeId, vAccCdeUnapply, crGlIf, header);
                // Unapply line specifc: NBR1/2 forced null in PL/SQL
                crGlIf.put("dAccMgmtNbr1", "");
                crGlIf.put("dAccMgmtNbr2", "");

                glInterfaceMapper.insertGlInterface(crGlIf);
                crTotal = crTotal.add((BigDecimal) crGlIf.get("dAmount"));
            } else {
                // [PL/SQL 317-773] 대변 정산 루프
                for (Map<String, Object> detail : details) {
                    String applyType = (String) detail.get("applyType");
                    String salesNo = (String) detail.get("salesNo");
                    if (salesNo == null) {
                        salesNo = (String) detail.get("mSalesNo");
                    }

                    // Sales Dept logic [PL/SQL 24]
                    String salesDept = (String) detail.get("mSalesDept");
                    if ("선수금".equals(salesNo) || "장기선수금".equals(salesNo) || "잡이익".equals(salesNo)) {
                        salesDept = (String) header.get("receiptDept");
                    } else if (salesDept != null && "901923".equals(salesDept)) {
                        salesDept = "003821";
                    }

                    // Account Code logic [PL/SQL 27]
                    String recAccCde = (String) detail.get("mRecAccCode");
                    if ("선수금".equals(salesNo))
                        recAccCde = vOnacctAccCde;
                    else if ("장기선수금".equals(salesNo))
                        recAccCde = vLOnacctAccCde;
                    else if ("잡이익".equals(salesNo))
                        recAccCde = vMiscAccCde;

                    // 계정 코드 NULL 체크
                    if (recAccCde == null || recAccCde.isEmpty()) {
                        String idInfo = salesNo != null ? "매출번호: " + salesNo : "정산ID: " + detail.get("applyId");
                        throw new OnerpBizException(
                                "매출 계정 코드가 설정되지 않았습니다. (" + idInfo + ") 해당 매출 전표의 계정 설정을 확인하거나, 관리자에게 문의하세요.");
                    }

                    BigDecimal applyAmt = (BigDecimal) detail.get("applyAmt");
                    BigDecimal applyAmtKr = (BigDecimal) detail.get("applyAmtKr");
                    if (applyAmt == null)
                        applyAmt = BigDecimal.ZERO;
                    if (applyAmtKr == null)
                        applyAmtKr = BigDecimal.ZERO;

                    // 1) Adjustment (Type = Adjust)
                    if ("Adjust".equals(applyType)) {
                        // Adjustment Dr Part
                        lineCnt++;
                        Map<String, Object> adjDrPart = new HashMap<>(baseGlIf);
                        adjDrPart.put("dGlDate", receiptDate);
                        adjDrPart.put("dDrCrType", applyAmt.compareTo(BigDecimal.ZERO) < 0 ? "C" : "D");
                        adjDrPart.put("dAmount", applyAmtKr.abs());
                        adjDrPart.put("dAmountFr", applyAmt.abs());
                        adjDrPart.put("dCurr", header.get("curr"));
                        adjDrPart.put("dExchgRate",
                                "KRW".equals(header.get("curr")) ? BigDecimal.ONE : header.get("exRate"));
                        adjDrPart.put("dExRateType", header.get("exType") != null ? header.get("exType") : "User");
                        adjDrPart.put("dLineNumber", lineCnt);
                        adjDrPart.put("dPssnDept", salesDept);
                        adjDrPart.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, salesDept));
                        adjDrPart.put("dOrgId", header.get("orgId"));
                        adjDrPart.put("dAccMgmtNbr3", detail.get("billCustno"));
                        adjDrPart.put("dDescription", arColNme + detail.get("attribute1"));
                        adjDrPart.put("dFromSource", "SALE.SACOLMST");
                        adjDrPart.put("dSourceId", receiptId);

                        String adjAccCde = arReceiptsMapper.selectSaetcAbbrv(officeId, "ADJTYP",
                                (String) detail.get("attribute1"));
                        if (adjAccCde == null || adjAccCde.isEmpty()) {
                            throw new OnerpBizException("조정 항목 계정 코드가 설정되지 않았습니다. 조정항목: " + detail.get("attribute1"));
                        }
                        adjDrPart.put("dAccountCode", adjAccCde);
                        fillAccountMgmtInfo(officeId, adjAccCde, adjDrPart, detail);
                        // Adjustment Dr specific: NBR2 = attribute6
                        adjDrPart.put("dAccMgmtNbr2", detail.get("attribute6"));
                        glInterfaceMapper.insertGlInterface(adjDrPart);
                        if ("D".equals(adjDrPart.get("dDrCrType")))
                            drTotal = drTotal.add((BigDecimal) adjDrPart.get("dAmount"));
                        else
                            crTotal = crTotal.add((BigDecimal) adjDrPart.get("dAmount"));

                        // Adjustment Cr Part
                        lineCnt++;
                        Map<String, Object> adjCrPart = new HashMap<>(baseGlIf);
                        adjCrPart.put("dGlDate", receiptDate);
                        adjCrPart.put("dDrCrType", applyAmt.compareTo(BigDecimal.ZERO) < 0 ? "D" : "C");

                        // Amount calculation with evaluation logic [PL/SQL 417-422]
                        BigDecimal salesApplyAmtKr = (BigDecimal) detail.get("salesApplyAmtKr");
                        if (salesApplyAmtKr == null)
                            salesApplyAmtKr = BigDecimal.ZERO;
                        adjCrPart.put("dAmount", salesApplyAmtKr.abs());
                        adjCrPart.put("dAmountFr", applyAmt.abs());
                        adjCrPart.put("dCurr", detail.get("saleCurr"));

                        // Exrate logic [PL/SQL 428-439]
                        if ("KRW".equals(detail.get("saleCurr"))) {
                            adjCrPart.put("dExchgRate", BigDecimal.ONE);
                            adjCrPart.put("dExRateType", "User");
                        } else {
                            adjCrPart.put("dExchgRate", detail.get("saleExRate"));
                            adjCrPart.put("dExRateType",
                                    detail.get("saleExType") != null ? detail.get("saleExType") : "User");
                        }

                        adjCrPart.put("dLineNumber", lineCnt);
                        adjCrPart.put("dPssnDept", salesDept);
                        adjCrPart.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, salesDept));
                        adjCrPart.put("dOrgId", header.get("orgId"));
                        adjCrPart.put("dDescription", arColNme + (String) detail.get("mDescription"));
                        adjCrPart.put("dFromSource", "SALE.SACOLMST");
                        adjCrPart.put("dSourceId", receiptId);
                        adjCrPart.put("dAccountCode", recAccCde);
                        fillAccountMgmtInfo(officeId, recAccCde, adjCrPart, detail);
                        glInterfaceMapper.insertGlInterface(adjCrPart);
                        if ("D".equals(adjCrPart.get("dDrCrType")))
                            drTotal = drTotal.add((BigDecimal) adjCrPart.get("dAmount"));
                        else
                            crTotal = crTotal.add((BigDecimal) adjCrPart.get("dAmount"));

                        // Line Internal Gain/Loss [PL/SQL 495-563]
                        BigDecimal gainLossAmt = (BigDecimal) detail.get("gainLossAmt");
                        if (gainLossAmt == null)
                            gainLossAmt = BigDecimal.ZERO;
                        if (gainLossAmt.compareTo(BigDecimal.ZERO) != 0) {
                            lineCnt++;
                            Map<String, Object> fxPart = new HashMap<>(baseGlIf);
                            fxPart.put("dGlDate", receiptDate);
                            fxPart.put("dDrCrType", gainLossAmt.compareTo(BigDecimal.ZERO) < 0 ? "D" : "C");
                            fxPart.put("dAmount", gainLossAmt.abs());
                            fxPart.put("dAmountFr", gainLossAmt.abs());
                            fxPart.put("dCurr", "KRW");
                            fxPart.put("dExchgRate", BigDecimal.ONE);
                            fxPart.put("dExRateType", "User");
                            fxPart.put("dLineNumber", lineCnt);
                            fxPart.put("dPssnDept", salesDept);
                            fxPart.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, salesDept));
                            fxPart.put("dOrgId", header.get("orgId"));
                            fxPart.put("dAccMgmtNbr3", detail.get("billCustno"));
                            fxPart.put("dDescription", arColNme + "Gain/Loss");
                            fxPart.put("dFromSource", "SALE.SACOLMST");
                            fxPart.put("dSourceId", receiptId);

                            String fxAccCde = (gainLossAmt.compareTo(BigDecimal.ZERO) > 0) ? vExGainAccCde
                                    : vExLossAccCde;
                            fxPart.put("dAccountCode", fxAccCde);
                            fillAccountMgmtInfo(officeId, fxAccCde, fxPart, detail);
                            glInterfaceMapper.insertGlInterface(fxPart);
                            if ("D".equals(fxPart.get("dDrCrType")))
                                drTotal = drTotal.add((BigDecimal) fxPart.get("dAmount"));
                            else
                                crTotal = crTotal.add((BigDecimal) fxPart.get("dAmount"));
                        }
                    }
                    // 2) Regular Receipt (Type = Receipt)
                    else if ("Receipt".equals(applyType)) {
                        lineCnt++;
                        Map<String, Object> recPart = new HashMap<>(baseGlIf);
                        recPart.put("dGlDate", receiptDate);

                        // Dr/Cr flip for negative amount [PL/SQL 582-586]
                        recPart.put("dDrCrType", applyAmt.compareTo(BigDecimal.ZERO) < 0 ? "D" : "C");

                        BigDecimal salesApplyAmtKr = (BigDecimal) detail.get("salesApplyAmtKr");
                        if (salesApplyAmtKr == null)
                            salesApplyAmtKr = BigDecimal.ZERO;
                        recPart.put("dAmount", salesApplyAmtKr.abs());
                        recPart.put("dAmountFr", applyAmt.abs());
                        recPart.put("dCurr", detail.get("saleCurr"));

                        // Exrate logic [PL/SQL 610-636]
                        if ("KRW".equals(detail.get("saleCurr"))) {
                            recPart.put("dExchgRate", BigDecimal.ONE);
                            recPart.put("dExRateType", "User");
                        } else {
                            recPart.put("dExchgRate", detail.get("saleExRate"));
                            recPart.put("dExRateType",
                                    detail.get("saleExType") != null ? detail.get("saleExType") : "User");
                        }

                        recPart.put("dLineNumber", lineCnt);
                        recPart.put("dPssnDept", salesDept);
                        recPart.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, salesDept));
                        recPart.put("dOrgId", header.get("orgId"));
                        recPart.put("dAccMgmtNbr3", detail.get("billCustno"));
                        recPart.put("dDescription", arColNme + (String) detail.get("mDescription"));
                        recPart.put("dFromSource", "SALE.SACOLMST");
                        recPart.put("dSourceId", receiptId);
                        recPart.put("dFinGdsGrpCde", header.get("attribute4"));
                        recPart.put("dAccountCode", recAccCde);
                        fillAccountMgmtInfo(officeId, recAccCde, recPart, detail);
                        glInterfaceMapper.insertGlInterface(recPart);
                        if ("D".equals(recPart.get("dDrCrType")))
                            drTotal = drTotal.add((BigDecimal) recPart.get("dAmount"));
                        else
                            crTotal = crTotal.add((BigDecimal) recPart.get("dAmount"));

                        // Line Internal Gain/Loss [PL/SQL 700-769]
                        BigDecimal gainLossAmt = (BigDecimal) detail.get("gainLossAmt");
                        if (gainLossAmt == null)
                            gainLossAmt = BigDecimal.ZERO;
                        if (gainLossAmt.compareTo(BigDecimal.ZERO) != 0) {
                            lineCnt++;
                            Map<String, Object> fxPart = new HashMap<>(baseGlIf);
                            fxPart.put("dGlDate", receiptDate);
                            fxPart.put("dDrCrType", gainLossAmt.compareTo(BigDecimal.ZERO) < 0 ? "D" : "C");
                            fxPart.put("dAmount", gainLossAmt.abs());
                            fxPart.put("dAmountFr", gainLossAmt.abs());
                            fxPart.put("dCurr", "KRW");
                            fxPart.put("dExchgRate", BigDecimal.ONE);
                            fxPart.put("dExRateType", "User");
                            fxPart.put("dLineNumber", lineCnt);
                            fxPart.put("dPssnDept", salesDept);
                            fxPart.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, salesDept));
                            fxPart.put("dOrgId", header.get("orgId"));
                            fxPart.put("dAccMgmtNbr3", detail.get("billCustno"));
                            fxPart.put("dDescription", arColNme + "Gain/Loss");
                            fxPart.put("dFromSource", "SALE.SACOLMST");
                            fxPart.put("dSourceId", receiptId);

                            String fxAccCde = (gainLossAmt.compareTo(BigDecimal.ZERO) > 0) ? vExGainAccCde
                                    : vExLossAccCde;
                            fxPart.put("dAccountCode", fxAccCde);
                            fillAccountMgmtInfo(officeId, fxAccCde, fxPart, detail);
                            glInterfaceMapper.insertGlInterface(fxPart);
                            if ("D".equals(fxPart.get("dDrCrType")))
                                drTotal = drTotal.add((BigDecimal) fxPart.get("dAmount"));
                            else
                                crTotal = crTotal.add((BigDecimal) fxPart.get("dAmount"));
                        }
                    }
                }
            }

            // [PL/SQL 778-800+] Rounding Difference handling
            BigDecimal diff = drTotal.subtract(crTotal);

            if (diff.compareTo(BigDecimal.ZERO) != 0) {
                lineCnt++;
                Map<String, Object> roundingPart = new HashMap<>(baseGlIf);
                roundingPart.put("dGlDate", glDate);
                roundingPart.put("dCurr", "KRW");
                roundingPart.put("dExchgRate", BigDecimal.ONE);
                roundingPart.put("dExRateType", "User");
                roundingPart.put("dAmount", diff.abs());
                roundingPart.put("dAmountFr", diff.abs());
                roundingPart.put("dDrCrType", diff.compareTo(BigDecimal.ZERO) > 0 ? "C" : "D");
                roundingPart.put("dLineNumber", lineCnt);
                roundingPart.put("dPssnDept", header.get("receiptDept"));
                roundingPart.put("dDvs", arReceiptsMapper.selectDvsCde(officeId, (String) header.get("receiptDept")));
                roundingPart.put("dOrgId", header.get("orgId"));
                roundingPart.put("dDescription", arColNme + header.get("receiptNo") + " Rounding Diff");
                roundingPart.put("dFromSource", "SALE.SACOLMST");
                roundingPart.put("dSourceId", receiptId);

                String fxAccCde = (diff.compareTo(BigDecimal.ZERO) < 0) ? vExLossAccCde : vExGainAccCde;
                roundingPart.put("dAccountCode", fxAccCde);
                fillAccountMgmtInfo(officeId, fxAccCde, roundingPart, header);
                glInterfaceMapper.insertGlInterface(roundingPart);
            }

            // 5. GL Import 호출
            GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
                    GlInterfaceImportRequest.builder()
                            .jobId(jobId)
                            .delIfTable("Y")
                            .commit("N")
                            .build());
            if ("E".equals(importResult.getPResult())) {
                throw new OnerpBizException(importResult.getPErrbuff());
            }

            Long slpHeaderId = importResult.getSlpHeaderId();

            // 6. 수금 헤더/상세에 전표ID 업데이트
            arReceiptsMapper.updateReceiptSlipId(receiptId, slpHeaderId);
            arReceiptsMapper.updateReceiptDetailSlipId(receiptId, slpHeaderId, glDate);

            result.put("result", "S");
            result.put("accSlpId", slpHeaderId);

        } catch (OnerpBizException e) {
            log.error("Business Exception: {}", e.getMessage());
            throw e;
        } catch (Exception e) {
            log.error("Unexpected Error during slip creation for receiptId: {}", receiptId, e);

            // SQL 제약 조건 위반 에러를 사용자 친화적 메시지로 변환
            String errorMsg = e.getMessage();
            if (errorMsg != null && errorMsg.contains("D_ACCOUNT_CODE")) {
                throw new OnerpBizException("전표 생성 실패: 계정 코드가 올바르게 설정되지 않았습니다. 수금 등록 정보를 확인해주세요.");
            } else if (errorMsg != null && errorMsg.contains("ORA-01400")) {
                throw new OnerpBizException("전표 생성 실패: 필수 입력 항목이 누락되었습니다. 수금 정보를 확인해주세요.");
            } else {
                throw new OnerpBizException("전표 생성 중 오류가 발생했습니다. 관리자에게 문의하세요.");
            }
        }

        return result;
    }

    /**
     * 수금 전표 삭제 (P_DEL_RECEIPTS_SLIP 대체)
     */
    @Transactional
    public void deleteReceiptsSlip(Long accSlpId) {
        if (accSlpId == null)
            return;

        Map<String, Object> header = arReceiptsMapper.selectReceiptHeaderBySlipId(accSlpId);
        if (header != null) {
            closingCheckService.checkClosingStatus(ClosingCheckRequest.builder()
                    .officeId((String) header.get("officeId"))
                    .glDate(formatDate(header.get("glDate")))
                    .module("AR")
                    .build());
        }

        GlInterfaceResultResponse result = glInterfaceService.deleteGlJournal(
                GlInterfaceDeleteRequest.builder()
                        .slpHeaderId(accSlpId)
                        .commit("N")
                        .build());
        if ("E".equals(result.getPResult())) {
            throw new OnerpBizException(result.getPErrbuff());
        }

        arReceiptsMapper.clearReceiptSlipId(accSlpId);
        arReceiptsMapper.clearReceiptDetailSlipId(accSlpId);
    }

    private void fillAccountMgmtInfo(String officeId, String accCode, Map<String, Object> glIf,
            Map<String, Object> sourceData) {
        if (accCode == null)
            return;

        Map<String, Object> accInfo = glInterfaceMapper.selectAccountCode(officeId, accCode);
        if (accInfo != null) {
            String nbr1Type = (String) accInfo.get("accMgmtNbr1Type");
            String nbr2Type = (String) accInfo.get("accMgmtNbr2Type");
            String occurDateOpt = (String) accInfo.get("occurDateOpt");
            String maturDateOpt = (String) accInfo.get("maturDateOpt");

            glIf.put("dAccMgmtNbr1Type", nbr1Type);
            glIf.put("dAccMgmtNbr2Type", nbr2Type);

            if (sourceData != null) {
                // NBR1
                if ("01".equals(nbr1Type))
                    glIf.put("dAccMgmtNbr1", sourceData.get("bankCode"));
                else if ("03".equals(nbr1Type))
                    glIf.put("dAccMgmtNbr1",
                            sourceData.get("custno") != null ? sourceData.get("custno") : sourceData.get("billCustno"));

                // NBR2
                if ("06".equals(nbr2Type))
                    glIf.put("dAccMgmtNbr2", sourceData.get("acctNbr"));
                else if ("16".equals(nbr2Type))
                    glIf.put("dAccMgmtNbr2", sourceData.get("noteNbr"));
                // NBR2 for Adjustment is typically handled in the main loop (attribute6), but
                // here for completeness:
                else if ("10".equals(nbr2Type) || "46".equals(nbr2Type))
                    glIf.put("dAccMgmtNbr2", sourceData.get("attribute6"));

                // NBR3 - Always Custno as per normal data 355689
                glIf.put("dAccMgmtNbr3",
                        sourceData.get("custno") != null ? sourceData.get("custno") : sourceData.get("billCustno"));

                // Date options
                if ("1".equals(occurDateOpt))
                    glIf.put("dOccurDate", glIf.get("dGlDate"));
                // Matur date usually comes from CTR_NOTE_RECEIVABLE but for generic logic:
                if ("1".equals(maturDateOpt))
                    glIf.put("dMaturDate", sourceData.get("matureDate"));
            }
        }
    }

    private String formatDate(Object dateObj) {
        if (dateObj == null)
            return null;
        if (dateObj instanceof java.util.Date)
            return new java.text.SimpleDateFormat("yyyyMMdd").format((java.util.Date) dateObj);
        return String.valueOf(dateObj).replace("-", "").substring(0, 8);
    }

    /**
     * 수금 복사 (P_CPY_RECEIPT 대체)
     */
    @Transactional
    public Long copyReceiptsInv(Long receiptId, String glDate, String userId, String pgmId, String terminalId) {
        // 1. 원본 헤더 조회
        Map<String, Object> header = arReceiptsMapper.selectReceiptHeader(receiptId);
        if (header == null) {
            throw new OnerpBizException("Original Receipt not found: " + receiptId);
        }

        // 2. 신규 ID 생성
        Long newReceiptId = arReceiptsMapper.selectReceiptID();

        // 3. 환율 재조회 및 원화금액 계산
        String curr = (String) header.get("curr");
        BigDecimal exRate;
        BigDecimal receiptAmt = (BigDecimal) header.get("receiptAmt");
        BigDecimal receiptAmtKr;

        // 구시스템 로직: decode(m.curr, 'KRW', ex_rate, decode(ex_type, 'User', ex_rate,
        // f_get_exchange_rate(...)))
        if ("KRW".equals(curr)) {
            exRate = (BigDecimal) header.get("exRate");
            if (exRate == null)
                exRate = BigDecimal.ONE;
            receiptAmtKr = (BigDecimal) header.get("receiptAmtKr"); // KRW는 원본 금액 사용
        } else {
            String exType = (String) header.get("exType");
            if ("User".equals(exType)) {
                exRate = (BigDecimal) header.get("exRate");
            } else {
                exRate = arReceiptsMapper.selectExchangeRate(glDate, curr);
            }

            if (exRate == null) {
                exRate = BigDecimal.ONE;
            }

            // 구시스템 로직: if v_ex_rate <> 1 then v_receipt_amt_kr := round(v_receipt_amt *
            // v_ex_rate, 0)
            if (exRate.compareTo(BigDecimal.ONE) != 0) {
                receiptAmtKr = receiptAmt.multiply(exRate).setScale(0, java.math.RoundingMode.HALF_UP);
            } else {
                receiptAmtKr = receiptAmt;
            }
        }

        // 4. 복사된 상세 내역은 없음 (원문 procedure P_COPY_RECEIPTS_INV 기준)

        // 5. 신규 헤더 맵 생성 및 저장 (SQL 파라미터는 대문자 사용)
        Map<String, Object> newHeader = new HashMap<>();
        newHeader.put("RECEIPT_ID", newReceiptId);
        newHeader.put("OFFICE_ID", header.get("officeId"));
        newHeader.put("SALES_MAN", header.get("salesMan"));
        newHeader.put("RECEIPT_DEPT", header.get("receiptDept"));
        newHeader.put("GL_DATE", glDate);
        newHeader.put("RECEIPT_DATE", glDate);
        newHeader.put("CUSTNO", header.get("custno"));
        newHeader.put("RECEIPT_TYPE", header.get("receiptType"));
        newHeader.put("MISC_TYPE", header.get("miscType"));
        newHeader.put("BANK_CODE", header.get("bankCode"));
        newHeader.put("ACCT_NBR", header.get("acctNbr"));
        newHeader.put("NOTE_NBR", header.get("noteNbr"));
        newHeader.put("CURR", curr);
        newHeader.put("EX_TYPE", header.get("exType"));
        newHeader.put("EX_RATE", exRate);
        newHeader.put("RECEIPT_AMT", receiptAmt);
        newHeader.put("RECEIPT_AMT_KR", receiptAmtKr);
        newHeader.put("REMARK", header.get("remark"));
        newHeader.put("ACC_CODE_DR", header.get("accCodeDr"));
        newHeader.put("ACC_CODE_CR", header.get("accCodeCr"));
        newHeader.put("ORG_ID", header.get("orgId"));
        newHeader.put("DVS", header.get("dvs"));
        newHeader.put("USER_ID", userId);
        newHeader.put("ATTRIBUTE1", header.get("attribute1"));
        newHeader.put("ATTRIBUTE2", header.get("attribute2"));
        newHeader.put("ATTRIBUTE3", header.get("attribute3"));
        newHeader.put("ATTRIBUTE4", header.get("attribute4"));
        newHeader.put("ATTRIBUTE5", header.get("attribute5"));
        newHeader.put("ATTRIBUTE6", header.get("attribute6"));
        newHeader.put("ATTRIBUTE7", header.get("attribute7"));
        newHeader.put("ATTRIBUTE8", header.get("attribute8"));
        newHeader.put("ATTRIBUTE9", header.get("attribute9"));
        newHeader.put("ATTRIBUTE10", header.get("attribute10"));
        newHeader.put("PROGRAM_ID", pgmId);
        newHeader.put("TERMINAL_ID", terminalId);
        newHeader.put("AUTO_YN", header.get("autoYn"));

        arReceiptsMapper.insertReceiptHeaderCopy(newHeader);

        return newReceiptId;
    }

    /**
     * 수수료 Unapply (P_UNAPPLY_ADJ 대체)
     */
    @Transactional
    public void unapplyAdj(Long receiptId, Long slsMstId, Long applyIdP, Long relApplyId,
            String glDate, String userId, String pgmId, String terminalId) {

        if (applyIdP == null)
            return;

        // 1. Copy Original (Select)
        ReceiptRegistDetailResponse original = receiptRegistMapper.selectReceiptDetail(applyIdP);
        if (original == null)
            throw new OnerpBizException("Original Apply Row not found: " + applyIdP);

        // 2. Setting Values
        // New Apply ID
        Long newApplyId = receiptRegistMapper.selectApplyID();

        // Map to Request DTO for Insert
        ReceiptRegistDetailRequest newRow = new ReceiptRegistDetailRequest();

        // Copy fields
        newRow.setApplyId(newApplyId);
        newRow.setSlsMstId(original.getSlsMstId());
        newRow.setSalesNo(original.getSalesNo());
        newRow.setReceiptId(receiptId);
        newRow.setApplyType(original.getApplyType());
        newRow.setSaleDate(original.getSaleDate());
        newRow.setSaleCurr(original.getSaleCurr());
        newRow.setSaleExType(original.getSaleExType());
        newRow.setSaleExRate(original.getSaleExRate());

        newRow.setReceiptDate(original.getReceiptDate());
        newRow.setReceiptCurr(original.getReceiptCurr());
        newRow.setReceiptExType(original.getReceiptExType());
        newRow.setReceiptExRate(original.getReceiptExRate());

        // Invert Amounts
        newRow.setApplyAmt(safeNegate(original.getApplyAmt()));
        newRow.setApplyAmtKr(safeNegate(original.getApplyAmtKr()));
        newRow.setGainLossAmt(safeNegate(original.getGainLossAmt()));

        newRow.setBillCustno(original.getBillCustno());
        newRow.setPayCustno(original.getPayCustno());
        newRow.setUserId(userId);

        newRow.setSlpHeaderId(null);
        newRow.setSlpLineId(null);

        // Attributes
        newRow.setAttribute1(original.getAttribute1());
        newRow.setAttribute2(original.getAttribute2());
        newRow.setAttribute3("N");
        newRow.setAttribute4(String.valueOf(applyIdP));
        newRow.setAttribute5(relApplyId != null ? String.valueOf(relApplyId) : null);
        newRow.setAttribute6(original.getAttribute6());
        newRow.setAttribute7(original.getAttribute7());
        newRow.setAttribute8(original.getAttribute8());
        newRow.setAttribute9(original.getAttribute9());
        newRow.setAttribute10(original.getAttribute10());

        newRow.setReverseFlag(original.getReverseFlag());
        newRow.setOnacctApplyAmt(original.getOnacctApplyAmt());
        newRow.setOnacctApplyId(original.getOnacctApplyId());
        newRow.setOnacctUnapplyAmt(original.getOnacctUnapplyAmt());

        newRow.setGlDate(glDate);

        newRow.setSalesApplyAmtKr(safeNegate(original.getSalesApplyAmtKr()));
        newRow.setCrossCurrRate(original.getCrossCurrRate());
        newRow.setAllocatedReceiptAmt(safeNegate(original.getAllocatedReceiptAmt()));
        newRow.setAllocatedReceiptAmtKr(safeNegate(original.getAllocatedReceiptAmtKr()));
        newRow.setApplyEvaluAmtKr(safeNegate(original.getApplyEvaluAmtKr()));
        newRow.setEvaluGainLossAmt(safeNegate(original.getEvaluGainLossAmt()));
        newRow.setEvaluExRate(original.getEvaluExRate());
        newRow.setRowStatus("C");

        newRow.setCreatedBy(userId);
        newRow.setLastUpdatedBy(userId);
        newRow.setProgramId(pgmId);
        newRow.setTerminalId(terminalId);

        receiptRegistMapper.insertReceiptDetail(newRow);
    }

    private BigDecimal safeNegate(BigDecimal b) {
        return b != null ? b.negate() : BigDecimal.ZERO;
    }

    /**
     * 수금 자동 Apply (P_CRT_AUTO_APPLY 대체)
     */
    @Transactional
    public void createAutoApply(Long receiptId, String userId) {
        // 1. 수금 헤더 조회
        Map<String, Object> header = arReceiptsMapper.selectReceiptHeader(receiptId);
        if (header == null) {
            throw new OnerpBizException("Receipt Header not found: " + receiptId);
        }

        String officeId = (String) header.get("officeId");
        String glDate = formatDate(header.get("glDate"));
        String curr = (String) header.get("curr");
        String custno = (String) header.get("custno");
        BigDecimal receiptAmt = (BigDecimal) header.get("receiptAmt");
        BigDecimal receiptAmtKr = (BigDecimal) header.get("receiptAmtKr");
        // header.get("exRate") might be null if KRW in some cases, handle safely
        BigDecimal headerExRate = (BigDecimal) header.get("exRate");
        if (headerExRate == null)
            headerExRate = BigDecimal.ONE;

        // Remaining amounts to be applied
        BigDecimal remainAmt = receiptAmt;
        BigDecimal remainAmtKr = receiptAmtKr;
        BigDecimal applyAmtKrTot = BigDecimal.ZERO;

        // 2. 대상 내역 조회 (Cursor cur1)
        Map<String, Object> params = new HashMap<>();
        params.put("officeId", officeId);
        params.put("curr", curr);
        params.put("custno", custno);
        params.put("glDate", glDate);

        List<Map<String, Object>> candidates = arReceiptsMapper.selectAutoApplyCandidates(params);

        Long lastApplyId = null;

        // 3. FIFO 배분 Loop
        for (Map<String, Object> candidate : candidates) {
            if (remainAmt.compareTo(BigDecimal.ZERO) <= 0) {
                break;
            }

            Long slsMstId = ((BigDecimal) candidate.get("SLS_MST_ID")).longValue();
            BigDecimal candRemainAmt = (BigDecimal) candidate.get("REMAIN_AMT");
            BigDecimal candRemainAmtKr = (BigDecimal) candidate.get("REMAIN_AMT_KR");
            BigDecimal candExRate = (BigDecimal) candidate.get("EX_RATE");
            if (candExRate == null)
                candExRate = BigDecimal.ONE;

            BigDecimal applyAmt;
            BigDecimal applyAmtKr;
            BigDecimal gainLossAmt;

            // Update Map for SASLSMST update
            Map<String, Object> updateParams = new HashMap<>();
            updateParams.put("slsMstId", slsMstId);

            if (remainAmt.compareTo(candRemainAmt) > 0) {
                // 수금잔액 > 매출잔액 (매출잔액 전액 상환)
                applyAmt = candRemainAmt;
                applyAmtKr = candRemainAmtKr;
                // v_gain_loss_amt := round((cc1.remain_amt * r_main.ex_rate) - (cc1.remain_amt
                // * cc1.ex_rate), 0)
                BigDecimal val1 = candRemainAmt.multiply(headerExRate);
                BigDecimal val2 = candRemainAmt.multiply(candExRate);
                gainLossAmt = val1.subtract(val2).setScale(0, java.math.RoundingMode.HALF_UP);

                updateParams.put("receiptAmt", candRemainAmt);
                updateParams.put("receiptAmtKr", candRemainAmtKr);

                remainAmt = remainAmt.subtract(candRemainAmt);
                remainAmtKr = remainAmtKr.subtract(candRemainAmtKr);

            } else {
                // 수금잔액 <= 매출잔액 (수금잔액 전액 소진)
                applyAmt = remainAmt;
                // v_apply_amt_kr := round(v_remain_amt * cc1.ex_rate, 0)
                applyAmtKr = remainAmt.multiply(candExRate).setScale(0, java.math.RoundingMode.HALF_UP);
                // v_gain_loss_amt := round((v_remain_amt * r_main.ex_rate) - (v_remain_amt *
                // cc1.ex_rate), 0)
                BigDecimal val1 = remainAmt.multiply(headerExRate);
                BigDecimal val2 = remainAmt.multiply(candExRate);
                gainLossAmt = val1.subtract(val2).setScale(0, java.math.RoundingMode.HALF_UP);

                updateParams.put("receiptAmt", remainAmt);
                updateParams.put("receiptAmtKr", applyAmtKr);

                remainAmt = BigDecimal.ZERO;
                // remainAmtKr logic in PL/SQL sets remain_amt to 0, but technically tracking Kr
                // remainder isn't used for loop exit
            }

            // Update Sales Master
            arReceiptsMapper.updateSalesMasterAmt(updateParams);

            // Insert Apply Data
            Long applyId = arReceiptsMapper.selectReceiptApplyIdSequence();
            lastApplyId = applyId;

            ReceiptRegistDetailRequest applyReq = new ReceiptRegistDetailRequest();
            applyReq.setApplyId(applyId);
            applyReq.setSlsMstId(slsMstId);
            applyReq.setSalesNo((String) candidate.get("SALES_NO"));
            applyReq.setReceiptId(receiptId);
            applyReq.setApplyType("Receipt");

            applyReq.setSaleDate(formatDate(candidate.get("SALES_DATE")));
            applyReq.setSaleCurr(curr);
            applyReq.setSaleExType("Daily Rate");
            applyReq.setSaleExRate(candExRate);

            applyReq.setReceiptDate(glDate);
            applyReq.setReceiptCurr(curr);
            applyReq.setReceiptExType("Daily Rate");
            applyReq.setReceiptExRate(headerExRate);

            applyReq.setApplyAmt(applyAmt);
            applyReq.setApplyAmtKr(applyAmtKr);
            // ALLOCATED_RECEIPT_AMT = APPLY_AMT
            // ALLOCATED_RECEIPT_AMT_KR = APPLY_AMT_KR + GAIN_LOSS_AMT
            applyReq.setAllocatedReceiptAmt(applyAmt);
            applyReq.setAllocatedReceiptAmtKr(applyAmtKr.add(gainLossAmt));

            applyReq.setEvaluGainLossAmt(BigDecimal.ZERO); // 0 in PL/SQL
            applyReq.setGainLossAmt(gainLossAmt);

            applyReq.setBillCustno(custno);
            applyReq.setPayCustno(custno);
            applyReq.setUserId(userId);
            // wrkDate removed as it doesn't exist in DTO

            // Attributes
            applyReq.setAttribute6((String) candidate.get("SALES_DEPT"));
            applyReq.setAttribute10(glDate);
            applyReq.setReverseFlag("Y");
            applyReq.setOnacctApplyAmt(null);

            applyReq.setGlDate(glDate);
            applyReq.setSalesApplyAmtKr(applyAmtKr);

            applyReq.setCreatedBy(userId);
            applyReq.setLastUpdatedBy(userId);
            applyReq.setProgramId("createAutoApply");
            applyReq.setTerminalId("Java");

            receiptRegistMapper.insertReceiptDetail(applyReq);

            applyAmtKrTot = applyAmtKrTot.add(applyAmtKr).add(gainLossAmt);
        }

        // 4. 잔액 존재 시 선수금(On-Account) 처리
        if (remainAmt.compareTo(BigDecimal.ZERO) > 0) {
            String itemGun = arReceiptsMapper.selectLastItemGun(params);

            if (itemGun == null || itemGun.isEmpty()) {
                itemGun = arReceiptsMapper.selectInvItemGun(params);
            }

            Long applyId = arReceiptsMapper.selectReceiptApplyIdSequence();
            // In On-Account case, this is the last apply ID
            // PL/SQL doesn't explicitly set V_APPLY_ID_LAST here for on-account loop?
            // Ah, On-Account is inserted OUTSIDE the loop.

            ReceiptRegistDetailRequest applyReq = new ReceiptRegistDetailRequest();
            applyReq.setApplyId(applyId);
            applyReq.setSlsMstId(0L);
            applyReq.setSalesNo("선수금");
            applyReq.setReceiptId(receiptId);
            applyReq.setApplyType("Receipt");

            applyReq.setSaleDate(glDate);
            applyReq.setSaleCurr(curr);
            applyReq.setSaleExType("Daily Rate");
            applyReq.setSaleExRate(headerExRate);

            applyReq.setReceiptDate(glDate);
            applyReq.setReceiptCurr(curr);
            applyReq.setReceiptExType("Daily Rate");
            applyReq.setReceiptExRate(headerExRate);

            applyReq.setApplyAmt(remainAmt);
            applyReq.setApplyAmtKr(remainAmtKr);

            applyReq.setAllocatedReceiptAmt(remainAmt);
            applyReq.setAllocatedReceiptAmtKr(remainAmtKr);
            applyReq.setEvaluGainLossAmt(BigDecimal.ZERO);
            applyReq.setGainLossAmt(BigDecimal.ZERO);

            applyReq.setBillCustno(custno);
            applyReq.setPayCustno(custno);
            applyReq.setUserId(userId);

            applyReq.setAttribute4(itemGun);
            applyReq.setAttribute8((String) header.get("receiptDept"));
            applyReq.setAttribute10(glDate);
            applyReq.setReverseFlag("Y");

            applyReq.setOnacctApplyAmt(remainAmt);
            applyReq.setGlDate(glDate);
            applyReq.setSalesApplyAmtKr(remainAmtKr);

            applyReq.setCreatedBy(userId);
            applyReq.setLastUpdatedBy(userId);
            applyReq.setProgramId("createAutoApply");
            applyReq.setTerminalId("Java");

            receiptRegistMapper.insertReceiptDetail(applyReq);

            applyAmtKrTot = applyAmtKrTot.add(remainAmtKr).add(BigDecimal.ZERO); // GainLoss 0

            // Update Receipt Header Attribute4
            Map<String, Object> attrParams = new HashMap<>();
            attrParams.put("officeId", officeId);
            attrParams.put("receiptId", receiptId);
            attrParams.put("attribute4", itemGun);
            arReceiptsMapper.updateReceiptAttribute4(attrParams);
        }

        // 5. 외화 반올림 오차 보정 (Rounding Diff)
        if (!"KRW".equals(curr)) {
            // IF r_main.receipt_amt_kr <> v_apply_amt_kr_tot
            if (receiptAmtKr.compareTo(applyAmtKrTot) != 0) {
                if (lastApplyId != null) {
                    BigDecimal diffAmt = receiptAmtKr.subtract(applyAmtKrTot);
                    Map<String, Object> diffParams = new HashMap<>();
                    diffParams.put("diffAmt", diffAmt);
                    diffParams.put("applyId", lastApplyId);
                    arReceiptsMapper.updateSalesApplyAmtKr(diffParams);
                }
            }
        }
    }
}
