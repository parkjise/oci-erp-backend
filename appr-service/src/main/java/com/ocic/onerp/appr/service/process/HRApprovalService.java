/*
 * 프로젝트 명  : ONERP
 * 파일 명     : HRApprovalService.java
 * 설명        : HR 승인 로직 (휴가, 근무계획 변경)
 * 변경이력    :
 * - 2026.02.13 : AI Assistant (신규 작성)
 */
package com.ocic.onerp.appr.service.process;

import java.util.Date;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import com.ocic.onerp.appr.mapper.ApprovalProcessMapper;
import com.ocic.onerp.common.exception.OnerpBizException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * HR 승인 서비스
 * - 휴가신청 승인
 * - 근무계획변경 승인
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class HRApprovalService {
    
    private final ApprovalProcessMapper approvalProcessMapper;
    
    /**
     * 휴가신청 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.hr_approve_vacation()
     * 휴가 기간의 근무계획을 업데이트
     * 
     * @param docId 결재 문서 ID
     */
    public void hrApproveVacation(Long docId) {
        try {
            log.info("휴가신청 승인 시작: docId={}", docId);
            
            // 1. 휴가신청 정보 조회
            Map<String, Object> vacationInfo = approvalProcessMapper.selectVacationApprovalInfo(docId);
            
            if (vacationInfo == null || vacationInfo.isEmpty()) {
                log.warn("휴가신청 정보 없음: docId={}", docId);
                return;
            }
            
            String officeId = (String) vacationInfo.get("office_id");
            String empyId = (String) vacationInfo.get("empy_id");
            Date startDate = (Date) vacationInfo.get("start_date");
            Date endDate = (Date) vacationInfo.get("end_date");
            
            log.debug("휴가신청 - 사무소: {}, 직원: {}, 시작일: {}, 종료일: {}", 
                    officeId, empyId, startDate, endDate);
            
            // 2. 근무형태 등록 여부 확인
            int workTypeCount = approvalProcessMapper.selectWorkTypeCount(officeId, empyId, startDate, endDate);
            
            if (workTypeCount > 0) {
                // 3. 휴가 기간에 대해 일자별 근무계획 업데이트
                Date currentDate = (Date) startDate.clone();
                while (currentDate.compareTo(endDate) <= 0) {
                    approvalProcessMapper.updateWorkPlanForVacation(officeId, empyId, currentDate);
                    
                    // 다음 날짜로 이동
                    currentDate = new Date(currentDate.getTime() + (24 * 60 * 60 * 1000));
                }
            }
            
            log.info("휴가신청 승인 완료: docId={}", docId);
            
        } catch (Exception e) {
            log.error("휴가신청 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("휴가신청 승인 실패: " + e.getMessage());
        }
    }
    
    /**
     * 근무계획변경 승인 처리
     * Oracle: P_ONERP_APPROVAL_PKG.hr_approve_work_plan()
     * 변경된 근무계획을 기존 데이터에 반영
     * 
     * @param docId 결재 문서 ID
     */
    public void hrApproveWorkPlan(Long docId) {
        try {
            log.info("근무계획변경 승인 시작: docId={}", docId);
            
            // 1. 근무계획 변경 요청 정보 조회
            List<Map<String, Object>> workPlanChanges = 
                approvalProcessMapper.selectWorkPlanChangeList(docId);
            
            if (workPlanChanges == null || workPlanChanges.isEmpty()) {
                log.warn("근무계획 변경 정보 없음: docId={}", docId);
                return;
            }
            
            // 2. 각 변경사항을 기존 근무계획에 반영
            for (Map<String, Object> change : workPlanChanges) {
                try {
                    String officeId = (String) change.get("office_id");
                    String empyId = (String) change.get("empy_id");
                    Date workDate = (Date) change.get("work_plan_dt");
                    
                    // 기존 값을 org_* 칼럼에 보관 (백업)
                    approvalProcessMapper.backupWorkPlan(change);
                    
                    // 변경된 값으로 업데이트
                    approvalProcessMapper.updateWorkPlan(change);
                    
                    log.debug("근무계획 변경 반영: 사무소={}, 직원={}, 일자={}", 
                            officeId, empyId, workDate);
                    
                } catch (Exception e) {
                    log.error("개별 근무계획 변경 오류: docId={}", docId, e);
                    // 개별 오류는 계속 진행
                }
            }
            
            log.info("근무계획변경 승인 완료: docId={}, 변경건수={}", docId, workPlanChanges.size());
            
        } catch (Exception e) {
            log.error("근무계획변경 승인 오류: docId={}", docId, e);
            throw new OnerpBizException("근무계획변경 승인 실패: " + e.getMessage());
        }
    }
}
