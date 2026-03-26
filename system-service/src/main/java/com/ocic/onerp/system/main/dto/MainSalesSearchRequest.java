/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MainSalesSearchRequest.java (system-service)
 * 설명        : 메인 대시보드 매출 현황 조회 요청 (dma_search)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (MainSalesController 35-44 라인 반영)
 */
package com.ocic.onerp.system.main.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

/** 메인 대시보드 매출 현황 조회 검색 조건 (demo dma_search 구조 호환) */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MainSalesSearchRequest {

  private Map<String, Object> dma_search;
}
