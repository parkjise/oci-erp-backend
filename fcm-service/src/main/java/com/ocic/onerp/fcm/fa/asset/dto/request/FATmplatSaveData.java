/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FATmplatSaveData.java (fcm-service)
 * 설명        : 고정자산 템플릿 변경 데이터 DTO
 * 변경이력    :
 * - 2026.01.07 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;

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
@Schema(description = "고정자산 템플릿 등록 데이터 DTO")
public class FATmplatSaveData {

  @Schema(description = "행 상태 (C: 생성)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C여야 합니다.")
  @Pattern(regexp = "^(C)$", message = "rowStatus: C여야 합니다.")
  private String rowStatus;

  @Schema(description = "테이블PK", example = "1111")
  @Pattern(regexp = "^(\\d+)$", message = "interfaceId: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String interfaceId;

  @Schema(description = "법인ID", example = "OSE")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "사업장코드", example = "HO")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String orgCode;

  @Schema(description = "자산명", example = "구매)자산명 예시용 공사(건축 설계)")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String description;

  @Schema(description = "세분류코드", example = "005")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String scode;

  @Schema(description = "대분류코드", example = "B1")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String lcode;

  @Schema(description = "취득일자", example = "20251201")
  @Pattern(regexp = "^(\\d{8})$", message = "acquisitionDate: YYYYMMDD 형식이어야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String acquisitionDate;

  @Schema(description = "원시취득가액", example = "0")
  @Pattern(regexp = "^-?\\d+(\\.\\d+)?$", message = "assetsCost: 실수(Real Number)값이야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String assetsCost;

  @Schema(description = "단위", example = "EA")
  private String assetsUnits;

  @Schema(description = "수량", example = "1")
  @Pattern(regexp = "^-?\\d+(\\.\\d+)?$", message = "invoiceQty: 실수(Real Number)값이야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String invoiceQty;

  @Schema(description = "거래처코드", example = "111111")
  private String custNo;

  @Schema(description = "INVOICE 계정코드", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String invoiceAccount;

  @Schema(description = "부서코드", example = "111")
  private String assetDeptCd;

  @Schema(description = "공정코드", example = "111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cstCde;

  @Schema(description = "프로젝트코드", example = "11111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String projectCode;

  @Schema(description = "PO번호", example = "1111111")
  private String poNumber;

  // 사용자 입력이 아니라 scode 테이블에서 해당 값 가져옴.
  @JsonIgnore
  private String deprnFlag;

  // 사용자 입력이 아니라 scode 테이블에서 해당 값 가져옴.
  @JsonIgnore
  private String costCodeChk;

  // 사용자 입력이 아니라 scode 테이블에서 해당 값 가져옴.
  @JsonIgnore
  private String expenseAccount;

  // 사용자 입력이 아니라 scode 테이블에서 해당 값 가져옴.
  @JsonIgnore
  private String governmentSubsidiesYn;

  // 사용자 입력이 아니라 scode 테이블에서 해당 값 가져옴.
  @JsonIgnore
  private String lifeTerm;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  private String programId = "FCM-SERVICE";

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    if (this.programId == null) {
      return "FCM-SERVICE";
    }
    return this.programId;
  }

  // ------------------------------

  @JsonIgnore
  public Long getLongInterfaceId() {
    if (this.interfaceId == null) {
      return null;
    }
    return Long.parseLong(this.interfaceId);
  }

  @JsonIgnore
  public BigDecimal getDecimalLifeTerm() {
    if (this.lifeTerm == null) {
      return new BigDecimal(0L);
    }
    return new BigDecimal(this.lifeTerm);
  }

  @JsonIgnore
  public BigDecimal getDecimalAssetsCost() {
    if (this.assetsCost == null) {
      return new BigDecimal(0L);
    }
    return new BigDecimal(this.assetsCost);
  }

  @JsonIgnore
  public BigDecimal getDecimalInvoiceQty() {
    if (this.invoiceQty == null) {
      return null;
    }
    return new BigDecimal(this.invoiceQty);
  }

  @JsonIgnore
  public String getAssetYymm() {
    if (this.acquisitionDate == null) {
      return null;
    }
    return this.acquisitionDate.substring(0, 6);
  }

  @JsonIgnore
  public String getFixCode() {
    if (this.interfaceId == null || this.lcode == null || this.scode == null) {
      return null;
    }
    String fixCode = null;
    if (this.interfaceId.length() < 6) {
      fixCode = String.format("%06d", this.getLongInterfaceId());
    } else {
      fixCode = this.interfaceId;
    }
    return String.format("%s%s%s", this.lcode, this.scode, fixCode);
  }

}
