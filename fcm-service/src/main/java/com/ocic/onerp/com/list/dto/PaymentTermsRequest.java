/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentTermsRequest.java (system-service)
 * 설명        : 지급조건 조회 요청 DTO (공통)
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
@Schema(description = "지급조건 조회 요청 DTO")
public class PaymentTermsRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "유형", example = "TYPE001")
  private String type;
  
  @Schema(description = "구분", example = "GUBUN001")
  private String gubun;
}

