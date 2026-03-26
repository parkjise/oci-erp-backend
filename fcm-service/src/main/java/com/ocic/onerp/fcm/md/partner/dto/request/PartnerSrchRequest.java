/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerSrchRequest.java (fcm-service)
 * 설명        : 거래처 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@Schema(description = "거래처 등록 검색 요청 DTO")
public class PartnerSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "거래처구분", example = "A")
  private String asType;
  
  @Schema(description = "거래처명", example = "")
  private String asCustname;
  
  @Schema(description = "거래처코드", example = "")
  private String asCustno;
  
  @Schema(description = "상세조회용 사무소ID", example = "")
  private String asDOfficeId;

  @Schema(description = "사용여부", example = "Y")
  @Pattern(regexp = "^([NOY])$", message = "useYno: Y/N/O 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String asUseYno;
}





