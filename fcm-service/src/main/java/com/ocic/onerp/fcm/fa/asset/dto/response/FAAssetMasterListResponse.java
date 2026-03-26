/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAAssetMasterListResponse.java (fcm-service)
 * 설명        : 고정자산 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.19 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.response;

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
@Schema(description = "고정자산 팝업 목록 응답 DTO")
public class FAAssetMasterListResponse {

  @Schema(description = "자산코드", example = "A1001003333")
  private String fixcde;

  @Schema(description = "자산명", example = "증기 펌프 보수 개발 예시용 자산명")
  private String dscr;

  @Schema(description = "사업부", example = "HO")
  private String dvs;

  @Schema(description = "사업장", example = "HO")
  private String orgId;

  @Schema(description = "고정자산 세부분류", example = "001")
  private String scode;

  @Schema(description = "고정자산 세부분류명", example = "토지 001")
  private String scodeName;

  @Schema(description = "고정자산 대분류", example = "A1")
  private String lcode;

  @Schema(description = "고정자산 대분류명", example = "토             지")
  private String lcodeName;

  @Schema(description = "상각여부", example = "Y")
  private String deprnFlag;

  @Schema(description = "제조공정여부(공정필수여부)", example = "Y")
  private String costCodeChk;

  @Schema(description = "국고보조금 여부", example = "N")
  private String governmentSubsidiesYn;

  @Schema(description = "공정코드", example = "111111")
  private String cstCde;

  @Schema(description = "부서코드", example = "111111")
  private String assetDeptCde;

}
