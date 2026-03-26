/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesStatusItemDto.java (system-service)
 * 설명        : 매출 현황 1건 DTO (dlt_salesStatus 항목)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 매출 현황 한 건 (거래처명, 금액, 비율 등) */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SalesStatusItemDto {

  private String name;
  private Long amount;
  private Integer ratio;
  private Boolean isTop;
}
