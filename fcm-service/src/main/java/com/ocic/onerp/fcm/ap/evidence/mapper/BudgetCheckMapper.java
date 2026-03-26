/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ChkProcedureMapper.java (fcm-service)
 * 설명        : 예산 체크 관련 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.27 : Antigravity (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.mapper;

import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetCheckRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetCodeRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetHistorySumRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.request.BudgetPeriodHierRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetCodeResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetHistorySumResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetPeriodHierResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.BudgetSummaryResponse;
import com.ocic.onerp.fcm.ap.evidence.dto.response.ProjectPeriodResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 예산 체크 관련 MyBatis Mapper 인터페이스
 */
@Mapper
public interface BudgetCheckMapper {

  /**
   * 예산 요약 정보 조회
   */
  List<BudgetSummaryResponse> selectBudgetSummary(BudgetCheckRequest request);

  /**
   * 예산 통제 코드 정보 조회
   */
  BudgetCodeResponse selectBudgetCode(BudgetCodeRequest request);

  /**
   * 예산 기간 계층 정보 조회
   */
  BudgetPeriodHierResponse selectBudgetPeriodHier(BudgetPeriodHierRequest request);

  /**
   * 예산 집행 실적 합계 조회
   */
  BudgetHistorySumResponse selectBudgetHistorySum(BudgetHistorySumRequest request);

  /**
   * 프로젝트 기간 조회
   */
  ProjectPeriodResponse selectProjectPeriod(@Param("projectId") String projectId);

}
