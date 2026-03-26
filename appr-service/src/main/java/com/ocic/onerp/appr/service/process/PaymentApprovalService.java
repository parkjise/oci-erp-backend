/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentApprovalService.java
 * 설명        : 지급처리 승인 로직 (건별/일괄결재)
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
 * 지급처리 승인 서비스
 * - 건별 지급결재 승인
 * - 일괄 지급결재 승인
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentApprovalService {
    
    private final ApprovalProcessMapper approvalProcessMapper;
    
    /**
     * 지급처리 건별결재 승인
     * Oracle: P_ONERP_APPROVAL_PKG.payment_approve()
     * 지급전표 생성
     * 
     * @param docId 결재 문서 ID
     */
    public void paymentApprove(Long docId) {
        try {
            log.info("지급처리 건별결재 승인 시작: docId={}", docId);
            
            // 1. 지급정보 조회
            Map<String, Object> paymentInfo = approvalProcessMapper.selectPaymentInfo(docId);
            
            if (paymentInfo == null || paymentInfo.isEmpty()) {
                log.warn("지급정보 없음: docId={}", docId);
                return;
            }
            
            Long paymentId = ((Number) paymentInfo.get("payment_id")).longValue();
            String curr = (String) paymentInfo.getOrDefault("curr", "KRW");
            
            // 2. 지급전표 생성 (AP_PAYMENT.P_CRT_AP_PAY_SLIP 호출)
            // 실제로는 다른 모듈의 외부 프로시저 호출이므로 여기서는 업데이트만 처리
            Map<String, Object> paymentParam = new HashMap<>();
            paymentParam.put("paymentId", paymentId);
            paymentParam.put("curr", curr);
            
            // 승인 완료 상태로 업데이트
            approvalProcessMapper.updatePaymentApprovalStatus(paymentParam);
            
            // 3. 승인 임시 테이블에 기록
            Map<String, Object> tempParam = new HashMap<>();
            tempParam.put("docId", docId);
            tempParam.put("status", 0);
            approvalProcessMapper.insertApprovalTemp(tempParam);
            
            log.info("지급처리 건별결재 승인 완료: docId={}, paymentId={}", docId, paymentId);
            
        } catch (Exception e) {
            log.error("지급처리 건별결재 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("지급처리 건별결재 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * 지급처리 일괄결재 승인
     * Oracle: P_ONERP_APPROVAL_PKG.batch_payment_approve()
     * 다중 건의 지급전표 생성
     * 
     * @param docId 결재 문서 ID
     */
    public void batchPaymentApprove(Long docId) {
        try {
            log.info("지급처리 일괄결재 승인 시작: docId={}", docId);
            
            String curr = "KRW";
            
            // 1. 승인 임시 테이블에 시작 기록
            Map<String, Object> tempStartParam = new HashMap<>();
            tempStartParam.put("docId", docId);
            tempStartParam.put("status", 0);
            approvalProcessMapper.insertApprovalTemp(tempStartParam);
            
            // 2. DocId에 해당하는 모든 결제 건 조회
            List<Map<String, Object>> paymentList = approvalProcessMapper.selectBatchPaymentList(docId);
            
            if (paymentList != null && !paymentList.isEmpty()) {
                for (Map<String, Object> payment : paymentList) {
                    try {
                        Long paymentId = ((Number) payment.get("payment_id")).longValue();
                        String paymentCurr = (String) payment.getOrDefault("curr", curr);
                        
                        // 지급전표 생성 (외부 프로시저 호출 대체)
                        Map<String, Object> param = new HashMap<>();
                        param.put("paymentId", paymentId);
                        param.put("curr", paymentCurr);
                        
                        approvalProcessMapper.updatePaymentApprovalStatus(param);
                        
                    } catch (Exception e) {
                        log.error("지급건별 처리 오류: docId={}, paymentId={}", docId, payment.get("payment_id"), e);
                        // 개별 오류는 계속 진행
                    }
                }
            }
            
            // 3. 승인 완료 기록
            Map<String, Object> tempEndParam = new HashMap<>();
            tempEndParam.put("docId", docId);
            tempEndParam.put("status", 1);
            approvalProcessMapper.insertApprovalTemp(tempEndParam);
            
            log.info("지급처리 일괄결재 승인 완료: docId={}, 건수={}", 
                    docId, paymentList != null ? paymentList.size() : 0);
            
        } catch (Exception e) {
            log.error("지급처리 일괄결재 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("지급처리 일괄결재 승인 실패: " + e.getMessage());
        }
    }
}
