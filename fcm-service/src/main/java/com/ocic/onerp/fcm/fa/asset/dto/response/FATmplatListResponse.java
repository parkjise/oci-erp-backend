/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FATmplatListResponse.java (fcm-service)
 * 설명        : 고정자산 템플릿 목록 응답 DTO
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
@Schema(description = "고정자산 템플릿 목록 응답 DTO")
public class FATmplatListResponse {

  @Schema(description = "테이블PK", example = "1")
  private Long interfaceId;

  @Schema(description = "법인ID", example = "OSE")
  private String officeId;

  @Schema(description = "자산명", example = "구매)자산명 예시용 공사(건축 설계)")
  private String description;

  @Schema(description = "세분류코드", example = "005")
  private String scode;

  @Schema(description = "세분류명", example = "건물 005 제조20")
  private String scodeName;

  @Schema(description = "사업장코드", example = "HO")
  private String orgCode;

  @Schema(description = "취득일자", example = "20251201")
  private String acquisitionDate;

  @Schema(description = "상각여부", example = "Y")
  private String deprnFlag;

  @Schema(description = "원시최득가액", example = "0")
  private BigDecimal assetsCost;

  @Schema(description = "단위", example = "EA")
  private String assetsUnits;

  @Schema(description = "수량", example = "1")
  private BigDecimal invoiceQty;

  @Schema(description = "거래처코드", example = "111111")
  private String custNo;

  @Schema(description = "INVOICE 계정코드", example = "1111111")
  private String invoiceAccount;

  @Schema(description = "부서코드", example = "111")
  private String assetDeptCd;

  @Schema(description = "공정코드", example = "111111")
  private String cstCde;

  @Schema(description = "프로젝트코드", example = "11111")
  private String projectCode;

  @Schema(description = "PO번호", example = "1111111")
  private String poNumber;

  @Schema(description = "대분류코드", example = "B1")
  private String lcode;

  @Schema(description = "공정여부", example = "Y")
  private String costCodeChk;

  @Schema(description = "비용계정코드", example = "1111111")
  private String expenseAccount;

  @Schema(description = "국가보조금 여부", example = "N")
  private String governmentSubsidiesYn;

  @Schema(description = "내용년수", example = "20")
  private BigDecimal lifeTerm;

  @Schema(description = "자산구분카테고리", example = "merged_asset")
  private String fixCategory;

  @Schema(description = "자산등재여부", example = "N")
  private String ioChk;

}
