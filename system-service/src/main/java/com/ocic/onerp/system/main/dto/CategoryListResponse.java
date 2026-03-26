/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CategoryListResponse.java (system-service)
 * 설명        : 카테고리 리스트 조회 응답 (dlt_resCategory 키로 demo 호환)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (MainSalesController 25-28 라인 반영)
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/** 카테고리 리스트 조회 응답 (dlt_resCategory 키 호환) */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CategoryListResponse {

  @JsonProperty("dlt_resCategory")
  private List<CategoryItemDto> dltResCategory;
}
