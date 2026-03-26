/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FALcodeResponse.java (fcm-service)
 * 설명        : 고정자산 대분류 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.response;

import java.math.BigDecimal;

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
@Schema(description = "고정자산 대분류 목록 응답 DTO")
public class FALcodeResponse {

  @Schema(description = "대분류코드", example = "A1")
  private String lcode;

  @Schema(description = "대분류명", example = "토             지")
  private String lcodeName;

  @Schema(description = "내용년수", example = "5")
  private BigDecimal year;

  @Schema(description = "회계상각기간", example = "240")
  private BigDecimal term;

  @Schema(description = "상각여부", example = "Y")
  private String deprnFlag;

  @Schema(description = "상각법 (1: 정액법, 2: 정률법)", example = "1")
  private String deprnMethod;

  @Schema(description = "국고보조금여부", example = "N")
  private String governmentSubsidiesYn;

  @Schema(description = "자산유형 (1: 투자자산, 2: 유형자산, 3: 무형자산)", example = "2")
  private String prtGb;

}
