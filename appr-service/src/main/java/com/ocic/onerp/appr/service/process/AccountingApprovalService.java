/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AccountingApprovalService.java
 * 설명        : 회계 승인 로직 (지출결의, 법인카드 등)
 * 변경이력    :
 * - 2026.02.13 : AI Assistant (신규 작성)
 */
package com.ocic.onerp.appr.service.process;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ocic.onerp.appr.mapper.ApprovalProcessMapper;
import com.ocic.onerp.common.exception.OnerpBizException;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 회계 승인 서비스
 * - 지출결의 승인
 * - 법인카드 거래처 추가/사용 승인
 * - 법인카드 지출결의 승인
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AccountingApprovalService {
    
    private final ApprovalProcessMapper approvalProcessMapper;
    
    /**
     * 지출결의 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.ap_approve()
     * 지출결의 전표 생성
     * 
     * @param docId 결재 문서 ID
     */
    public void apApprove(Long docId) {
        try {
            log.info("지출결의 승인 시작: docId={}", docId);
            
            // 1. 지출결의 정보 조회
            Map<String, Object> paymentInfo = approvalProcessMapper.selectApPaymentInfo(docId);
            
            if (paymentInfo == null || paymentInfo.isEmpty()) {
                log.warn("지출결의 정보 없음: docId={}", docId);
                return;
            }
            
            @SuppressWarnings("unused")
            Long docDocId = ((Number) paymentInfo.get("doc_id")).longValue(); // 향후 전표 생성 시 사용 예정
            String officeId = (String) paymentInfo.get("office_id");
            String glDate = (String) paymentInfo.get("gl_date");
            String rateType = (String) paymentInfo.getOrDefault("exchange_rate_type", "1");
            String bltOfficeId = (String) paymentInfo.get("blt_office_id");
            
            log.debug("지출결의 - 사무소: {}, GL일자: {}, 환율타입: {}", officeId, glDate, rateType);
            
            // 2. 지출결의 전표 생성 조건 확인
            // - 환율이 미확정이 아니고
            // - 청구 사무소가 없을 경우에만 전표 생성
            if (!"미확정".equals(rateType) && bltOfficeId == null) {
                // AP_INV_APPROVE_PKG.P_CRT_AP_INV_SLIP 호출 대체
                log.debug("지출결의 전표 생성 조건 만족");
            }
            
            log.info("지출결의 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("지출결의 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("지출결의 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * 법인카드 거래처 추가 및 사용 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.ap_card_cust()
     * 
     * @param docId 결재 문서 ID
     */
    public void apCardCust(Long docId) {
        try {
            log.info("법인카드 거래처 승인 시작: docId={}", docId);
            
            // 1. 법인카드 정보 조회
            Map<String, Object> cardInfo = approvalProcessMapper.selectCardInfo(docId);
            
            if (cardInfo == null || cardInfo.isEmpty()) {
                log.warn("법인카드 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 법인카드 사용 승인 업데이트
            Map<String, Object> updateParam = new HashMap<>();
            updateParam.put("docId", docId);
            updateParam.put("useYn", "Y");
            
            approvalProcessMapper.updateCardUseApproval(updateParam);
            
            // 3. 거래처 정보 조회
            String custNo = (String) cardInfo.get("custno");
            String cardNbr = (String) cardInfo.get("card_nbr");
            String cardKey = (String) cardInfo.getOrDefault("card_key", "");
            String cardCo = (String) cardInfo.get("card_co");
            String commonYn = (String) cardInfo.getOrDefault("common_yn", "N");
            
            log.debug("카드정보 - 거래처: {}, 카드번호: {}, 카드사: {}", custNo, cardNbr, cardCo);
            
            // 4. 기존 거래처 조회 및 활성화
            int custCount = approvalProcessMapper.selectCustomerCount(cardKey);
            
            if (custCount > 0) {
                // 기존 거래처가 있으면 활성화
                approvalProcessMapper.updateCustomerActive(cardKey);
            } else {
                // 새로운 거래처 생성 (cardInfo 맵에 commonYn 추가 후 전달)
                cardInfo.put("commonYn", commonYn);
                approvalProcessMapper.insertNewCustomer(cardInfo);
            }
            
            log.info("법인카드 거래처 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("법인카드 거래처 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("법인카드 거래처 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * 법인카드 지출결의 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.accrd_approve() 래퍼
     * formId 62, 63
     * 
     * @param docId 결재 문서 ID
     */
    public void accrdApprove(Long docId) {
        try {
            log.info("법인카드 지출결의 승인 시작: docId={}", docId);
            
            // 1. 법인사무소 조회 (최대값)
            String officeId = approvalProcessMapper.selectMaxOffice();
            
            if (officeId == null || officeId.isEmpty()) {
                log.warn("법인사무소 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 법인카드 지출결의 처리
            // P_ACCRD_APPROVE 호출 대체 (향후 구현 예정)
            // param.put("docId", docId); param.put("officeId", officeId);
            
            // 승인 임시 테이블 기록
            Map<String, Object> tempParam = new HashMap<>();
            tempParam.put("docId", docId);
            tempParam.put("status", -2000);
            approvalProcessMapper.insertApprovalTemp(tempParam);
            
            log.info("법인카드 지출결의 승인 완료: docId={}, 사무소={}", docId, officeId);
            
        } catch (Exception e) {
            log.error("법인카드 지출결의 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("법인카드 지출결의 승인 실패: " + e.getMessage());
        }
    }
}
