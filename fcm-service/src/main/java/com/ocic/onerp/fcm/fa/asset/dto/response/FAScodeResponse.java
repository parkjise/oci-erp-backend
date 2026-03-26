/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FALcodeResponse.java (fcm-service)
 * 설명        : 고정자산 세부분류 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.22 : 윤동수 (최초 작성)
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
@Schema(description = "고정자산 세부분류 목록 응답 DTO")
public class FAScodeResponse {

  @Schema(description = "대분류", example = "A1")
  private String lcode;

  @Schema(description = "대분류명", example = "토             지")
  private String lcodeName;

  @Schema(description = "세분류", example = "001")
  private String scode;

  @Schema(description = "세분류명", example = "토지 001")
  private String scodeName;

  @Schema(description = "내용월수", example = "240")
  private BigDecimal term;

  @Schema(description = "세법내용월수", example = "240")
  private BigDecimal term2;

  @Schema(description = "상각율", example = "0.025")
  private BigDecimal accRate;

  @Schema(description = "세법상각율", example = "0.025")
  private BigDecimal taxRate;

  @Schema(description = "상각 여부", example = "Y")
  private String deprnFlag;

  @Schema(description = "상각법 (1: 정액법, 2: 정률법)", example = "1")
  private String deprnMethod;

  @Schema(description = "공정필수 여부", example = "Y")
  private String costCodeChk;

  @Schema(description = "자산 계정", example = "1111111")
  private String accCode;

  @Schema(description = "자산 계정명", example = "개발비")
  private String accNme;

  @Schema(description = "상각비 계정", example = "1111111")
  private String accCodeS;

  @Schema(description = "상각비 계정명", example = "개발비")
  private String accNmeS;

  @Schema(description = "상각누계액 계정", example = "1111111")
  private String accCodeG;

  @Schema(description = "상각누계액 계정명", example = "개발비")
  private String accNmeG;

  @Schema(description = "손상차손 계정", example = "1111111")
  private String accCodeI;

  @Schema(description = "손상차손 계정명", example = "개발비")
  private String accNmeI;

  @Schema(description = "손상차손누계액 계정", example = "1111111")
  private String accCodeF;

  @Schema(description = "손상차손누계액 계정명", example = "개발비")
  private String accNmeF;

  @Schema(description = "손상차손환입 계정", example = "1111111")
  private String accCodeR;

  @Schema(description = "손상차손환입 계정명", example = "개발비")
  private String accNmeR;

  @Schema(description = "처분이익 계정", example = "1111111")
  private String accCodeP;

  @Schema(description = "처분이익 계정명", example = "개발비")
  private String accNmeP;

  @Schema(description = "처분손실 계정", example = "1111111")
  private String accCodeL;

  @Schema(description = "처분손실 계정명", example = "개발비")
  private String accNmeL;

  @Schema(description = "폐기손실 계정", example = "1111111")
  private String accCodeQ;

  @Schema(description = "폐기손실 계정명", example = "개발비")
  private String accNmeQ;

}
