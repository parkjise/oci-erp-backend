/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessSaveData.java (fcm-service)
 * 설명        : 고정자산 대체자료 저장 데이터 DTO
 * 변경이력    :
 * - 2026.01.23 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
@Schema(description = "고정자산 대체처리 저장 데이터 DTO")
public class FAReplcProcessSaveData {

  @Schema(description = "행 상태 (C: 분할, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "InterfaceId", example = "1111")
  private BigDecimal interfaceId;

  @Schema(description = "취득구분", example = "new_asset")
  @Pattern(regexp = "^(new_asset|add_to_asset|merged_asset)$", message = "fixCategory: 약속된 값과 다릅니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String fixCategory;   // 취득(new_asset), 증감(add_to_asset), 병합(merged_asset)

  @Schema(description = "분류코드", example = "005")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String scode;

  @Schema(description = "자산코드", example = "B1005001111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String fixCode;

  @Schema(description = "자산명", example = "개발 예시용 자산명")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String description;

  @Schema(description = "취득일자", example = "2025-01-03")
  @ISODate(message = "acquisitionDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  private String acquisitionDate;

  @Schema(description = "원시취득금액", example = "251139895")
  private BigDecimal assetsCost;

  @Schema(description = "단위", example = "EA")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String assetsUnits;

  @Schema(description = "수량", example = "1")
  private BigDecimal invoiceQty;

  @Schema(description = "귀속부서코드", example = "122")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String assetDeptCd;

  @Schema(description = "공정코드", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cstCde;

  @Schema(description = "Project Code", example = "11111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String projectCode;

  @Schema(description = "Po No", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String poNumber;

  @Schema(description = "차량번호", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String modelNumber;

  @Schema(description = "Invoice 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String invoiceAccount;

  @Schema(description = "대체계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String expenseAccount;

  @Schema(description = "자산대분류코드", example = "B1")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String lcode;

  @Schema(description = "분할", example = "1111")
  @Pattern(regexp = "^(\\d+)$", message = "splitCode: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String splitCode;

  @Schema(description = "이번분할복제그룹", example = "1111")
  private BigDecimal thisSplitGroup;

  @JsonIgnore
  private String mergedCode;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    return "FCM-SERVICE";
  }

  // ------------------------------

  @JsonIgnore
  private String deprnFlag;

  @JsonIgnore
  private String costCodeChk;

  @JsonIgnore
  private String governmentSubsidiesYn;

  @JsonIgnore
  public String getBasicIsoDateStringAcquisitionDate() {
    if (this.acquisitionDate == null) {
      return null;
    }
    return this.acquisitionDate.replaceAll("-", "");
  }

  @JsonIgnore
  public LocalDate getDateAcquisitionDate() {
    if (this.acquisitionDate == null) {
      return null;
    }
    return LocalDate.parse(this.acquisitionDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  // ------------------------------

}
