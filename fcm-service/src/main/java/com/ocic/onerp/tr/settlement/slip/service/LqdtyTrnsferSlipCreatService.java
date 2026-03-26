package com.ocic.onerp.tr.settlement.slip.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCancelRequest;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatAdjSaveRequest;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatSaveRequest;
import com.ocic.onerp.tr.settlement.slip.dto.request.LqdtyTrnsferSlipCreatSrchRequest;
import com.ocic.onerp.tr.settlement.slip.dto.response.LqdtyTrnsferSlipCancelListResponse;
import com.ocic.onerp.tr.settlement.slip.dto.response.LqdtyTrnsferSlipCreatListResponse;
import com.ocic.onerp.tr.settlement.slip.mapper.LqdtyTrnsferSlipCreatMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceDeleteRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LqdtyTrnsferSlipCreatService.java (fcm-service)
 * 설명        : 유동성대체전표 입력 서비스
 * 변경이력    :
 * - 2026.03.11 : LeeSangChan (최초 작성)
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class LqdtyTrnsferSlipCreatService {

    private final LqdtyTrnsferSlipCreatMapper lqdtyTrnsferSlipCreatMapper;
    private final PTreasuryTrslipPkgService pTreasuryTrslipPkgService;
    private final GlInterfaceService glInterfaceService;

    /**
     * 유동성대체전표 목록 조회 (전표생성/전표취소)
     */
    public Map<String, Object> selectLqdtyTrnsferSlipCreatList(LqdtyTrnsferSlipCreatSrchRequest request) {
        Map<String, Object> result = new HashMap<>();
        
        if ("Y".equals(request.getAsTgt())) {
            List<LqdtyTrnsferSlipCreatListResponse> list = lqdtyTrnsferSlipCreatMapper.selectLqdtyTrnsferSlipCreatList(request);
            result.put("list", list);
        } else {
            List<LqdtyTrnsferSlipCancelListResponse> list = lqdtyTrnsferSlipCreatMapper.selectLqdtyTrnsferSlipCancelList(request);
            result.put("list", list);
        }
        
        return result;
    }

    /**
     * 조정 내역 등록 및 유동성대체전표 생성
     */
    @Transactional
    public void createLqdtyTrnsferSlip(LqdtyTrnsferSlipCreatSaveRequest request) {
        
        // 1. 해당 일자 전표 생성 여부 체크 (프론트에서도 할 수 있지만 백엔드에서도 검증)
        LqdtyTrnsferSlipCreatSrchRequest checkReq = new LqdtyTrnsferSlipCreatSrchRequest();
        checkReq.setAsDate(request.getAsYyyymm());
        // note: 프론트에서 넘어온 asType에 맞춰 체크해야 하나, 보통 루프 돌기 전 단일건 검증용임.
        if (!request.getAdjList().isEmpty()) {
            checkReq.setAsType(request.getAdjList().get(0).getAsType());
            int existCnt = lqdtyTrnsferSlipCreatMapper.selectSlipCreatAt(checkReq);
            if (existCnt > 0) {
                throw new OnerpBizException("해당 날짜에 생성된 전표가 존재합니다.");
            }
        } else {
            throw new OnerpBizException("선택된 데이터가 없습니다.");
        }

        // 2. Batch ID 생성
        long batchId = lqdtyTrnsferSlipCreatMapper.selectBatchId();

        // 3. CTR_ADJUSTMENT 등록 (루프)
        for (LqdtyTrnsferSlipCreatAdjSaveRequest adj : request.getAdjList()) {
            adj.setAsBatchId(batchId);
            adj.setAsUserId(request.getAsUserId());
            
            // 조정 ID 채번
            long adjustmentId = lqdtyTrnsferSlipCreatMapper.selectAdjId();
            adj.setAdjustmentId(adjustmentId);
            
            // 스케줄 및 마스터 정보 조회
            Map<String, Object> loanInfo = lqdtyTrnsferSlipCreatMapper.selectLoanInfoForAdj(adj.getAsScheduleId());
            if (loanInfo == null) {
                throw new OnerpBizException("스케줄 정보가 존재하지 않습니다. (Schedule ID: " + adj.getAsScheduleId() + ")");
            }
            
            String loanMasterNumber = (String) loanInfo.get("loanMasterNumber");
            String loanName = (String) loanInfo.get("loanName");
            String bankCode = (String) loanInfo.get("bankCode");
            Long masterId = loanInfo.get("masterId") != null ? ((Number) loanInfo.get("masterId")).longValue() : 0L;
            Double interestRate = loanInfo.get("interestRate") != null ? ((Number) loanInfo.get("interestRate")).doubleValue() : 0.0;
            java.util.Date endDate = (java.util.Date) loanInfo.get("endDate");
            String curr = (String) loanInfo.get("curr");
            Double exRate = loanInfo.get("exRate") != null ? ((Number) loanInfo.get("exRate")).doubleValue() : 1.0;
            String custNo = (String) loanInfo.get("custNo");
            
            adj.setLoanMasterNumber(loanMasterNumber);
            adj.setLoanName(loanName);
            adj.setBankCode(bankCode);
            adj.setMasterId(masterId);
            adj.setInterestRate(interestRate);
            adj.setEndDate(endDate);
            adj.setCurr(curr);
            adj.setCustNo(custNo);
            
            String type = adj.getAsType();
            String loanType = adj.getAsLoanType();
            String category = "";
            double amountEntered = 0.0;
            double amountAccounted = 0.0;
            
            double asAmountDebit = adj.getAsAmountDebit() != null ? adj.getAsAmountDebit() : 0.0;
            double asAmountDebitKrw = adj.getAsAmountDebitKrw() != null ? adj.getAsAmountDebitKrw() : 0.0;
            
            if ("K".equals(type) && "A".equals(loanType)) {
                category = "차입금";
                exRate = 1.0;
                amountEntered = asAmountDebit;
                amountAccounted = asAmountDebitKrw;
            } else if ("U".equals(type) && "A".equals(loanType)) {
                category = "외화차입금";
                amountEntered = asAmountDebit;
                amountAccounted = asAmountDebit * exRate;
            } else if ("K".equals(type) && "B".equals(loanType)) {
                category = "회사채";
                exRate = 1.0;
                amountEntered = asAmountDebit;
                amountAccounted = asAmountDebitKrw;
            } else if ("U".equals(type) && "B".equals(loanType)) {
                category = "외화회사채";
                amountEntered = asAmountDebit;
                amountAccounted = asAmountDebit * exRate;
            }
            
            adj.setExRate(exRate);
            adj.setCategory(category);
            adj.setAmountEntered(amountEntered);
            adj.setAmountAccounted(amountAccounted);
            
            lqdtyTrnsferSlipCreatMapper.createAdj(adj);
        }

        // 4. 프로시저 호출 대체: 자바 서비스 (PTreasuryTrslipPkgService) 호출을 통한 전표 생성
        pTreasuryTrslipPkgService.loanCreateFloatingBatch(
            request.getAsOfficeId(),
            String.valueOf(batchId),
            request.getAsYyyymm(),
            request.getAsUserId(),
            request.getAdjList()
        );
    }

    /**
     * 유동성대체전표 삭제 (전표 취소)
     */
    @Transactional
    public void cancelLqdtyTrnsferSlip(LqdtyTrnsferSlipCancelRequest request) {
        if (request.getAsAccSlpIdList() == null || request.getAsAccSlpIdList().isEmpty()) {
            throw new OnerpBizException("취소할 전표 데이터가 없습니다.");
        }

        for (Long slpHeaderId : request.getAsAccSlpIdList()) {
            // GL 전표 삭제 서비스 호출 (gl_interface_PKG.DELETE_GL_JOURNAL 대체)
            GlInterfaceDeleteRequest delReq = GlInterfaceDeleteRequest.builder()
                    .slpHeaderId(slpHeaderId)
                    .commit("Y")
                    .build();
            
            GlInterfaceResultResponse delResp = glInterfaceService.deleteGlJournal(delReq);
            
            if (!"S".equals(delResp.getPResult())) {
                throw new OnerpBizException(delResp.getPErrbuff());
            }
            
            // 조정 내역 삭제 (LOAN_DELETE_FLOATING_BATCH 프로시저의 Adjustment 삭제 로직 대체)
            lqdtyTrnsferSlipCreatMapper.deleteAdjBySlpHeaderId(slpHeaderId);
        }
    }

    /**
     * Reverse 하지 않은 유동성대체 전표내역(Adj) 삭제
     */
    @Transactional
    public void deleteAdj(LqdtyTrnsferSlipCreatSrchRequest request) {
        lqdtyTrnsferSlipCreatMapper.deleteAdj(request);
    }
}
