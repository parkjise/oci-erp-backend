/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MainDashboardMapper.java (system-service)
 * 설명        : 메인 대시보드 위젯 조회 MyBatis Mapper (demo main_sales_mapper 반영)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성
 * - 2026.03.10 : map 제거, DTO 반환으로 변경
 */
package com.ocic.onerp.system.main.mapper;

import com.ocic.onerp.system.main.dto.CardUsageSummaryDto;
import com.ocic.onerp.system.main.dto.CategoryItemDto;
import com.ocic.onerp.system.main.dto.CustTop5RowDto;
import com.ocic.onerp.system.main.dto.SalesStatusRowDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Map;

@Mapper
public interface MainDashboardMapper {

  /**
   * 카테고리 리스트 조회(제품) - demo selectCategoryList
   * dma_search: AS_OFFICE_ID, AS_ORG_ID
   */
  List<CategoryItemDto> selectCategoryList(Map<String, Object> param);

  /**
   * 매출 현황 조회 (품목별 매출 집계)
   * dma_search: AS_OFFICE_ID, AS_ORG_ID, AS_PERIOD, AS_DATE
   */
  List<SalesStatusRowDto> selectSalesStatus(Map<String, Object> param);

  /**
   * TOP5 거래처 매출 조회
   * dma_search: AS_OFFICE_ID, AS_ORG_ID, AS_PERIOD, AS_DATE, AS_CATEGORY(선택)
   */
  List<CustTop5RowDto> selectCustOfMatTop5List(Map<String, Object> param);

  /**
   * 카드 사용 현황 (월 합계 + 최근 1건)
   * dma_search: AS_OFFICE_ID, AS_USE_EMPLOYEE_ID, AS_YYYYMM (예: 202501)
   */
  CardUsageSummaryDto selectCardUsageSummary(Map<String, Object> param);
}
