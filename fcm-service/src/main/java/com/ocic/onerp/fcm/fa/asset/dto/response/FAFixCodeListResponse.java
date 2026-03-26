/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAFixCodeListResponse.java (fcm-service)
 * 설명        : 고정자산 분류 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.06 : 윤동수 (최초 작성)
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
@Schema(description = "고정자산 분류 목록 응답 DTO")
public class FAFixCodeListResponse {

  @Schema(description = "고정자산 대분류", example = "A1")
  private String lsLcode;

  @Schema(description = "고정자산 대분류명", example = "토             지")
  private String lsLcodeName;

  @Schema(description = "고정자산 세부분류", example = "001")
  private String lsScode;

  @Schema(description = "고정자산 세부분류명", example = "토지 001")
  private String lsScodeName;

  @Schema(description = "내용년수", example = "5")
  private BigDecimal lsYear;

  @Schema(description = "세법내용년수", example = "5")
  private BigDecimal lsYear2;

  @Schema(description = "제조공정여부(공정필수여부)", example = "Y")
  private String lsCostCodeChk;

  @Schema(description = "상각기간", example = "240")
  private BigDecimal lsTerm;

  @Schema(description = "상각법", example = "1")
  private String lsDeprnMethod;

  @Schema(description = "상각여부", example = "Y")
  private String lsDeprnFlag;

  @Schema(description = "상각률", example = "0.025")
  private BigDecimal lsAccRate;

  @Schema(description = "세법상각율(정률법)", example = "0.025")
  private BigDecimal lsTaxRate;

  @Schema(description = "자산계정", example = "1111111")
  private String lsExpenseAccount;

  @Schema(description = "상각비계정", example = "1111111")
  private String lsAccCodeS;

  @Schema(description = "상각누계액계정", example = "1111111")
  private String lsAccCodeG;

  @Schema(description = "자산계정명", example = "토지")
  private String lsAccCodeNme;

  @Schema(description = "상각비계정명", example = "제조_감가상각비(건물)")
  private String lsAccCodeSNme;

  @Schema(description = "상각누계액계정명", example = "감가상각누계액(건물)")
  private String lsAccCodeGNme;

  @Schema(description = "국고보조금 여부", example = "N")
  private String isGovernmentSubsidiesYn;

  @Schema(description = "내용연수2", example = "0")
  private BigDecimal term2;

  @Schema(description = "문서번호", example = "DOC001")
  private String documentNo;

  @Schema(description = "NABSE_NO1", example = "N1")
  private String nabseNo1;

  @Schema(description = "NABSE_NO2", example = "N2")
  private String nabseNo2;

}
