/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerInsertInfoResponse.java (fcm-service)
 * 설명        : 거래처 등록 입력 관련정보 응답 DTO
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.response;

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
@Schema(description = "거래처 등록 입력 관련정보 응답 DTO")
public class PartnerInsertInfoResponse {
  
  @Schema(description = "PAY_GROUP", example = "")
  private String lsPayGroup;
  
  @Schema(description = "미지급금계정", example = "")
  private String lsLiability;
  
  @Schema(description = "선지급금계정", example = "")
  private String lsPrepay;
  
  @Schema(description = "다음 거래처코드", example = "")
  private String lsCustno;
  
  @Schema(description = "미지급금계정명", example = "")
  private String lsLiaName;
  
  @Schema(description = "선지급금계정명", example = "")
  private String lsPreName;
}





