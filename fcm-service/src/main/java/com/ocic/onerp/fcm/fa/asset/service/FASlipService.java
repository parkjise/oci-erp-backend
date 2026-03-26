
package com.ocic.onerp.fcm.fa.asset.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.fa.asset.mapper.FAMastrRegistMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.mapper.GlInterfaceMapper;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * FA 전표 생성/삭제 서비스
 * PL/SQL FA_TRANS.P_CRT_SLIP / P_DEL_SLIP 프로시저를 Java로 마이그레이션
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class FASlipService {

    private final FAMastrRegistMapper faMapper;
    private final GlInterfaceMapper glMapper;
    private final GlInterfaceService glInterfaceService;

    /**
     * 유형자산 전표 생성 (FA_TRANS.P_CRT_SLIP)
     */
    @Transactional
    public Map<String, Object> createGlSlip(String officeId, Long assetHistId) {
        Map<String, Object> result = new HashMap<>();
        log.info("00. 회계전표생성 Start! assetHistId={}", assetHistId);

        // 01. 이력 조회
        Map<String, Object> hist = faMapper.selectAssetHistoryById(assetHistId);
        if (hist == null) {
            throw new OnerpBizException("자산 이력을 찾을 수 없습니다. ASSET_HIST_ID=" + assetHistId);
        }
        log.info("01. assetHistId={}", assetHistId);

        // 02. FIXSTS 타입 속성 조회
        String type = str(hist.get("TYPE"));
        Map<String, Object> fixSts = faMapper.selectFixStsType(type);
        if (fixSts == null) {
            throw new OnerpBizException("이력 타입 정보를 찾을 수 없습니다. TYPE=" + type);
        }
        String drCr = str(fixSts.get("DR_CR"));
        String slipExptnSrc = str(fixSts.get("SLIP_EXPTN_SRC"));
        String cdeNme = str(fixSts.get("CDE_NME"));
        if (slipExptnSrc == null || slipExptnSrc.isEmpty())
            slipExptnSrc = " ";
        log.info("02. slipExptnSrc={}", slipExptnSrc);

        // 금액 결정
        BigDecimal amt, amtF;
        if ("D".equals(drCr)) {
            amt = num(hist.get("DR_AMT"));
            amtF = num(hist.get("DR_AMT_F"));
        } else {
            amt = num(hist.get("CR_AMT"));
            amtF = num(hist.get("CR_AMT_F"));
        }

        // 03. 마스터 조회
        Long masterId = toLong(hist.get("MASTER_ID"));
        Map<String, Object> mst = faMapper.selectAssetMasterById(masterId);
        if (mst == null) {
            throw new OnerpBizException("자산 마스터를 찾을 수 없습니다. MASTER_ID=" + masterId);
        }

        // 04. 소분류 조회
        String lcode = str(mst.get("LCODE"));
        String scode = str(mst.get("SCODE"));
        Map<String, Object> scodeInfo = faMapper.selectFixScodeInfo(lcode, scode);
        if (scodeInfo == null) {
            throw new OnerpBizException("소분류 정보를 찾을 수 없습니다. LCODE=" + lcode + ", SCODE=" + scode);
        }

        // 05. 대표사업장
        String mstOfficeId = str(mst.get("OFFICE_ID"));
        String rpsnOffice = faMapper.getRpsnOffice(mstOfficeId);

        // 06. 자동 계정코드 조회
        String gainAccCde = faMapper.getAutoAccCde(mstOfficeId, "RETIRE", "GAIN", "*DEFAULT");
        String lossAccCde = faMapper.getAutoAccCde(mstOfficeId, "RETIRE", "LOSS", "*DEFAULT");
        String salesAccCde = faMapper.getAutoAccCde(mstOfficeId, "RETIRE", "SALES", "*DEFAULT");
        String cipClearing = faMapper.getCipClearing(rpsnOffice);

        // 07. 차변/대변 계정 결정
        String accCdeDr, accCdeCr;
        if ("F01".equals(slipExptnSrc)) {
            accCdeDr = str(scodeInfo.get("ACC_CODE_S"));
            accCdeCr = str(scodeInfo.get("ACC_CODE_G"));
        } else if ("F02".equals(slipExptnSrc) || "F03".equals(slipExptnSrc)) {
            accCdeDr = str(scodeInfo.get("ACC_CODE"));
            String apAcctCde = str(hist.get("AP_ACCT_CDE"));
            accCdeCr = (apAcctCde == null || apAcctCde.isEmpty()) ? cipClearing : apAcctCde;
        } else if ("F04".equals(slipExptnSrc)) {
            String apAcctCde = str(hist.get("AP_ACCT_CDE"));
            accCdeDr = (apAcctCde == null || apAcctCde.isEmpty()) ? cipClearing : apAcctCde;
            accCdeCr = str(scodeInfo.get("ACC_CODE"));
        } else if ("F05".equals(slipExptnSrc)) {
            accCdeDr = str(scodeInfo.get("ACC_CODE_I"));
            accCdeCr = str(scodeInfo.get("ACC_CODE_F"));
        } else if ("F06".equals(slipExptnSrc) || "F07".equals(slipExptnSrc) || "F08".equals(slipExptnSrc)) {
            accCdeDr = str(scodeInfo.get("ACC_CODE_G"));
            accCdeCr = str(scodeInfo.get("ACC_CODE"));
            gainAccCde = str(scodeInfo.get("ACC_CODE_P"));
            lossAccCde = str(scodeInfo.get("ACC_CODE_L"));
        } else {
            accCdeDr = str(scodeInfo.get("ACC_CODE"));
            accCdeCr = str(scodeInfo.get("ACC_CODE_G"));
        }
        log.info("07. slipExptnSrc={}, accCdeDr={}, accCdeCr={}", slipExptnSrc, accCdeDr, accCdeCr);

        // 08. 기존 전표 삭제
        Long existingAccSlpId = toLong(hist.get("ACC_SLP_ID"));
        if (existingAccSlpId != null && existingAccSlpId > 0) {
            GlInterfaceResultResponse delResult = glInterfaceService.deleteGlJournal(
                    GlInterfaceDeleteRequest.builder().slpHeaderId(existingAccSlpId).commit("Y").build());
            if (!"S".equals(delResult.getPResult())) {
                throw new OnerpBizException("기존 전표 삭제 실패: " + delResult.getPErrbuff());
            }
        }

        // 09. GL_INTERFACE JOB_ID 생성
        String rawJobId = glMapper.getNextGlJobId();
        String jobId = "FA" + String.format("%09d", Long.parseLong(rawJobId));
        log.info("08. jobId={}", jobId);

        String histOfficeId = str(hist.get("OFFICE_ID"));
        String transDate = str(hist.get("TRANS_DATE"));
        String mstDeptCde = str(mst.get("DEPT_CDE"));
        String histOrgId = str(hist.get("ORG_ID"));
        String assetCode = str(mst.get("ASSET_CODE"));
        String remark = str(hist.get("REMARK"));
        String custno = str(hist.get("CUSTNO"));
        String purchaseCustno = str(mst.get("PURCHASE_CUSTNO"));
        String lastUpdatedBy = str(hist.get("LAST_UPDATED_BY"));
        String projectCode = str(hist.get("PROJECT_CODE"));
        String cstCde = str(mst.get("CST_CDE"));
        String attribute4 = str(hist.get("ATTRIBUTE4"));
        BigDecimal retireGainLoss = num(hist.get("RETIRE_GAIN_LOSS"));
        BigDecimal thisPeriodDepreAmt = num(hist.get("THIS_PERIOD_DEPRE_AMT"));
        BigDecimal thisPeriodDemageAmt = num(hist.get("THIS_PERIOD_DEMAGE_AMT"));

        // 적요
        String hDescription = (remark == null || remark.isEmpty()) ? cdeNme + " : " + assetCode : remark;
        String dvsCde = faMapper.getDvsCde(histOfficeId, mstDeptCde);
        String custnoVal = (custno != null && !custno.isEmpty()) ? custno : purchaseCustno;

        int lineNumber = 0;

        // ========== 10. 차변(DR) 라인 ==========
        lineNumber++;
        BigDecimal drAmount, drAmountFr;
        if ("F06".equals(slipExptnSrc) || "F07".equals(slipExptnSrc) || "F08".equals(slipExptnSrc)) {
            drAmount = thisPeriodDepreAmt.negate();
            drAmountFr = thisPeriodDepreAmt.negate();
        } else {
            drAmount = amt.add(retireGainLoss);
            drAmountFr = amtF.add(retireGainLoss);
        }
        Map<String, Object> drLine = buildGlIfLine(jobId, lineNumber, transDate, "D", accCdeDr,
                drAmount, drAmountFr, mstDeptCde, dvsCde, histOrgId, remark, custnoVal,
                histOfficeId, slipExptnSrc, assetHistId, assetCode, hDescription,
                lastUpdatedBy, projectCode, cstCde, attribute4, mstOfficeId, histOfficeId);
        setAccMgmtInfo(drLine, histOfficeId, accCdeDr, custnoVal, projectCode, transDate, cstCde, attribute4);
        glMapper.insertGlInterface(drLine);
        log.info("10. 차변 insert 완료");

        // 10.1 사업장 이동 시 상대 사업장 대변
        if ("F06".equals(slipExptnSrc)) {
            lineNumber++;
            Map<String, Object> drF06 = buildGlIfLine(jobId, lineNumber, transDate, "C", accCdeDr,
                    drAmount, drAmountFr, str(hist.get("DEPT_CDE")), str(hist.get("DVS")), str(hist.get("DVS")),
                    assetCode + "사업장이동 : " + histOrgId + "->" + str(hist.get("DVS")),
                    custnoVal, histOfficeId, slipExptnSrc, assetHistId, assetCode, hDescription,
                    lastUpdatedBy, projectCode, cstCde, attribute4, mstOfficeId, histOfficeId);
            glMapper.insertGlInterface(drF06);
        }

        // ========== 11. 대변(CR) 라인 ==========
        lineNumber++;
        Map<String, Object> crLine = buildGlIfLine(jobId, lineNumber, transDate, "C", accCdeCr,
                amt, amtF, mstDeptCde, dvsCde, histOrgId, remark, custnoVal,
                histOfficeId, slipExptnSrc, assetHistId, assetCode, hDescription,
                lastUpdatedBy, projectCode, cstCde, attribute4, mstOfficeId, histOfficeId);
        setAccMgmtInfo(crLine, mstOfficeId, accCdeCr, custnoVal, projectCode, transDate, cstCde, attribute4);
        glMapper.insertGlInterface(crLine);
        log.info("11. 대변 insert 완료");

        // 11.1 사업장 이동 시 상대 사업장 차변
        if ("F06".equals(slipExptnSrc)) {
            lineNumber++;
            Map<String, Object> crF06 = buildGlIfLine(jobId, lineNumber, transDate, "D", accCdeCr,
                    amt, amtF, str(hist.get("DEPT_CDE")), str(hist.get("DVS")), str(hist.get("DVS")),
                    assetCode + "사업장이동 : " + histOrgId + "->" + str(hist.get("DVS")),
                    custnoVal, histOfficeId, slipExptnSrc, assetHistId, assetCode, hDescription,
                    lastUpdatedBy, projectCode, cstCde, attribute4, mstOfficeId, histOfficeId);
            glMapper.insertGlInterface(crF06);
        }

        // ========== 12. 처분(폐기) 손익 라인 ==========
        if (retireGainLoss.compareTo(BigDecimal.ZERO) != 0
                && ("F07".equals(slipExptnSrc) || "F08".equals(slipExptnSrc))) {
            lineNumber++;
            String glDrCr;
            String glAccCode;
            if (retireGainLoss.compareTo(BigDecimal.ZERO) < 0) {
                glDrCr = "D";
                glAccCode = "F08".equals(slipExptnSrc) ? str(scodeInfo.get("ACC_CODE_Q")) : lossAccCde;
            } else {
                glDrCr = "C";
                glAccCode = "F08".equals(slipExptnSrc) ? str(scodeInfo.get("ACC_CODE_Q")) : gainAccCde;
            }
            Map<String, Object> glLine = buildGlIfLine(jobId, lineNumber, transDate, glDrCr, glAccCode,
                    retireGainLoss.abs(), retireGainLoss.abs(), mstDeptCde, dvsCde, histOrgId,
                    assetCode + " 유형자산처분", custnoVal, histOfficeId, slipExptnSrc,
                    assetHistId, assetCode, hDescription, lastUpdatedBy, projectCode, cstCde, attribute4,
                    mstOfficeId, histOfficeId);
            setAccMgmtInfo(glLine, histOfficeId, glAccCode, custnoVal, projectCode, transDate, cstCde, attribute4);
            glMapper.insertGlInterface(glLine);
        }

        // ========== 13. 매각 시 정산미수금 라인 ==========
        if ("F07".equals(slipExptnSrc)) {
            lineNumber++;
            BigDecimal salesAmt = num(hist.get("SALES_AMT"));
            BigDecimal salesAmtF = num(hist.get("SALES_AMT_F"));
            String curr = str(hist.get("CURR"));
            Map<String, Object> salesLine = buildGlIfLine(jobId, lineNumber, transDate, "D", salesAccCde,
                    salesAmt.abs(), salesAmtF.abs(), mstDeptCde, dvsCde, histOrgId,
                    assetCode + " 정산미수금", custnoVal, histOfficeId, slipExptnSrc,
                    assetHistId, assetCode, hDescription, lastUpdatedBy, projectCode, cstCde, attribute4,
                    mstOfficeId, histOfficeId);
            salesLine.put("dCurr", curr);
            if (!"KRW".equals(curr)) {
                salesLine.put("dExchgRate", num(hist.get("EX_RATE")));
                String exRateType = str(hist.get("EX_RATE_TYPE"));
                salesLine.put("dExRateType", exRateType != null && !exRateType.isEmpty() ? exRateType : "User");
            }
            setAccMgmtInfo(salesLine, histOfficeId, salesAccCde, custnoVal, projectCode, transDate, cstCde, attribute4);
            glMapper.insertGlInterface(salesLine);
        }

        // ========== 14. 손상차손누계액 라인 ==========
        if (("F06".equals(slipExptnSrc) || "F07".equals(slipExptnSrc) || "F08".equals(slipExptnSrc))
                && thisPeriodDemageAmt.compareTo(BigDecimal.ZERO) != 0) {
            String accCodeF = str(scodeInfo.get("ACC_CODE_F"));
            if (accCodeF != null && !accCodeF.isEmpty()) {
                lineNumber++;
                Map<String, Object> dmgLine = buildGlIfLine(jobId, lineNumber, transDate, "D", accCodeF,
                        thisPeriodDemageAmt.negate(), thisPeriodDemageAmt.negate(),
                        mstDeptCde, dvsCde, histOrgId, assetCode + " 손상차손누계액계정", custnoVal,
                        histOfficeId, slipExptnSrc, assetHistId, assetCode, hDescription,
                        lastUpdatedBy, projectCode, cstCde, attribute4, mstOfficeId, histOfficeId);
                setAccMgmtInfo(dmgLine, histOfficeId, accCodeF, custnoVal, projectCode, transDate, cstCde, attribute4);
                glMapper.insertGlInterface(dmgLine);

                // 사업장 이동 시 상대 대변
                if ("F06".equals(slipExptnSrc)) {
                    lineNumber++;
                    Map<String, Object> dmgF06 = buildGlIfLine(jobId, lineNumber, transDate, "C", accCodeF,
                            thisPeriodDemageAmt.negate(), thisPeriodDemageAmt.negate(),
                            str(hist.get("DEPT_CDE")), str(hist.get("DVS")), str(hist.get("DVS")),
                            assetCode + "사업장이동 : " + histOrgId + "->" + str(hist.get("DVS")),
                            custnoVal, histOfficeId, slipExptnSrc, assetHistId, assetCode, hDescription,
                            lastUpdatedBy, projectCode, cstCde, attribute4, mstOfficeId, histOfficeId);
                    glMapper.insertGlInterface(dmgF06);
                }
            }
        }

        // ========== 15. GL Import ==========
        log.info("15. GL Import 시작, jobId={}", jobId);
        GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
                GlInterfaceImportRequest.builder().jobId(jobId).delIfTable("N").commit("N").build());

        if (!"S".equals(importResult.getPResult())) {
            throw new OnerpBizException("회계전표 생성 에러! " + importResult.getPErrbuff());
        }

        // 16. 이력에 전표ID 업데이트
        Long slpHeaderId = importResult.getSlpHeaderId();
        faMapper.updateHistoryAccSlpId(assetHistId, slpHeaderId);

        result.put("success", "회계전표 생성 완료!");
        result.put("slpHeaderId", slpHeaderId);
        log.info("16. 전표생성 완료, slpHeaderId={}", slpHeaderId);
        return result;
    }

    /**
     * 유형자산 전표 삭제 (FA_TRANS.P_DEL_SLIP)
     */
    @Transactional
    public Map<String, Object> deleteGlSlip(String officeId, Long assetHistId, Long accSlpId) {
        Map<String, Object> result = new HashMap<>();
        log.info("01. deleteGlSlip Start! accSlpId={}", accSlpId);

        // GL 전표 삭제
        GlInterfaceResultResponse delResult = glInterfaceService.deleteGlJournal(
                GlInterfaceDeleteRequest.builder().slpHeaderId(accSlpId).commit("Y").build());

        if (!"S".equals(delResult.getPResult())) {
            throw new OnerpBizException("회계전표 삭제 에러! " + delResult.getPErrbuff());
        }

        // 이력에서 전표ID NULL 처리
        faMapper.updateHistoryAccSlpIdNull(accSlpId);

        result.put("success", "회계전표 삭제 완료!");
        log.info("02. 전표삭제 완료, accSlpId={}", accSlpId);
        return result;
    }

    /**
     * 마스터 상태 업데이트
     */
    @Transactional
    public void updateMasterStatus(String officeId, String assetCode) {
        faMapper.updateMasterStatus(officeId, assetCode);
    }

    /**
     * 이력 비고 업데이트
     */
    @Transactional
    public void updateHistoryRemark(Long assetHistId, String officeId, String remark) {
        faMapper.updateHistoryRemark(assetHistId, officeId, remark);
    }

    // ======================== Helper Methods ========================

    private Map<String, Object> buildGlIfLine(String jobId, int lineNumber, String transDate,
            String drCrType, String accountCode, BigDecimal amount, BigDecimal amountFr,
            String pssnDept, String dvs, String orgId, String description, String custno,
            String histOfficeId, String slipSrc, Long assetHistId, String assetCode,
            String hDescription, String userId, String projectCode, String cstCde,
            String attribute4, String mstOfficeId, String hBltOfficeId) {
        Map<String, Object> m = new HashMap<>();
        m.put("jobId", jobId);
        m.put("status", "NEW");
        m.put("userId", userId);
        // Header
        m.put("hBltOfficeId", hBltOfficeId);
        m.put("hBltDeptAckSlp", "MSD");
        m.put("hBltDateAckSlp", transDate);
        m.put("hMakeDept", pssnDept);
        m.put("hSlipType", "F");
        m.put("hSlipSrc", slipSrc);
        m.put("hOrgId", orgId);
        m.put("hSourceTable", "ACCT.ASSET_HISTORY");
        m.put("hKeyFieldNames", "ASSET_HIST_ID");
        m.put("hKeyDataType", "NUMBER");
        m.put("hKeyValue", String.valueOf(assetHistId));
        m.put("hReference1", String.valueOf(assetHistId));
        m.put("hCurrUnit", "KRW");
        m.put("hDescription", hDescription);
        // Detail
        m.put("dLineNumber", lineNumber);
        m.put("dGlDate", transDate);
        m.put("dDrCrType", drCrType);
        m.put("dAccountCode", accountCode);
        m.put("dAmount", amount);
        m.put("dAmountFr", amountFr);
        m.put("dCurr", "KRW");
        m.put("dExchgRate", BigDecimal.ONE);
        m.put("dExRateType", "User");
        m.put("dPssnDept", pssnDept);
        m.put("dDvs", dvs);
        m.put("dOrgId", orgId);
        m.put("dAccMgmtNbr3", custno);
        m.put("dDescription", description);
        m.put("dFromSource", "ACCT.ASSET_HISTORY");
        m.put("dSourceId", assetHistId);
        return m;
    }

    private void setAccMgmtInfo(Map<String, Object> line, String officeId, String accCode,
            String custno, String projectCode, String transDate, String cstCde, String attribute4) {
        Map<String, Object> accInfo = faMapper.selectAccountCodeInfo(officeId, accCode);
        if (accInfo == null)
            return;

        String nbr1Opt = str(accInfo.get("ACC_MGMT_NBR1_OPT"));
        String nbr1Type = str(accInfo.get("ACC_MGMT_NBR1_TYPE"));
        String nbr2Opt = str(accInfo.get("ACC_MGMT_NBR2_OPT"));
        String nbr2Type = str(accInfo.get("ACC_MGMT_NBR2_TYPE"));
        String occurDateOpt = str(accInfo.get("OCCUR_DATE_OPT"));
        String maturDateOpt = str(accInfo.get("MATUR_DATE_OPT"));
        String cstCdeOpt = str(accInfo.get("CST_CDE_OPT"));
        String finGdsGrpOpt = str(accInfo.get("FIN_GDS_GRP_OPT"));

        line.put("dAccMgmtNbr1Type", nbr1Type);
        line.put("dAccMgmtNbr2Type", nbr2Type);

        if (!"2".equals(nbr1Opt)) {
            if ("03".equals(nbr1Type)) {
                line.put("dAccMgmtNbr1", custno);
            } else if ("05".equals(nbr1Type)) {
                String pc = (projectCode != null && !projectCode.isEmpty()) ? projectCode : "00001";
                line.put("dAccMgmtNbr1", pc);
                line.put("dProjectCode", pc);
            }
        }
        if (!"2".equals(nbr2Opt)) {
            if ("03".equals(nbr2Type)) {
                line.put("dAccMgmtNbr2", custno);
            }
        }
        if ("1".equals(occurDateOpt))
            line.put("dOccurDate", transDate);
        if ("1".equals(maturDateOpt))
            line.put("dMaturDate", transDate);
        if ("1".equals(cstCdeOpt))
            line.put("dCstCde", cstCde);
        if (!"2".equals(finGdsGrpOpt)) {
            line.put("dFinGdsGrpCde", attribute4);
        }
    }

    private String str(Object val) {
        return val == null ? null : val.toString();
    }

    private BigDecimal num(Object val) {
        if (val == null)
            return BigDecimal.ZERO;
        if (val instanceof BigDecimal)
            return (BigDecimal) val;
        return new BigDecimal(val.toString());
    }

    private Long toLong(Object val) {
        if (val == null)
            return null;
        if (val instanceof Number)
            return ((Number) val).longValue();
        try {
            return Long.parseLong(val.toString());
        } catch (Exception e) {
            return null;
        }
    }
}
