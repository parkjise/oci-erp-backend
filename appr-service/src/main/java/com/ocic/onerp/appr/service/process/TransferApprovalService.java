/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransferApprovalService.java
 * 설명        : TR/담보 승인 로직 (담보/투자계획/슬립 등)
 * 변경이력    :
 * - 2026.02.13 : AI Assistant (신규 작성)
 */
package com.ocic.onerp.appr.service.process;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ocic.onerp.appr.mapper.ApprovalProcessMapper;
import com.ocic.onerp.common.exception.OnerpBizException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * TR/담보 승인 서비스
 * - TR 담보 승인/반환
 * - TR 투자계획 승인
 * - TR 고객계좌 번호 변경
 * - TR 내용증명 승인
 * - L/C 협조전 승인
 * - TR 슬립 승인
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class TransferApprovalService {
    
    private final ApprovalProcessMapper approvalProcessMapper;
    
    /**
     * TR 담보 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.tr_collateral_appro()
     * 
     * @param docId 결재 문서 ID
     */
    public void trCollateralApprove(Long docId) {
        try {
            log.info("TR 담보 승인 시작: docId={}", docId);
            
            // 1. 담보 정보 조회
            List<Map<String, Object>> collaterals = 
                approvalProcessMapper.selectCollateralList(docId);
            
            if (collaterals == null || collaterals.isEmpty()) {
                log.warn("담보 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 각 담보별 이력 생성 및 상태 업데이트
            for (Map<String, Object> collateral : collaterals) {
                try {
                    // 이력 생성
                    approvalProcessMapper.insertCollateralHistory(collateral);
                    
                    // 담보 상태 업데이트 (보관)
                    collateral.put("status", "보관");
                    approvalProcessMapper.updateCollateralStatus(collateral);
                    
                } catch (Exception e) {
                    log.error("개별 담보 처리 오류: docId={}", docId, e);
                    // 개별 오류는 계속 진행
                }
            }
            
            log.info("TR 담보 승인 완료: docId={}, 건수={}", docId, collaterals.size());
            
        } catch (Exception e) {
            log.error("TR 담보 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("TR 담보 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * TR 담보 반환 처리
     * Oracle: P_ONERP_APPROVAL_PKG.tr_collateral_return()
     * 
     * @param docId 결재 문서 ID
     */
    public void trCollateralReturn(Long docId) {
        try {
            log.info("TR 담보 반환 시작: docId={}", docId);
            
            // 1. 반환 담보 정보 조회
            List<Map<String, Object>> collaterals = 
                approvalProcessMapper.selectCollateralReturnList(docId);
            
            if (collaterals == null || collaterals.isEmpty()) {
                log.warn("담보 반환 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 각 담보별 이력 생성 및 상태 업데이트
            for (Map<String, Object> collateral : collaterals) {
                try {
                    // 이력 생성
                    approvalProcessMapper.insertCollateralHistory(collateral);
                    
                    // 담보 상태 업데이트 (반환)
                    collateral.put("status", "반환");
                    approvalProcessMapper.updateCollateralReturnStatus(collateral);
                    
                } catch (Exception e) {
                    log.error("개별 담보 반환 오류: docId={}", docId, e);
                    // 개별 오류는 계속 진행
                }
            }
            
            log.info("TR 담보 반환 완료: docId={}, 건수={}", docId, collaterals.size());
            
        } catch (Exception e) {
            log.error("TR 담보 반환 오류: docId={}", docId, e);
            throw new OnerpBizException("TR 담보 반환 실패: " + e.getMessage());
        }
    }
    
    /**
     * TR 투자계획 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.tr_invest_plan()
     * 
     * @param docId 결재 문서 ID
     */
    public void trInvestPlan(Long docId) {
        try {
            log.info("TR 투자계획 승인 시작: docId={}", docId);
            
            // 투자계획 헤더/상세 테이블 승인 상태 업데이트
            Map<String, Object> param = new HashMap<>();
            param.put("docId", docId);
            param.put("attribute10", "Y");
            
            approvalProcessMapper.updateInvestPlanHeader(param);
            approvalProcessMapper.updateInvestPlanDetail(param);
            
            log.info("TR 투자계획 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("TR 투자계획 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("TR 투자계획 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * TR 고객계좌번호 변경 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.tr_cust_acct_nbr_chg()
     * 
     * @param docId 결재 문서 ID
     */
    public void trCustAcctNbrChg(Long docId) {
        try {
            log.info("TR 고객계좌 변경 승인 시작: docId={}", docId);
            
            // 1. 계좌 변경 요청 정보 조회
            Map<String, Object> acctChange = 
                approvalProcessMapper.selectCustomerAcctChange(docId);
            
            if (acctChange == null || acctChange.isEmpty()) {
                log.warn("계좌 변경 정보 없음: docId={}", docId);
                return;
            }
            
            String custNo = (String) acctChange.get("custno");
            
            // 2. 변경 승인 업데이트
            approvalProcessMapper.updateAcctChangeApproval(acctChange);
            
            // 3. 기존 계좌 default 해제
            approvalProcessMapper.updateDefaultAcctToN(custNo);
            
            // 4. 신규 계좌 입력
            approvalProcessMapper.insertNewCustomerAcct(acctChange);
            
            // 5. 변경 요청 삭제
            approvalProcessMapper.deleteAcctChangeRequest(docId);
            
            log.info("TR 고객계좌 변경 승인 완료: docId={}, 거래처: {}", docId, custNo);
            
        } catch (Exception e) {
            log.error("TR 고객계좌 변경 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("TR 고객계좌 변경 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * TR 내용증명 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.tr_note_payable()
     * 
     * @param docId 결재 문서 ID
     */
    public void trNotePayable(Long docId) {
        try {
            log.info("TR 내용증명 승인 시작: docId={}", docId);
            
            // 1. 내용증명 정보 조회
            Map<String, Object> noteInfo = 
                approvalProcessMapper.selectNotePayableInfo(docId);
            
            if (noteInfo == null || noteInfo.isEmpty()) {
                log.warn("내용증명 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 내용증명 승인 업데이트
            Map<String, Object> param = new HashMap<>();
            param.put("issueDate", noteInfo.get("issue_date"));
            param.put("approveYn", "Y");
            
            approvalProcessMapper.updateNotePayableApproval(param);
            
            log.info("TR 내용증명 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("TR 내용증명 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("TR 내용증명 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * L/C 협조전 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.lc_coop_approve()
     * L/C Amend인 경우 차수 변경
     * 
     * @param docId 결재 문서 ID
     */
    public void lcCoopApprove(Long docId) {
        try {
            log.info("L/C 협조전 승인 시작: docId={}", docId);
            
            // 1. L/C 협조전 정보 조회
            Map<String, Object> lcInfo = 
                approvalProcessMapper.selectLcCoopInfo(docId);
            
            if (lcInfo == null || lcInfo.isEmpty()) {
                log.warn("L/C 협조전 정보 없음: docId={}", docId);
                return;
            }
            
            String lcCoopType = (String) lcInfo.get("lc_coop_type");
            String officeId = (String) lcInfo.get("office_id");
            String lcNo = (String) lcInfo.get("lc_no");
            
            // 2. L/C Amend 인 경우 차수 업데이트
            if ("04".equals(lcCoopType)) {
                // 최대 차수 조회 및 +1
                Integer maxDegree = approvalProcessMapper.selectMaxAmendDegree(officeId, lcNo);
                
                Map<String, Object> param = new HashMap<>();
                param.put("poLcCoopId", lcInfo.get("po_lc_coop_id"));
                param.put("amendDegree", maxDegree != null ? maxDegree + 1 : 1);
                
                approvalProcessMapper.updateLcCoopAmendDegree(param);
            }
            
            log.info("L/C 협조전 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("L/C 협조전 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("L/C 협조전 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * TR 슬립 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.tr_slip_approve()
     * formId: 35(출금), 37(입금), 38(대체)
     * 
     * @param docId 결재 문서 ID
     */
    public void trSlipApprove(Long docId) {
        try {
            log.info("TR 슬립 승인 시작: docId={}", docId);
            
            // 슬립 헤더/상세 테이블 승인 상태 업데이트
            Map<String, Object> param = new HashMap<>();
            param.put("docId", docId);
            param.put("attribute10", "Y");
            
            approvalProcessMapper.updateTrSlipHeader(param);
            
            // 슬립 ID 조회 후 상세 업데이트
            Long slpHeaderId = approvalProcessMapper.selectSlpHeaderIdByDocId(docId);
            if (slpHeaderId != null) {
                param.put("slpHeaderId", slpHeaderId);
                approvalProcessMapper.updateTrSlipDetail(param);
            }
            
            log.info("TR 슬립 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("TR 슬립 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("TR 슬립 승인 실패: " + e.getMessage());
        }
    }
}
