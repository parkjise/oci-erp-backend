/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalExecutionService.java
 * 설명        : 기본 결재 승인 실행 로직 (생산, 구매요청, 권한신청 등)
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
 * 기본 결재 승인 작업 실행 서비스
 * - WIP 생산 승인
 * - 구매요청 승인
 * - 권한신청 승인
 * - KTNET 이관
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ApprovalExecutionService {
    
    private final ApprovalProcessMapper approvalProcessMapper;
    
    /**
     * WIP 생산 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.wip_product()
     * 
     * @param docId 결재 문서 ID
     */
    public void wipProduct(Long docId) {
        try {
            log.info("WIP 생산 승인 시작: docId={}", docId);
            
            // WIP 생산 헤더 테이블 업데이트
            Map<String, Object> param = new HashMap<>();
            param.put("docId", docId);
            param.put("approvalYn", "Y");
            
            approvalProcessMapper.updateWipProductHeader(param);
            
            // WIP 생산 상세 테이블 업데이트
            approvalProcessMapper.updateWipProductDetail(param);
            
            log.info("WIP 생산 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("WIP 생산 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("WIP 생산 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * 구매요청 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.purreq_approve()
     * 
     * @param docId 결재 문서 ID
     */
    public void purreqApprove(Long docId) {
        try {
            log.info("구매요청 승인 시작: docId={}", docId);
            
            // 구매요청 관련 비즈니스 로직
            // (메일 발송은 ApprovalEmailService에서 처리됨)
            
            log.info("구매요청 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("구매요청 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("구매요청 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * 권한신청 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.appl_auth_approve()
     * 복잡한 롤 관리 및 조직 관리 로직 포함
     * 
     * @param docId 결재 문서 ID
     */
    public void applAuthApprove(Long docId) {
        try {
            log.info("권한신청 승인 시작: docId={}", docId);
            
            // 1. 권한신청 승인 데이터 조회
            Map<String, Object> approvalData = approvalProcessMapper.selectApprovalRoleData(docId);
            if (approvalData == null || approvalData.isEmpty()) {
                log.warn("권한신청 승인 데이터 없음: docId={}", docId);
                return;
            }
            
            // 2. 권한/조직 신청 데이터 조회
            java.util.List<Map<String, Object>> approvalItems = 
                approvalProcessMapper.selectApprovalRoleItems(docId);
            
            if (approvalItems != null && !approvalItems.isEmpty()) {
                for (Map<String, Object> item : approvalItems) {
                    String roleType = (String) item.get("role_type");
                    String applType = (String) item.get("appl_type");
                    
                    // 추가 타입 처리
                    if ("추가".equals(applType) || "03".equals(applType) || applType == null) {
                        if ("R".equals(roleType)) {
                            // 권한 추가
                            approvalProcessMapper.insertRoleType(item);
                        } else if ("O".equals(roleType)) {
                            // 조직 추가
                            approvalProcessMapper.insertUserOrg(item);
                        }
                    }
                    // 삭제 타입 처리
                    else if ("삭제".equals(applType) || "02".equals(applType)) {
                        if ("R".equals(roleType)) {
                            // 권한 삭제
                            approvalProcessMapper.deleteRoleType(item);
                        } else if ("O".equals(roleType)) {
                            // 조직 삭제
                            approvalProcessMapper.deleteUserOrg(item);
                        }
                    }
                    
                    // 이력 저장
                    approvalProcessMapper.insertRoleHistory(item);
                }
            }
            
            // 3. 신청자료 업데이트
            approvalProcessMapper.updateApprovalRoleStatus(docId);
            
            log.info("권한신청 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("권한신청 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("권한신청 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * KTNET 전자결제 데이터 이관
     * 공전소 연계 데이터 생성
     * Oracle: P_ONERP_APPROVAL_PKG.ktnet_transfer()
     * 
     * @param docId 결재 문서 ID
     */
    public void ktnetTransfer(Long docId) {
        try {
            log.info("KTNET 이관 시작: docId={}", docId);
            
            // KTNET 이관 데이터 준비
            Map<String, Object> transferData = approvalProcessMapper.selectKtnetTransferData(docId);
            
            if (transferData != null && !transferData.isEmpty()) {
                // KTNET 이관 테이블에 데이터 삽입
                approvalProcessMapper.insertKtnetTransfer(transferData);
                log.info("KTNET 이관 완료: docId={}", docId);
            } else {
                log.warn("KTNET 이관 데이터 없음: docId={}", docId);
            }
            
        } catch (Exception e) {
            log.error("KTNET 이관 오류: docId={}", docId, e);
            // KTNET 이관 오류는 결재 프로세스 실패 원인이 아니므로 로그만 기록
        }
    }
}
