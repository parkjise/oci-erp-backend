/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CtrNoteRToTrslipService.java (fcm-service)
 * 설명        : 받을어음 전표처리 서비스
 * 변경이력    :
 * - 2026.03.24 : LeeSangChan (최초 작성)
 * - 2026.03.24 : LeeSangChan (Map을 DTO로 리팩토링하여 CamelCase 준수)
 */
package com.ocic.onerp.tr.notes.notesreceivable.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import com.ocic.onerp.tr.notes.notesreceivable.dto.CtrNoteRToTrslipRequest;
import com.ocic.onerp.tr.notes.notesreceivable.mapper.CtrNoteRToTrslipMapper;
import com.ocic.onerp.tr.notes.notesreceivable.dto.*;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 구프로시저명 : CTR_NOTE_R_TO_TRSLIP (받을어음 전표 생성 및 취소)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CtrNoteRToTrslipService {

    private final CtrNoteRToTrslipMapper ctrNoteRToTrslipMapper;
    private final GlInterfaceService glInterfaceService;

    /**
     * 받을어음 전표 생성 (CTR_NOTE_R_TO_TRSLIP.P_CRT_TRSLIP 대응)
     */
    @Transactional
    public CtrNoteRToTrslipRequest createNoteTrSlip(CtrNoteRToTrslipRequest request) {
        log.info("받을어음 전표 생성 시작: NoteHistoryId={}", request.getNoteHistoryId());
        try {
            NoteHistoryDto noteH = ctrNoteRToTrslipMapper.selectNoteHistory(request.getNoteHistoryId());
            if (noteH == null) throw new RuntimeException("Note History Not Found : " + request.getNoteHistoryId());
            
            Long jobIdSeq = ctrNoteRToTrslipMapper.selectNextJobId();
            String jobId = "TR" + String.format("%09d", jobIdSeq);

            Long oldTransId = noteH.getTransId();
            if (oldTransId != null) deleteGlSlip(oldTransId);

            insertJournalLines(jobId, request, noteH, 1);

            GlInterfaceImportRequest importReq = new GlInterfaceImportRequest();
            importReq.setJobId(jobId);
            importReq.setDelIfTable("N");
            importReq.setCommit("N");
            
            GlInterfaceResultResponse result = glInterfaceService.importGlInterface(importReq);
            
            if ("S".equals(result.getPResult())) {
                ctrNoteRToTrslipMapper.updateNoteHistoryTransId(request.getNoteHistoryId(), result.getSlpHeaderId());
                request.setPSlpHeaderId(result.getSlpHeaderId());
                request.setSlpHeaderId(result.getSlpHeaderId());
                request.setPAccSlpId(result.getSlpHeaderId());
            }
            request.setPResult(result.getPResult());
            request.setPErrbuff(result.getPErrbuff());
        } catch (Exception e) {
            log.error("어음 전표 생성 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }
        return request;
    }

    /**
     * AS-IS: apps.CTR_TR_BATCH_S.Nextval
     */
    @Transactional(readOnly = true)
    public Long selectNextTrBatchId() {
        return ctrNoteRToTrslipMapper.selectNextTrBatchId();
    }

    /**
     * 받을어음 전표 삭제 (CTR_NOTE_R_TO_TRSLIP.P_DEL_TRSLIP 대응)
     */
    @Transactional
    public CtrNoteRToTrslipRequest deleteNoteTrSlip(CtrNoteRToTrslipRequest request) {
        log.info("받을어음 전표 삭제 시작: SlpHeaderId={}", request.getSlpHeaderId());
        try {
            deleteGlSlip(request.getSlpHeaderId());
            ctrNoteRToTrslipMapper.resetNoteHistoryTransId(request.getNoteHistoryId());
            request.setPResult("OK");
        } catch (Exception e) {
            log.error("받을어음 전표 삭제 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }
        return request;
    }

    /**
     * 받을어음 배치 전표 생성 (CTR_NOTE_R_TO_TRSLIP.P_CRT_TRSLIP_BATCH 대응)
     */
    @Transactional
    public CtrNoteRToTrslipRequest createNoteBatchTrSlip(CtrNoteRToTrslipRequest request) {
        log.info("받을어음 배치 전표 생성 시작: BatchId={}", request.getBatchId());
        try {
            List<NoteHistoryDto> noteList = ctrNoteRToTrslipMapper.selectNoteHistoryBatch(request.getBatchId());
            if (noteList == null || noteList.isEmpty()) throw new RuntimeException("배치 대상이 없습니다.");

            Long jobIdSeq = ctrNoteRToTrslipMapper.selectNextJobId();
            String jobId = "TR" + String.format("%09d", jobIdSeq);
            int lineNo = 1;

            for (NoteHistoryDto noteH : noteList) {
                Long oldTransId = noteH.getTransId();
                if (oldTransId != null) deleteGlSlip(oldTransId);
                lineNo = insertJournalLines(jobId, request, noteH, lineNo);
            }

            GlInterfaceImportRequest importReq = new GlInterfaceImportRequest();
            importReq.setJobId(jobId);
            importReq.setDelIfTable("N");
            importReq.setCommit("N");
            
            GlInterfaceResultResponse result = glInterfaceService.importGlInterface(importReq);
            
            if ("S".equals(result.getPResult())) {
                for (NoteHistoryDto h : noteList) {
                    ctrNoteRToTrslipMapper.updateNoteHistoryTransId(h.getNoteHistoryId(), result.getSlpHeaderId());
                }
                request.setPAccSlpId(result.getSlpHeaderId());
            }
            request.setPResult(result.getPResult());
            request.setPErrbuff(result.getPErrbuff());
        } catch (Exception e) {
            log.error("배치 전표 생성 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }
        return request;
    }

    /**
     * 받을어음 배치 전표 삭제 (CTR_NOTE_R_TO_TRSLIP.P_DEL_TRSLIP_BATCH 대응)
     */
    @Transactional
    public CtrNoteRToTrslipRequest deleteNoteBatchTrSlip(CtrNoteRToTrslipRequest request) {
        log.info("받을어음 배치 전표 삭제 시작: SlpHeaderId={}", request.getSlpHeaderId());
        try {
            Long slpId = request.getSlpHeaderId();
            deleteGlSlip(slpId);

            List<NoteHistoryDto> histories = ctrNoteRToTrslipMapper.selectNoteHistoryByTransId(slpId);
            for (NoteHistoryDto h : histories) {
                Long noteId = h.getNoteReceivableId();
                Integer maxHistNum = ctrNoteRToTrslipMapper.selectMaxHistoryNum(noteId);
                NoteHistoryDto prevH = ctrNoteRToTrslipMapper.selectNoteHistoryByNum(noteId, maxHistNum - 1);
                
                if (prevH != null) {
                    Map<String, Object> updateParams = new HashMap<>();
                    updateParams.put("noteReceivableId", noteId);
                    updateParams.put("status", prevH.getNoteReceivableStatus());
                    updateParams.put("lastStatusDate", prevH.getNoteHistoryDate());
                    updateParams.put("lastHistNum", prevH.getNoteHistoryNum());
                    ctrNoteRToTrslipMapper.updateNoteMasterStatus(updateParams);
                }
                ctrNoteRToTrslipMapper.deleteNoteHistory(h.getNoteHistoryId());
            }
            request.setPResult("OK");
        } catch (Exception e) {
            log.error("배치 전표 삭제 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }
        return request;
    }

    /**
     * 받을어음 부도변제 전표 생성 (CTR_NOTE_R_TO_TRSLIP.P_CRT_REPAY_TRSLIP 대응)
     */
    @Transactional
    public CtrNoteRToTrslipRequest createNoteRepayTrSlip(CtrNoteRToTrslipRequest request) {
        log.info("받을어음 부도변제 전표 생성 시작: RepayId={}", request.getNoteRepayId());
        try {
            NoteRepaymentDto repay = ctrNoteRToTrslipMapper.selectNoteRepayment(request.getNoteRepayId());
            if (repay == null) throw new RuntimeException("부도변제 정보를 찾을 수 없습니다.");

            Long noteId = repay.getNoteReceivableId();
            NoteMasterDto noteM = ctrNoteRToTrslipMapper.selectNoteMaster(noteId);
            String officeId = noteM.getOfficeId();

            Long jobIdSeq = ctrNoteRToTrslipMapper.selectNextJobId();
            String jobId = "TR" + String.format("%09d", jobIdSeq);

            // 기존 전표 삭제
            Long oldTransId = repay.getTransId();
            if (oldTransId != null) deleteGlSlip(oldTransId);

            String dnoteAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "DNOTE"));

            String pssnDept = "301010";
            NoteLookupDto lookupFin = ctrNoteRToTrslipMapper.selectLookupInfo(officeId, "FINANCE_DEPT", null, null);
            if (lookupFin != null) pssnDept = lookupFin.getLookupCode();
            
            String hDescription = noteM.getNoteReceivableNumber() + " 부도변제";
            String custNo = noteM.getCustno();
            if (custNo != null) {
                String custName = ctrNoteRToTrslipMapper.selectCustName(custNo);
                if (custName != null) hDescription = custName + "-" + hDescription;
            }

            // 분개 데이터 생성
            Map<String, Object> commonGl = new HashMap<>();
            commonGl.put("jobId", jobId);
            commonGl.put("userId", request.getUserId());
            commonGl.put("programId", request.getProgramId());
            commonGl.put("terminalId", request.getTerminalId());
            commonGl.put("hBltOfficeId", officeId);
            commonGl.put("hBltDeptAckSlp", "TR");
            commonGl.put("hBltDateAckSlp", repay.getRepayDate());
            commonGl.put("hMakeDept", pssnDept);
            commonGl.put("hSlipType", "T");
            commonGl.put("hSlipSrc", "T55"); // 부도변제
            commonGl.put("hOrgId", officeId);
            commonGl.put("hKeyValue", request.getNoteRepayId().toString());
            commonGl.put("hCurrUnit", noteM.getCurrency());
            commonGl.put("hDescription", hDescription);

            // Line 1: 차변 (Repay Account)
            Map<String, Object> line1 = new HashMap<>(commonGl);
            line1.put("dGlDate", repay.getRepayDate());
            line1.put("dDrCrType", "D");
            line1.put("dLineNumber", 1);
            line1.put("dAmount", repay.getRepayAmount());
            line1.put("dAmountFr", repay.getRepayAmount());
            line1.put("dAccountCode", repay.getAcctCode());
            setAccMgmtOption(line1, officeId, repay.getAcctCode(), noteM, null, repay.getBankCde(), repay.getBankAcctNbr());
            ctrNoteRToTrslipMapper.insertGlInterface(line1);

            // Line 2: 대변 (Defaulted Note)
            Map<String, Object> line2 = new HashMap<>(commonGl);
            line2.put("dGlDate", repay.getRepayDate());
            line2.put("dDrCrType", "C");
            line2.put("dLineNumber", 2);
            line2.put("dAmount", repay.getRepayAmount());
            line2.put("dAmountFr", repay.getRepayAmount());
            line2.put("dAccountCode", dnoteAccCde);
            setAccMgmtOption(line2, officeId, dnoteAccCde, noteM, null, null, null);
            ctrNoteRToTrslipMapper.insertGlInterface(line2);

            GlInterfaceImportRequest importReq = new GlInterfaceImportRequest();
            importReq.setJobId(jobId);
            importReq.setDelIfTable("N");
            importReq.setCommit("N");
            
            GlInterfaceResultResponse result = glInterfaceService.importGlInterface(importReq);
            
            if ("S".equals(result.getPResult())) {
                ctrNoteRToTrslipMapper.updateNoteRepayTransId(request.getNoteRepayId(), result.getSlpHeaderId());
                request.setPSlpHeaderId(result.getSlpHeaderId());
            }
            request.setPResult(result.getPResult());
            request.setPErrbuff(result.getPErrbuff());
        } catch (Exception e) {
            log.error("부도변제 전표 생성 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }
        return request;
    }

    private int insertJournalLines(String jobId, CtrNoteRToTrslipRequest request, NoteHistoryDto noteH, int startLineNo) {
        Long noteId = noteH.getNoteReceivableId();
        NoteMasterDto noteM = ctrNoteRToTrslipMapper.selectNoteMaster(noteId);
        String officeId = noteM.getOfficeId();
        String status = noteH.getNoteReceivableStatus();

        String crgAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "CRG"));
        String ctaxAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "CTAX"));
        String ltaxAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "LTAX"));
        String distAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "DIST"));
        String dnoteAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "DNOTE"));
        String noteAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "NOTE"));

        String pssnDept = "301010"; // Default
        NoteLookupDto lookupFin = ctrNoteRToTrslipMapper.selectLookupInfo(officeId, "FINANCE_DEPT", null, null);
        if (lookupFin != null) pssnDept = lookupFin.getLookupCode();
        
        NoteOrgDvsDto orgDvs = ctrNoteRToTrslipMapper.selectOrgDvsInfo(officeId, pssnDept);
        String orgId = orgDvs.getOrgId();
        String dvsId = orgDvs.getDvsId();

        String slipSrc = "T51";
        if ("할인".equals(status)) slipSrc = "T54";
        else if ("부도".equals(status)) {
            String preStatus = ctrNoteRToTrslipMapper.selectPreNoteStatus(noteId, noteH.getNoteHistoryNum());
            slipSrc = "보관".equals(preStatus) ? "T52" : "T53";
        }

        String hDescription = noteM.getNoteReceivableNumber();
        String custNo = noteM.getCustno();
        if (custNo != null) {
            String custName = ctrNoteRToTrslipMapper.selectCustName(custNo);
            if (custName != null) hDescription = custName + "-" + hDescription;
        }

        Map<String, Object> commonGl = new HashMap<>();
        commonGl.put("jobId", jobId);
        commonGl.put("userId", request.getUserId());
        commonGl.put("programId", request.getProgramId());
        commonGl.put("terminalId", request.getTerminalId());
        commonGl.put("hBltOfficeId", officeId);
        commonGl.put("hBltDeptAckSlp", "TR");
        commonGl.put("hBltDateAckSlp", noteH.getNoteHistoryDate());
        commonGl.put("hMakeDept", pssnDept);
        commonGl.put("hSlipType", "T");
        commonGl.put("hSlipSrc", slipSrc);
        commonGl.put("hOrgId", orgId);
        commonGl.put("dDvs", dvsId);
        commonGl.put("hKeyValue", noteH.getNoteHistoryId().toString());
        commonGl.put("hReference1", noteH.getNoteHistoryId().toString());
        commonGl.put("hCurrUnit", noteM.getCurrency());
        commonGl.put("hDescription", hDescription);

        int lineNo = startLineNo;

        BigDecimal noteAmt = noteH.getNoteReceivableAmount();
        BigDecimal elecChg = nvl(noteH.getElecCharge());
        BigDecimal lTaxAmt = nvl(noteH.getLocalTaxAmt());
        BigDecimal cTaxAmt = nvl(noteH.getCorpTax());
        BigDecimal discAmt = nvl(noteH.getDiscountAmount());

        // 차변 1: 결제계좌/할인계좌/부도어음
        BigDecimal mainDrAmt = noteAmt.subtract(elecChg).subtract(lTaxAmt).subtract(cTaxAmt);
        if ("할인".equals(status)) mainDrAmt = mainDrAmt.subtract(discAmt);

        String drAccCde = noteAccCde; // Default
        String payBank = noteH.getKeepingBank();
        String payAcct = noteH.getBankAcctNbr();

        if ("T51".equals(slipSrc) || "T53".equals(slipSrc)) {
            NoteLookupDto look = ctrNoteRToTrslipMapper.selectLookupInfo(officeId, "NOTE_DEPOSIT_ACCT_NBR", payAcct, payBank);
            if (look != null) {
                NoteLookupDto payLook = ctrNoteRToTrslipMapper.selectSingleLookup(officeId, "NOTE_PAY_ACCT_NBR");
                if (payLook != null) {
                    payAcct = payLook.getLookupCode();
                    payBank = payLook.getAttribute1();
                }
            }
            drAccCde = ("T53".equals(slipSrc)) ? dnoteAccCde : ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "NOTE_PAY_ACC"));
        } else if ("T54".equals(slipSrc)) {
            drAccCde = ctrNoteRToTrslipMapper.selectAutoAccCode(createAccCodeMap(officeId, "TR", "NOTE_R", "DIST_BANK"));
            payBank = noteH.getDiscountBank();
            payAcct = noteH.getAttribute1(); // distAcctNbr
        } else if ("T52".equals(slipSrc)) {
            drAccCde = dnoteAccCde;
        }

        Map<String, Object> line1 = new HashMap<>(commonGl);
        line1.put("dGlDate", noteH.getNoteHistoryDate());
        line1.put("dDrCrType", "D");
        line1.put("dLineNumber", lineNo++);
        line1.put("dAmount", mainDrAmt);
        line1.put("dAmountFr", mainDrAmt);
        line1.put("dAccountCode", drAccCde);
        setAccMgmtOption(line1, officeId, drAccCde, noteM, noteH, payBank, payAcct);
        ctrNoteRToTrslipMapper.insertGlInterface(line1);

        // 수수료, 세금, 할인료 라인들...
        if (elecChg.compareTo(BigDecimal.ZERO) != 0) {
            Map<String, Object> l = new HashMap<>(commonGl);
            l.put("dGlDate", noteH.getNoteHistoryDate());
            l.put("dDrCrType", "D");
            l.put("dLineNumber", lineNo++);
            l.put("dAmount", elecChg);
            l.put("dAmountFr", elecChg);
            l.put("dAccountCode", crgAccCde);
            setAccMgmtOption(l, officeId, crgAccCde, noteM, noteH, null, null);
            ctrNoteRToTrslipMapper.insertGlInterface(l);

            if ("T54".equals(slipSrc) && payBank != null && !payBank.equals(noteH.getDiscountBank())) {
                Map<String, Object> cr = new HashMap<>(commonGl);
                cr.put("dGlDate", noteH.getNoteHistoryDate());
                cr.put("dDrCrType", "C");
                cr.put("dLineNumber", lineNo++);
                cr.put("dAmount", elecChg);
                cr.put("dAmountFr", elecChg);
                cr.put("dAccountCode", noteAccCde);
                setAccMgmtOption(cr, officeId, noteAccCde, noteM, noteH, noteH.getKeepingBank(), noteH.getBankAcctNbr());
                ctrNoteRToTrslipMapper.insertGlInterface(cr);
            }
        }

        if (lTaxAmt.compareTo(BigDecimal.ZERO) != 0) {
            Map<String, Object> l = new HashMap<>(commonGl);
            l.put("dGlDate", noteH.getNoteHistoryDate());
            l.put("dDrCrType", "D");
            l.put("dLineNumber", lineNo++);
            l.put("dAmount", lTaxAmt);
            l.put("dAmountFr", lTaxAmt);
            l.put("dAccountCode", ctaxAccCde);
            setAccMgmtOption(l, officeId, ctaxAccCde, noteM, noteH, null, null);
            ctrNoteRToTrslipMapper.insertGlInterface(l);
        }

        if (cTaxAmt.compareTo(BigDecimal.ZERO) != 0) {
            Map<String, Object> l = new HashMap<>(commonGl);
            l.put("dGlDate", noteH.getNoteHistoryDate());
            l.put("dDrCrType", "D");
            l.put("dLineNumber", lineNo++);
            l.put("dAmount", cTaxAmt);
            l.put("dAmountFr", cTaxAmt);
            l.put("dAccountCode", ltaxAccCde);
            setAccMgmtOption(l, officeId, ltaxAccCde, noteM, noteH, null, null);
            ctrNoteRToTrslipMapper.insertGlInterface(l);
        }

        if (discAmt.compareTo(BigDecimal.ZERO) != 0) {
            Map<String, Object> l = new HashMap<>(commonGl);
            l.put("dGlDate", noteH.getNoteHistoryDate());
            l.put("dDrCrType", "D");
            l.put("dLineNumber", lineNo++);
            l.put("dAmount", discAmt);
            l.put("dAmountFr", discAmt);
            l.put("dAccountCode", distAccCde);
            setAccMgmtOption(l, officeId, distAccCde, noteM, noteH, null, null);
            ctrNoteRToTrslipMapper.insertGlInterface(l);
        }

        // 대변: Basic Upload 여부에 따른 처리
        if ("Y".equals(noteM.getBasicUpload())) {
            Map<String, Object> cr = new HashMap<>(commonGl);
            cr.put("dGlDate", noteH.getNoteHistoryDate());
            cr.put("dDrCrType", "C");
            cr.put("dLineNumber", lineNo++);
            cr.put("dAmount", noteAmt);
            cr.put("dAmountFr", noteAmt);
            cr.put("dAccountCode", noteAccCde);
            setAccMgmtOption(cr, officeId, noteAccCde, noteM, noteH, null, null);
            ctrNoteRToTrslipMapper.insertGlInterface(cr);
        } else {
            List<NoteReceiptDto> receipts = ctrNoteRToTrslipMapper.selectReceipts(officeId, noteM.getNoteReceivableNumber());
            for (NoteReceiptDto r : receipts) {
                Map<String, Object> cr = new HashMap<>(commonGl);
                cr.put("dGlDate", noteH.getNoteHistoryDate());
                cr.put("dDrCrType", "C");
                cr.put("dLineNumber", lineNo++);
                cr.put("dAmount", r.getReceiptAmtKr());
                cr.put("dAmountFr", r.getReceiptAmt());
                
                String crAccCode = r.getAccCodeDr();
                if ("T53".equals(slipSrc)) {
                    crAccCode = ctrNoteRToTrslipMapper.selectBankAccCode(noteH.getBankAcctNbr());
                }
                
                cr.put("dAccountCode", crAccCode);
                setAccMgmtOption(cr, officeId, crAccCode, noteM, noteH, null, null);
                ctrNoteRToTrslipMapper.insertGlInterface(cr);
            }
        }
        
        return lineNo;
    }

    private void deleteGlSlip(Long slpHeaderId) {
        if (slpHeaderId == null) return;
        GlInterfaceDeleteRequest delReq = new GlInterfaceDeleteRequest();
        delReq.setSlpHeaderId(slpHeaderId);
        delReq.setCommit("Y");
        GlInterfaceResultResponse res = glInterfaceService.deleteGlJournal(delReq);
        if (!"S".equals(res.getPResult())) throw new RuntimeException("전표 삭제 실패: " + res.getPErrbuff());
    }

    private void setAccMgmtOption(Map<String, Object> glIf, String officeId, String accCode, NoteMasterDto noteM, NoteHistoryDto noteH, String payBank, String payAcct) {
        AccMgmtOptionDto opt = ctrNoteRToTrslipMapper.selectAccMgmtOption(officeId, accCode);
        if (opt == null) return;

        if (!"2".equals(opt.getMgmt1Opt())) {
            if ("01".equals(opt.getMgmt1Type())) glIf.put("dAccMgmtNbr1", (payBank != null) ? payBank : (noteH != null ? noteH.getKeepingBank() : ""));
            else if ("03".equals(opt.getMgmt1Type())) glIf.put("dAccMgmtNbr1", noteM.getCustno());
            glIf.put("dAccMgmtNbr1Type", opt.getMgmt1Type());
        }
        if (!"2".equals(opt.getMgmt2Opt())) {
            if ("06".equals(opt.getMgmt2Type())) glIf.put("dAccMgmtNbr2", (payAcct != null) ? payAcct : (noteH != null ? noteH.getBankAcctNbr() : ""));
            else if ("16".equals(opt.getMgmt2Type()) || "03".equals(opt.getMgmt2Type())) glIf.put("dAccMgmtNbr2", noteM.getNoteReceivableNumber());
            glIf.put("dAccMgmtNbr2Type", opt.getMgmt2Type());
        }
        glIf.put("dAccMgmtNbr3", noteM.getCustno());
        if ("1".equals(opt.getOccurOpt())) glIf.put("dOccurDate", noteM.getIssueDate());
        if ("1".equals(opt.getMaturOpt())) glIf.put("dMaturDate", noteM.getMatureDate());
    }

    private Map<String, Object> createAccCodeMap(String officeId, String appl, String lookType, String lookCode) {
        Map<String, Object> map = new HashMap<>();
        map.put("officeId", officeId);
        map.put("applName", appl);
        map.put("acctType", lookType);
        map.put("glItem", lookCode);
        map.put("glClass", "*DEFAULT");
        return map;
    }

    private BigDecimal nvl(BigDecimal val) {
        return val == null ? BigDecimal.ZERO : val;
    }
}
