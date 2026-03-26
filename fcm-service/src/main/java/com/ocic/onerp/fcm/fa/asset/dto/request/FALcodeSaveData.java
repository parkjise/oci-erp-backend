/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FALcodeSaveData.java (fcm-service)
 * 설명        : 고정자산 대분류 저장 데이터 DTO
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "고정자산 대분류 저장 데이터 DTO")
public class FALcodeSaveData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "대분류코드", example = "A1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "lcode: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String lcode;

  @Schema(description = "대분류명", example = "토             지", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "lcodeName: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String lcodeName;

  @Schema(description = "내용년수", example = "5", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "year: 필수 입력 항목입니다.")
  private BigDecimal year;

  @Schema(description = "회계상각기간", example = "240", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "term: 필수 입력 항목입니다.")
  private BigDecimal term;

  @Schema(description = "상각여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "deprnFlag: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "deprnFlag: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String deprnFlag;

  @Schema(description = "상각법 (1: 정액법, 2: 정률법)", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "deprnMethod: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([12])$", message = "deprnMethod: 1/2 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String deprnMethod;

  @Schema(description = "국고보조금여부", example = "N", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "governmentSubsidiesYn: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "governmentSubsidiesYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String governmentSubsidiesYn;

  @Schema(description = "자산유형 (1: 투자자산, 2: 유형자산, 3: 무형자산)", example = "2", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "prtGb: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([123])$", message = "prtGb: 1/2/3 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String prtGb;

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

}
