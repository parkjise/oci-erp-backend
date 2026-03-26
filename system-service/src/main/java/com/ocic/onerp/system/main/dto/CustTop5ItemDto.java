/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustTop5ItemDto.java (system-service)
 * 설명        : TOP5 거래처 매출 1건 DTO (dlt_custTop5 항목)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (MainSalesController 48-58 라인 반영)
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** TOP5 거래처 매출 한 건 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CustTop5ItemDto {

  private String custName;
  private Long amount;
  private Integer rank;
}
