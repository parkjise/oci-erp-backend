package com.ocic.onerp.tr.settlement.slip.service;

import java.text.SimpleDateFormat;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.mapper.GlInterfaceMapper;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatAdjSaveRequest;
import com.ocic.onerp.tr.settlement.slip.mapper.LqdtyTrnsferSlipCreatMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * P_TREASURY_TRSLIP_PKG.LOAN_CREATE_FLOATING_BATCH 프로시저 자바 서비 구현
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class PTreasuryTrslipPkgService {

    private final GlInterfaceService glInterfaceService;
    private final GlInterfaceMapper glInterfaceMapper;
    private final LqdtyTrnsferSlipCreatMapper mapper;

    /**
     * 유동성대체전표생성 프로시저 (LOAN_CREATE_FLOATING_BATCH) 로직 대체
     */
    @Transactional
    public void loanCreateFloatingBatch(String asOfficeId, String asBatchId, String asYyyymm, String asUserId, List<LqdtyTrnsferSlipCreatAdjSaveRequest> adjList) {
        if (adjList == null || adjList.isEmpty()) {
            return;
        }

        // 1. Job ID 생성 (GL_INTERFACE_S.NEXTVAL)
        String jobId = glInterfaceMapper.getNextGlJobId();
        
        String vYyyyMmDd = asYyyymm.replaceAll("-", "");
        String vYear = vYyyyMmDd.substring(0, 4);
        
        // 2. 부서코드 (구 프로시저 기준 하드코딩)
        String vDeptCde = "001875";

        LqdtyTrnsferSlipCreatAdjSaveRequest firstAdj = adjList.get(0);
        String cat = firstAdj.getCategory();
        String headerDesc = "";
        if ("차입금".equals(cat)) headerDesc = vYear + "년 차입금 유동성대체";
        else if ("외화차입금".equals(cat)) headerDesc = vYear + "년 외화차입금 유동성대체";
        else if ("회사채".equals(cat)) headerDesc = vYear + "년 회사채 유동성대체";
        else if ("외화회사채".equals(cat)) headerDesc = vYear + "년 외화회사채 유동성대체";

        SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
        
        // 3. GL_INTERFACE 데이터 삽입 (상세 루프)
        int lineCounter = 1;
        for (LqdtyTrnsferSlipCreatAdjSaveRequest adj : adjList) {
            String lineDesc = headerDesc + " " + adj.getLoanName();
            String beginDate = (adj.getAsBeginDate() != null) ? adj.getAsBeginDate().replaceAll("-", "") : vYyyyMmDd;
            String endDate = (adj.getEndDate() != null) ? sdf.format(adj.getEndDate()) : null;
            String custNo = (adj.getCustNo() == null || adj.getCustNo().isEmpty()) ? "0000" : adj.getCustNo();

            // DR (차변)
            insertGlInterfaceRow(jobId, asUserId, asOfficeId, vDeptCde, vYyyyMmDd, asBatchId, headerDesc,
                                lineCounter++, vYyyyMmDd, "D", adj.getAsMasterAcct(), 
                                adj.getAmountAccounted(), adj.getAmountEntered(), adj.getCurr(), adj.getExRate(),
                                custNo, adj.getBankCode(), lineDesc, beginDate, endDate);

            // CR (대변)
            insertGlInterfaceRow(jobId, asUserId, asOfficeId, vDeptCde, vYyyyMmDd, asBatchId, headerDesc,
                                lineCounter++, vYyyyMmDd, "C", adj.getAsMasterFloatingAcct(), 
                                adj.getAmountAccounted(), adj.getAmountEntered(), adj.getCurr(), adj.getExRate(),
                                custNo, adj.getBankCode(), lineDesc, beginDate, endDate);
        }

        // 4. GL Import 호출 (gl_interface_PKG.GL_IMPORT 대체)
        GlInterfaceImportRequest importReq = GlInterfaceImportRequest.builder()
                .jobId(jobId)
                .delIfTable("N")
                .commit("N")
                .build();
        
        GlInterfaceResultResponse importResp = glInterfaceService.importGlInterface(importReq);
        
        if (!"S".equals(importResp.getPResult())) {
            throw new OnerpBizException(importResp.getPErrbuff());
        }

        Long slpHeaderId = importResp.getSlpHeaderId();

        // 5. DB SLP_HEADER_ID 업데이트 (Adjustment 테이블)
        mapper.updateAdjSlpHeaderId(String.valueOf(slpHeaderId), asBatchId);
    }

    private void insertGlInterfaceRow(String jobId, String userId, String officeId, String deptCde, String bltDate, String batchId, String headerDesc,
                                    int lineNumber, String glDate, String drCrType, String accCode,
                                    double amount, double amountFr, String curr, double exRate,
                                    String custNo, String bankCode, String lineDesc, String occurDate, String maturDate) {
        java.util.Map<String, Object> map = new java.util.HashMap<>();
        map.put("jobId", jobId);
        map.put("status", "N");
        map.put("userId", userId);
        map.put("hBltOfficeId", officeId);
        map.put("hBltDeptAckSlp", "TR");
        map.put("hBltDateAckSlp", bltDate);
        map.put("hMakeDept", deptCde);
        map.put("hSlipType", "T");
        map.put("hSlipSrc", "T84");
        map.put("hOrgId", "HO");
        map.put("hSourceTable", "ACCT.adjustment");
        map.put("hKeyFieldNames", "to_slip_id");
        map.put("hKeyDataType", "NUMBER");
        map.put("hKeyValue", batchId);
        map.put("hDescription", headerDesc);
        map.put("hCurrUnit", curr);
        map.put("hReference4", "대체");

        map.put("dLineNumber", lineNumber);
        map.put("dGlDate", glDate);
        map.put("dDrCrType", drCrType);
        map.put("dAccountCode", accCode);
        map.put("dAmount", new java.math.BigDecimal(String.valueOf(amount)));
        map.put("dAmountFr", new java.math.BigDecimal(String.valueOf(amountFr)));
        map.put("dCurr", curr);
        map.put("dExchgRate", new java.math.BigDecimal(String.valueOf(exRate)));
        map.put("dExRateType", exRate == 1.0 ? "User" : "Daily Rate");
        map.put("dAccMgmtNbr1", custNo);
        map.put("dAccMgmtNbr2", bankCode);
        map.put("dAccMgmtNbr3", custNo);
        map.put("dDescription", lineDesc);
        map.put("dOccurDate", occurDate);
        map.put("dMaturDate", maturDate);
        map.put("dPssnDept", deptCde);
        map.put("dOrgId", "HO");
        map.put("dDvs", "HO");

        glInterfaceMapper.insertGlInterface(map);
    }
}
