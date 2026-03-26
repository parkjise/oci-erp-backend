/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesStatusRowDto.java (system-service)
 * 설명        : 매출 현황 조회 Mapper 결과 1건 (DB 컬럼 매핑용)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (map 제거, DTO 전환)
 */
package com.ocic.onerp.system.main.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 매출 현황 쿼리 결과 1행 - selectSalesStatus */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SalesStatusRowDto {

  private String matCode;
  private String matName;
  private Long itemAmtKr;
}
