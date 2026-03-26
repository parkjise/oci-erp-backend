/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceInvCrtData.java (fcm-service)
 * 설명        : 매입부가세 연동 지결생성 데이터 DTO
 * 변경이력    :
 * - 2026.03.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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
@Schema(description = "매입부가세 연동 지결생성 데이터 DTO")
public class PurchaseVatInterfaceInvCrtData {

  @Schema(description = "officeId", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "taxOrgId", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "taxOrgId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String taxOrgId;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String custno;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String suName;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String taxCode;

  private BigDecimal amt;

  private BigDecimal vat;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String descH;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String relAccCode;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String relAccSubCode;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String pssnDept;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String exDeductReason;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String assetYn;

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String assetReason;

  @Schema(description = "승인일자", example = "2025-01-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "glDate: 필수 입력 항목입니다.")
  @ISODate(message = "glDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  private String glDate;

  public LocalDate getDateGlDate() {
    if (this.glDate == null) {
      return null;
    }
    return LocalDate.parse(this.glDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String vatNumber;

  @Schema(description = "bukrs", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "bukrs: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String bukrs;

  @Schema(description = "bupla", example = "HO", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "bupla: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String bupla;

  @Schema(description = "invSeq", example = "20250504OSE100000053325", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "invSeq: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String invSeq;

  public String getIssueDate() {
    if (this.glDate == null) {
      return null;
    }
    return this.glDate.replaceAll("-", "");
  }
}
