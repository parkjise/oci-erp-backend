/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CategoryItemDto.java (system-service)
 * 설명        : 카테고리(제품) 1건 DTO (dlt_resCategory 항목)
 * 변경이력    :
 * - 2026.03.10 : 최초 작성 (MainSalesController 19-31 라인 반영)
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 카테고리 리스트 한 건 (제품 - INV.MTL_CATEGORIES) */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoryItemDto {

  private String code;
  private String codeName;
}
