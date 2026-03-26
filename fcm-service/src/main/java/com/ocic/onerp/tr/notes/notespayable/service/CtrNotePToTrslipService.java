/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CtrNotePToTrslipService.java (fcm-service)
 * 설명        : 지급어음 전표처리 서비스
 * 변경이력    :
 * - 2026.03.24 : LeeSangChan (최초 작성)
 * - 2026.03.24 : LeeSangChan (Map을 DTO로 리팩토링 및 CamelCase 준수)
 */
package com.ocic.onerp.tr.notes.notespayable.service;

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
import com.ocic.onerp.tr.notes.notespayable.dto.*;
import com.ocic.onerp.tr.notes.notesreceivable.dto.AccMgmtOptionDto;
import com.ocic.onerp.tr.notes.notespayable.mapper.CtrNotePToTrslipMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 구프로시저명 : CTR_NOTE_P_TO_TRSLIP (지급어음 전표 생성 및 취소)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class CtrNotePToTrslipService {

    private final CtrNotePToTrslipMapper noteMapper;
    private final GlInterfaceService glIfService;

    /**
     * 지급어음 전표 생성 (CTR_NOTE_P_TO_TRSLIP.P_CRT_TRSLIP 대응)
     * 
     * @param request 전표 생성 파라미터
     * @return 전표 생성 결과 (결과코드, 에러메시지, 전표헤더ID 포함)
     */
    @Transactional
    public CtrNotePToTrslipRequest createNoteTrSlip(CtrNotePToTrslipRequest request) {
        log.info("지급어음 전표 생성 시작: NotePayableId={}", request.getNotePayableId());

        try {
            // 1. 기초 정보 수집 (P_CRT_TRSLIP 68-91라인 대응)
            NotePayableDto noteM = noteMapper.selectNoteMaster(request.getNotePayableId());
            if (noteM == null) {
                throw new RuntimeException("지급어음 정보를 찾을 수 없습니다: " + request.getNotePayableId());
            }

            String officeId = noteM.getOfficeId();
            
            // Payment 정보 수집
            PaymentDto payment = null;
            if ("N".equals(noteM.getBasicUpload())) {
                payment = noteMapper.selectPayment(noteM.getPaymentId());
            }

            // 은행 정보 수집 (CMBANK)
            CmbankDto cmbank = noteMapper.selectCmbank(
                officeId, 
                noteM.getClearingBank(), 
                noteM.getAttribute1() != null ? noteM.getAttribute1() : " "
            );
            if (cmbank == null) {
                log.warn("지급은행 정보를 찾을 수 없습니다: OfficeId={}, BankCode={}, AccNbr={}", officeId, noteM.getClearingBank(), noteM.getAttribute1());
            }

            // 부서 및 조직 정보 수집
            String pssnDept = noteMapper.selectTrLookup(officeId, "FINANCE_DEPT");
            String orgId = noteMapper.selectOrgCde(officeId, pssnDept);

            // 2. Job ID 및 전표 헤더 세팅 (93-131라인 대응)
            Long jobIdSeq = noteMapper.selectNextJobId();
            String jobId = "TR" + String.format("%09d", jobIdSeq);

            // 구 전표 삭제 (119-131라인 대응)
            Long oldTransId = noteM.getTransId();
            if (oldTransId != null) {
                deleteGlSlip(oldTransId);
            }

            // 3. 분개 데이터 준비 (GL_INTERFACE 적재용)
            // 공통 헤더 맵
            Map<String, Object> commonGl = new HashMap<>();
            commonGl.put("jobId", jobId);
            commonGl.put("userId", request.getUserId());
            commonGl.put("programId", request.getProgramId());
            commonGl.put("terminalId", request.getTerminalId());
            commonGl.put("hBltOfficeId", officeId);
            commonGl.put("hBltDeptAckSlp", "MSD");
            commonGl.put("hBltDateAckSlp", noteM.getValueDate());
            commonGl.put("hMakeDept", pssnDept);
            commonGl.put("hSlipType", "T");
            commonGl.put("hSlipSrc", "T57");
            commonGl.put("hOrgId", orgId);
            commonGl.put("hSourceTable", "CTR_NOTE_PAYABLE");
            commonGl.put("hKeyValue", request.getNotePayableId().toString());
            commonGl.put("hReference1", request.getNotePayableId().toString());
            commonGl.put("hCurrUnit", "KRW");
            commonGl.put("hDescription", noteM.getRemark());

            // [Line 1: 차변] (134-201라인 대응)
            Map<String, Object> lineDr = new HashMap<>(commonGl);
            lineDr.put("dGlDate", noteM.getValueDate());
            lineDr.put("dDrCrType", "D");
            lineDr.put("dLineNumber", 1);
            lineDr.put("dAmount", noteM.getIssueAmount());
            lineDr.put("dAmountFr", noteM.getIssueAmount());
            lineDr.put("dCurr", "KRW");
            lineDr.put("dExchgRate", new BigDecimal("1"));
            lineDr.put("dExRateType", "User");
            lineDr.put("dPssnDept", noteM.getDvs());
            lineDr.put("dDvs", noteM.getDvs());
            lineDr.put("dOrgId", noteM.getOrgId());
            lineDr.put("dFromSource", "ACCT.CTR_NOTE_PAYABLE");
            lineDr.put("dSourceId", request.getNotePayableId());
            lineDr.put("dDescription", noteM.getNotePayableNumber() + "결제처리");
            
            // 계정 코드 선택
            String drAccCode = "Y".equals(noteM.getBasicUpload()) ? 
                              noteM.getAttribute10() : (payment != null ? payment.getAccCode() : null);
            lineDr.put("dAccountCode", drAccCode);
            
            // 관리 항목 세팅
            setAccMgmtOption(lineDr, officeId, drAccCode, noteM, "D");
            
            noteMapper.insertGlInterface(lineDr);

            // [Line 2: 대변] (205-273라인 대응)
            Map<String, Object> lineCr = new HashMap<>(commonGl);
            lineCr.put("dGlDate", noteM.getValueDate());
            lineCr.put("dDrCrType", "C");
            lineCr.put("dLineNumber", 2);
            lineCr.put("dAmount", noteM.getIssueAmount());
            lineCr.put("dAmountFr", noteM.getIssueAmount());
            lineCr.put("dCurr", "KRW");
            lineCr.put("dExchgRate", new BigDecimal("1"));
            lineCr.put("dExRateType", "User");
            lineCr.put("dPssnDept", noteM.getDvs());
            lineCr.put("dDvs", noteM.getDvs());
            lineCr.put("dOrgId", noteM.getOrgId());
            lineCr.put("dFromSource", "ACCT.CTR_NOTE_PAYABLE");
            lineCr.put("dSourceId", request.getNotePayableId());
            lineCr.put("dDescription", noteM.getRemark());

            // 계정 코드 선택 (CMBANK의 계정 코드)
            String crAccCode = (cmbank != null) ? cmbank.getAccCode() : null;
            lineCr.put("dAccountCode", crAccCode);

            // 관리 항목 세팅
            setAccMgmtOption(lineCr, officeId, crAccCode, noteM, "C");

            noteMapper.insertGlInterface(lineCr);

            // 4. GlInterfaceService 연동
            log.info("GL 인터페이스 임포트 호출: jobId={}", jobId);
            GlInterfaceImportRequest importReq = new GlInterfaceImportRequest();
            importReq.setJobId(jobId);
            importReq.setDelIfTable("N");
            importReq.setCommit("N");

            GlInterfaceResultResponse result = glIfService.importGlInterface(importReq);

            // 5. 후처리
            if ("S".equals(result.getPResult())) {
                noteMapper.updateNoteTransId(request.getNotePayableId(), result.getSlpHeaderId());
                request.setPSlpHeaderId(result.getSlpHeaderId());
                request.setSlpHeaderId(result.getSlpHeaderId());
                request.setPAccSlpId(result.getSlpHeaderId());
                request.setPResult("OK");
            } else {
                request.setPResult("E");
                request.setPErrbuff(result.getPErrbuff());
                request.setPAccSlpId(-1L);
            }

        } catch (Exception e) {
            log.error("지급어음 전표 생성 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
            request.setPAccSlpId(-1L);
        }

        return request;
    }

    /**
     * 지급어음 전표 삭제 (CTR_NOTE_P_TO_TRSLIP.P_DEL_TRSLIP 대응)
     */
    @Transactional
    public CtrNotePToTrslipRequest deleteNoteTrSlip(CtrNotePToTrslipRequest request) {
        log.info("지급어음 전표 삭제 시작: SlpHeaderId={}", request.getSlpHeaderId());

        try {
            Long slpHeaderId = request.getSlpHeaderId();
            if (slpHeaderId == null) {
                throw new RuntimeException("삭제할 전표헤더 ID가 없습니다.");
            }

            deleteGlSlip(slpHeaderId);
            noteMapper.resetNoteTransId(slpHeaderId);
            request.setPResult("OK");
        } catch (Exception e) {
            log.error("지급어음 전표 삭제 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }

        return request;
    }

    /**
     * 지급어음 일괄 전표 생성 (CTR_NOTE_P_TO_TRSLIP.P_CRT_SLIP_BATCH 대응)
     */
    @Transactional
    public CtrNotePToTrslipRequest createNoteBatchTrSlip(CtrNotePToTrslipRequest request) {
        log.info("지급어음 배치 전표 생성 시작: BatchId={}", request.getBatchId());

        try {
            Long batchId = request.getBatchId();
            if (batchId == null) {
                throw new RuntimeException("배치 ID가 없습니다.");
            }

            List<NotePayableDto> noteList = noteMapper.selectNoteBatch(batchId);
            if (noteList == null || noteList.isEmpty()) {
                throw new RuntimeException("배치 대상 데이터가 없습니다: " + batchId);
            }

            Long jobIdSeq = noteMapper.selectNextJobId();
            String jobId = "TR" + String.format("%09d", jobIdSeq);
            int lineNo = 1;

            for (NotePayableDto noteM : noteList) {
                Long oldTransId = noteM.getTransId();
                if (oldTransId != null) {
                    deleteGlSlip(oldTransId);
                }
                lineNo = processJournalLines(jobId, request, noteM, lineNo);
            }

            GlInterfaceImportRequest importReq = new GlInterfaceImportRequest();
            importReq.setJobId(jobId);
            importReq.setDelIfTable("N");
            importReq.setCommit("N");

            GlInterfaceResultResponse result = glIfService.importGlInterface(importReq);

            if ("S".equals(result.getPResult())) {
                noteMapper.updateNoteBatchTransId(batchId, result.getSlpHeaderId());
                request.setPSlpHeaderId(result.getSlpHeaderId());
                request.setSlpHeaderId(result.getSlpHeaderId());
                request.setPResult("OK");
            } else {
                request.setPResult("E");
                request.setPErrbuff(result.getPErrbuff());
            }

        } catch (Exception e) {
            log.error("지급어음 배치 전표 생성 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }

        return request;
    }

    private int processJournalLines(String jobId, CtrNotePToTrslipRequest request, NotePayableDto noteM, int startLineNo) {
        String officeId = noteM.getOfficeId();
        String pssnDept = noteMapper.selectTrLookup(officeId, "FINANCE_DEPT");
        String orgId = noteMapper.selectOrgCde(officeId, pssnDept);

        // 공통 정보
        Map<String, Object> commonGl = new HashMap<>();
        commonGl.put("jobId", jobId);
        commonGl.put("userId", request.getUserId());
        commonGl.put("programId", request.getProgramId());
        commonGl.put("terminalId", request.getTerminalId());
        commonGl.put("hBltOfficeId", officeId);
        commonGl.put("hBltDeptAckSlp", "MSD");
        commonGl.put("hBltDateAckSlp", noteM.getValueDate());
        commonGl.put("hMakeDept", pssnDept);
        commonGl.put("hSlipType", "T");
        commonGl.put("hSlipSrc", "T57");
        commonGl.put("hOrgId", orgId);
        commonGl.put("hSourceTable", "CTR_NOTE_PAYABLE");
        commonGl.put("hKeyValue", noteM.getNotePayableId().toString());
        commonGl.put("hReference1", noteM.getNotePayableId().toString());
        commonGl.put("hCurrUnit", "KRW");
        commonGl.put("hDescription", noteM.getRemark());

        int lineNo = startLineNo;

        PaymentDto payment = null;
        if ("N".equals(noteM.getBasicUpload())) {
            payment = noteMapper.selectPayment(noteM.getPaymentId());
        }
        CmbankDto cmbank = noteMapper.selectCmbank(
            officeId, 
            noteM.getClearingBank(), 
            noteM.getAttribute1() != null ? noteM.getAttribute1() : " "
        );

        // [Line: 차변]
        Map<String, Object> lineDr = new HashMap<>(commonGl);
        lineDr.put("dGlDate", noteM.getValueDate());
        lineDr.put("dDrCrType", "D");
        lineDr.put("dLineNumber", lineNo++);
        lineDr.put("dAmount", noteM.getIssueAmount());
        lineDr.put("dAmountFr", noteM.getIssueAmount());
        lineDr.put("dCurr", "KRW");
        lineDr.put("dExchgRate", new BigDecimal("1"));
        lineDr.put("dExRateType", "User");
        lineDr.put("dPssnDept", noteM.getDvs());
        lineDr.put("dDvs", noteM.getDvs());
        lineDr.put("dOrgId", noteM.getOrgId());
        lineDr.put("dFromSource", "ACCT.CTR_NOTE_PAYABLE");
        lineDr.put("dSourceId", noteM.getNotePayableId());
        lineDr.put("dDescription", noteM.getNotePayableNumber() + "결제처리");
        
        String drAccCode = "Y".equals(noteM.getBasicUpload()) ? 
                          noteM.getAttribute10() : (payment != null ? payment.getAccCode() : null);
        lineDr.put("dAccountCode", drAccCode);
        setAccMgmtOption(lineDr, officeId, drAccCode, noteM, "D");
        noteMapper.insertGlInterface(lineDr);

        // [Line: 대변]
        Map<String, Object> lineCr = new HashMap<>(commonGl);
        lineCr.put("dGlDate", noteM.getValueDate());
        lineCr.put("dDrCrType", "C");
        lineCr.put("dLineNumber", lineNo++);
        lineCr.put("dAmount", noteM.getIssueAmount());
        lineCr.put("dAmountFr", noteM.getIssueAmount());
        lineCr.put("dCurr", "KRW");
        lineCr.put("dExchgRate", new BigDecimal("1"));
        lineCr.put("dExRateType", "User");
        lineCr.put("dPssnDept", noteM.getDvs());
        lineCr.put("dDvs", noteM.getDvs());
        lineCr.put("dOrgId", noteM.getOrgId());
        lineCr.put("dFromSource", "ACCT.CTR_NOTE_PAYABLE");
        lineCr.put("dSourceId", noteM.getNotePayableId());
        lineCr.put("dDescription", noteM.getRemark());

        String crAccCode = (cmbank != null) ? cmbank.getAccCode() : null;
        lineCr.put("dAccountCode", crAccCode);
        setAccMgmtOption(lineCr, officeId, crAccCode, noteM, "C");
        noteMapper.insertGlInterface(lineCr);

        return lineNo;
    }

    @Transactional
    public CtrNotePToTrslipRequest deleteNoteBatchTrSlip(CtrNotePToTrslipRequest request) {
        log.info("지급어음 배치 전표 삭제 시작: SlpHeaderId={}", request.getSlpHeaderId());

        try {
            Long slpHeaderId = request.getSlpHeaderId();
            if (slpHeaderId == null) {
                throw new RuntimeException("삭제할 전표헤더 ID가 없습니다.");
            }

            deleteGlSlip(slpHeaderId);
            noteMapper.resetNoteBatchTransId(slpHeaderId);
            request.setPResult("OK");
        } catch (Exception e) {
            log.error("지급어음 배치 전표 삭제 중 오류 발생: ", e);
            request.setPResult("E");
            request.setPErrbuff(e.getMessage());
        }

        return request;
    }

    private void deleteGlSlip(Long slpHeaderId) {
        GlInterfaceDeleteRequest delReq = new GlInterfaceDeleteRequest();
        delReq.setSlpHeaderId(slpHeaderId);
        delReq.setCommit("Y");
        
        GlInterfaceResultResponse res = glIfService.deleteGlJournal(delReq);
        if (!"S".equals(res.getPResult())) {
            throw new RuntimeException("기존 전표 삭제 실패: " + res.getPErrbuff());
        }
    }

    private void setAccMgmtOption(Map<String, Object> glIf, String officeId, String accCode, NotePayableDto noteM, String type) {
        if (accCode == null) return;
        
        AccMgmtOptionDto opt = noteMapper.selectAccMgmtOption(officeId, accCode);
        if (opt == null) return;

        glIf.put("dAccMgmtNbr1Type", opt.getMgmt1Type());
        glIf.put("dAccMgmtNbr2Type", opt.getMgmt2Type());
        glIf.put("dAccMgmtNbr3", noteM.getCustno());

        if ("D".equals(type)) {
            if (!"2".equals(opt.getMgmt1Opt())) {
                if ("03".equals(opt.getMgmt1Type())) glIf.put("dAccMgmtNbr1", noteM.getCustno());
            }
            if (!"2".equals(opt.getMgmt2Opt())) {
                if ("16".equals(opt.getMgmt2Type())) glIf.put("dAccMgmtNbr2", noteM.getNotePayableNumber());
            }
        } else {
            if ("01".equals(opt.getMgmt1Type())) {
                glIf.put("dAccMgmtNbr1", noteM.getClearingBank());
            } else if ("03".equals(opt.getMgmt1Type())) {
                glIf.put("dAccMgmtNbr1", noteM.getCustno());
            }

            if ("06".equals(opt.getMgmt2Type())) {
                glIf.put("dAccMgmtNbr2", noteM.getAttribute1());
            } else if ("16".equals(opt.getMgmt2Type())) {
                glIf.put("dAccMgmtNbr2", noteM.getNotePayableNumber());
            } else {
                glIf.put("dAccMgmtNbr2", "");
            }
        }
    }
}
