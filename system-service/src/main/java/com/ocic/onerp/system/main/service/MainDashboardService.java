/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MainDashboardService.java (system-service)
 * 설명        : 메인 대시보드 위젯 데이터 조회 서비스 (여러 위젯 API 공통)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (selectSalesStatus, 추후 위젯별 메서드 추가)
 * - 2026.03.10 : Mapper 조회 쿼리 연동 및 DTO 변환
 */
package com.ocic.onerp.system.main.service;

import com.ocic.onerp.system.main.dto.CardUsageResponse;
import com.ocic.onerp.system.main.dto.CardUsageSummaryDto;
import com.ocic.onerp.system.main.dto.CategoryItemDto;
import com.ocic.onerp.system.main.dto.CategoryListResponse;
import com.ocic.onerp.system.main.dto.CustTop5ItemDto;
import com.ocic.onerp.system.main.dto.CustTop5Response;
import com.ocic.onerp.system.main.dto.CustTop5RowDto;
import com.ocic.onerp.system.main.dto.MainSalesSearchRequest;
import com.ocic.onerp.system.main.dto.SalesStatusItemDto;
import com.ocic.onerp.system.main.dto.SalesStatusResponse;
import com.ocic.onerp.system.main.dto.SalesStatusRowDto;
import com.ocic.onerp.system.main.mapper.MainDashboardMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/**
 * 메인 대시보드 위젯용 데이터 조회 서비스.
 * 위젯별 메서드를 추가하여 하나의 서비스로 대시보드 API를 확장합니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MainDashboardService {

  private final MainDashboardMapper mainDashboardMapper;

  private static final String AS_OFFICE_ID = "AS_OFFICE_ID";
  private static final String AS_ORG_ID = "AS_ORG_ID";
  private static final String AS_PERIOD = "AS_PERIOD";
  private static final String AS_DATE = "AS_DATE";
  private static final String AS_USE_EMPLOYEE_ID = "AS_USE_EMPLOYEE_ID";
  /** 승인일자 LIKE 접두 (6자리 년월, 예: 202501) */
  private static final String AS_YYYYMM = "AS_YYYYMM";

  /**
   * 카테고리 리스트 조회(제품) - demo selectCategoryList 호환
   * dma_search: AS_OFFICE_ID, AS_ORG_ID
   */
  @Transactional(readOnly = true)
  public CategoryListResponse selectCategoryList(MainSalesSearchRequest search) {
    Map<String, Object> param = search != null && search.getDma_search() != null
        ? search.getDma_search()
        : Collections.emptyMap();
    if (!param.containsKey(AS_OFFICE_ID) || !param.containsKey(AS_ORG_ID)) {
      log.debug("selectCategoryList: 필수 검색 조건 없음 (AS_OFFICE_ID, AS_ORG_ID)");
      return CategoryListResponse.builder().dltResCategory(new ArrayList<>()).build();
    }
    List<CategoryItemDto> rows = mainDashboardMapper.selectCategoryList(param);
    if (rows == null || rows.isEmpty()) {
      return CategoryListResponse.builder().dltResCategory(new ArrayList<>()).build();
    }
    return CategoryListResponse.builder().dltResCategory(rows).build();
  }

  /**
   * 거래처별 매출 현황 조회 (위젯: partnersSales)
   * dma_search: AS_OFFICE_ID, AS_ORG_ID, AS_PERIOD, AS_DATE
   */
  @Transactional(readOnly = true)
  public SalesStatusResponse selectSalesStatus(MainSalesSearchRequest search) {
    Map<String, Object> param = search != null && search.getDma_search() != null
        ? search.getDma_search()
        : Collections.emptyMap();
    if (!param.containsKey(AS_OFFICE_ID) || !param.containsKey(AS_PERIOD) || !param.containsKey(AS_DATE)) {
      log.debug("selectSalesStatus: 필수 검색 조건 없음 (AS_OFFICE_ID, AS_PERIOD, AS_DATE)");
      return SalesStatusResponse.builder().dltSalesStatus(new ArrayList<>()).build();
    }
    List<SalesStatusRowDto> rows = mainDashboardMapper.selectSalesStatus(param);
    if (rows == null || rows.isEmpty()) {
      return SalesStatusResponse.builder().dltSalesStatus(new ArrayList<>()).build();
    }
    long total = rows.stream()
        .mapToLong(r -> r.getItemAmtKr() != null ? r.getItemAmtKr() : 0L)
        .sum();
    List<SalesStatusItemDto> list = new ArrayList<>();
    for (int i = 0; i < rows.size(); i++) {
      SalesStatusRowDto row = rows.get(i);
      long amount = row.getItemAmtKr() != null ? row.getItemAmtKr() : 0L;
      int ratio = total > 0 ? (int) Math.round(100.0 * amount / total) : 0;
      list.add(SalesStatusItemDto.builder()
          .name(row.getMatName())
          .amount(amount)
          .ratio(ratio)
          .isTop(i == 0)
          .build());
    }
    return SalesStatusResponse.builder().dltSalesStatus(list).build();
  }

  /**
   * TOP5 거래처 매출 조회 (demo selectCustOfMatTop5List 호환)
   * dma_search: AS_OFFICE_ID, AS_ORG_ID, AS_PERIOD, AS_DATE, AS_CATEGORY(선택)
   */
  @Transactional(readOnly = true)
  public CustTop5Response selectCustOfMatTop5List(MainSalesSearchRequest search) {
    Map<String, Object> param = search != null && search.getDma_search() != null
        ? search.getDma_search()
        : Collections.emptyMap();
    if (!param.containsKey(AS_OFFICE_ID) || !param.containsKey(AS_PERIOD) || !param.containsKey(AS_DATE)) {
      log.debug("selectCustOfMatTop5List: 필수 검색 조건 없음");
      return CustTop5Response.builder().dltCustTop5(new ArrayList<>()).build();
    }

    // Oracle 함수(F_GET_GL_DATE_F/T)가 내부적으로 TO_DATE(포맷문자열) 계열 파싱을 수행하므로,
    // AS_PERIOD/AS_DATE가 어떤 형식으로 들어오더라도 숫자형식으로 정규화해 넘긴다.
    try {
      final Object periodObj = param.get(AS_PERIOD);
      final String periodRaw = periodObj == null ? "" : String.valueOf(periodObj).trim();

      final String normalizedPeriod;
      if (periodRaw.matches("^\\d+$")) {
        normalizedPeriod = periodRaw;
      } else if ("올해".equals(periodRaw)) {
        normalizedPeriod = "7";
      } else if ("당월".equals(periodRaw)) {
        normalizedPeriod = "1";
      } else if ("전월".equals(periodRaw)) {
        normalizedPeriod = "2";
      } else if ("전분기".equals(periodRaw)) {
        normalizedPeriod = "5";
      } else if ("전년".equals(periodRaw)) {
        normalizedPeriod = "8";
      } else {
        normalizedPeriod = "7"; // 기본값(올해)
      }

      final Object dateObj = param.get(AS_DATE);
      final String dateRaw = dateObj == null ? "" : String.valueOf(dateObj).trim();
      final String digits = dateRaw.replaceAll("\\D", "");
      final String normalizedDate;
      if (digits.length() >= 8) {
        normalizedDate = digits.substring(0, 8);
      } else {
        // 포맷 불일치 방지를 위한 안전 fallback: 오늘 날짜(YYYYMMDD)
        normalizedDate = LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE);
      }

      // MyBatis mapper 파라미터로 정규화된 값 전달
      param.put(AS_PERIOD, normalizedPeriod);
      param.put(AS_DATE, normalizedDate);
    } catch (Exception e) {
      // 정규화 중 예상치 못한 입력이 들어와도 DB 오류로 이어지지 않게 안전 fallback
      log.debug("selectCustOfMatTop5List param normalization failed: {}", e.getMessage());
      param.put(AS_PERIOD, "7");
      param.put(AS_DATE, LocalDate.now().format(DateTimeFormatter.BASIC_ISO_DATE));
    }

    List<CustTop5RowDto> rows = mainDashboardMapper.selectCustOfMatTop5List(param);
    if (rows == null || rows.isEmpty()) {
      return CustTop5Response.builder().dltCustTop5(new ArrayList<>()).build();
    }
    List<CustTop5ItemDto> list = new ArrayList<>();
    for (int i = 0; i < rows.size(); i++) {
      CustTop5RowDto row = rows.get(i);
      list.add(CustTop5ItemDto.builder()
          .custName(row.getCustName())
          .amount(row.getItemAmtKr() != null ? row.getItemAmtKr() : 0L)
          .rank(i + 1)
          .build());
    }
    return CustTop5Response.builder().dltCustTop5(list).build();
  }

  /**
   * 카드 사용 현황 (월 합계 + 최근 1건)
   * dma_search: AS_OFFICE_ID, AS_USE_EMPLOYEE_ID, AS_YYYYMM (예: 202501)
   */
  @Transactional(readOnly = true)
  public CardUsageResponse selectCardUsage(MainSalesSearchRequest search) {
    Map<String, Object> param = search != null && search.getDma_search() != null
        ? search.getDma_search()
        : Collections.emptyMap();
    if (!param.containsKey(AS_OFFICE_ID) || !param.containsKey(AS_USE_EMPLOYEE_ID) || !param.containsKey(AS_YYYYMM)) {
      log.debug("selectCardUsage: 필수 검색 조건 없음 (AS_OFFICE_ID, AS_USE_EMPLOYEE_ID, AS_YYYYMM)");
      return CardUsageResponse.builder()
          .dmaCardUsage(CardUsageSummaryDto.builder()
              .approveAmount(0L)
              .build())
          .build();
    }
    CardUsageSummaryDto row = mainDashboardMapper.selectCardUsageSummary(param);
    if (row == null) {
      return CardUsageResponse.builder()
          .dmaCardUsage(CardUsageSummaryDto.builder()
              .approveAmount(0L)
              .build())
          .build();
    }
    return CardUsageResponse.builder().dmaCardUsage(row).build();
  }
}
