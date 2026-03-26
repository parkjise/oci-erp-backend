/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustTop5Response.java (system-service)
 * 설명        : TOP5 거래처 매출 조회 응답 (dlt_custTop5 키로 demo 호환)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (MainSalesController 52-58 라인 반영)
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/** TOP5 거래처 매출 조회 응답 (dlt_custTop5 키 호환) */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustTop5Response {

  @JsonProperty("dlt_custTop5")
  private List<CustTop5ItemDto> dltCustTop5;
}
