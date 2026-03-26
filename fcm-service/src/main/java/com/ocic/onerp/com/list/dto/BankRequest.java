/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankRequest.java (system-service)
 * 설명        : 은행 관련 조회 요청 DTO (공통)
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
@Schema(description = "은행 관련 조회 요청 DTO")
public class BankRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "은행 코드", example = "BANK001")
  private String bankCode;
  
  @Schema(description = "지역명", example = "SEOUL")
  private String rgnName;
}

