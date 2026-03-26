/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TaxRequest.java (system-service)
 * 설명        : 부가세/세금 관련 조회 요청 DTO (공통)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "부가세/세금 관련 조회 요청 DTO")
public class TaxRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "세금 유형", example = "TAX_TYPE001")
  private String taxType;
  
  @Schema(description = "카테고리1", example = "CAT1")
  private String cate1;
  
  @Schema(description = "카테고리2", example = "CAT2")
  private String cate2;
  
  @Schema(description = "구분", example = "GB001")
  private String gb;
}

