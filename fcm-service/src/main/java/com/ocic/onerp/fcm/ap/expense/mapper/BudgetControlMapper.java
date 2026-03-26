/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetControlMapper.java (fcm-service)
 * 설명        : 예산 통제 매퍼 (Budget Control Mapper)
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.mapper;

import org.apache.ibatis.annotations.Mapper;
import java.util.Map;

@Mapper
public interface BudgetControlMapper {
    /**
     * 예산 그룹 체크 (bg_summary)
     * 
     * @param params 예산 확인 파라미터
     * @return 예산 그룹 정보
     */
    Map<String, Object> checkBudgetGroup(Map<String, Object> params);

    /**
     * 예산 통제 정보 조회 (bg_code)
     * 
     * @param params 예산 확인 파라미터
     * @return 예산 통제 정보 (BG_CONTROL, STATUS 등)
     */
    Map<String, Object> getBudgetControlInfo(Map<String, Object> params);

    /**
     * 예산 기간 조회 (bg_period_hier)
     * 
     * @param params 예산 확인 파라미터
     * @return 예산 기간 정보
     */
    Map<String, Object> getBudgetPeriod(Map<String, Object> params);

    /**
     * 예산 금액 조회 (bg_history)
     * 
     * @param params 예산 확인 파라미터
     * @return 예산 금액 정보 (BUDGET_AMT, ACTUAL_AMT 등)
     */
    Map<String, Object> getBudgetAmounts(Map<String, Object> params);

    /**
     * 프로젝트 기간 조회
     * 
     * @param projectCode 프로젝트 코드
     * @return 프로젝트 기간 정보 (START_DATE, END_DATE)
     */
    Map<String, Object> getProjectPeriod(String projectCode);

    /**
     * 임시 예산 테이블 합계 조회 (cap_inv_budget_t)
     * 
     * @param params 조회 파라미터
     * @return 임시 예산 합계
     */
    Map<String, Object> getTempBudgetSum(Map<String, Object> params);

    /**
     * 임시 예산 테이블 입력 (cap_inv_budget_t)
     * 
     * @param params 입력 파라미터
     */
    void insertTempBudget(Map<String, Object> params);
}
