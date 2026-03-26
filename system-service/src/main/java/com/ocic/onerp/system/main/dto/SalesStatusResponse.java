/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesStatusResponse.java (system-service)
 * 설명        : 매출 현황 조회 응답 (dlt_salesStatus 키로 demo 호환)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/** 매출 현황 조회 응답 (dlt_salesStatus 키 호환) */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalesStatusResponse {

  @JsonProperty("dlt_salesStatus")
  private List<SalesStatusItemDto> dltSalesStatus;
}
