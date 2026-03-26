/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctSrchRequest.java (fcm-service)
 * 설명        : 거래처 계좌 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "거래처 계좌 등록 검색 요청 DTO")
public class PartnerAcctSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "거래처코드", example = "000001", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asCustno: 필수 입력 항목입니다.")
  private String asCustno;
  
  @Schema(description = "은행코드", example = "")
  private String asBnkCde;
}




