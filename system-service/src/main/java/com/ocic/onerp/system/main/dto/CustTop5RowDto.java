/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustTop5RowDto.java (system-service)
 * 설명        : TOP5 거래처 매출 조회 Mapper 결과 1건 (DB 컬럼 매핑용)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (map 제거, DTO 전환)
 */
package com.ocic.onerp.system.main.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** TOP5 거래처 매출 쿼리 결과 1행 - selectCustOfMatTop5List */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustTop5RowDto {

  private String custNo;
  private String custName;
  private Long itemAmtKr;
}
