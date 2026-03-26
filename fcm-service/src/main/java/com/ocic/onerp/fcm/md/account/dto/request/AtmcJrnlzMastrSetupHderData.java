/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupHderData.java (fcm-service)
 * 설명        : 자동분개마스터셋업 헤더 데이터 DTO
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "자동분개마스터셋업 헤더 데이터 DTO")
public class AtmcJrnlzMastrSetupHderData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "원본 모듈명(모듈)", example = "UT")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String oriApplName;

  @Schema(description = "원본 회계유형(타입)", example = "TEST")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String oriAccountingType;

  @Schema(description = "원본 GL항목(구분)", example = "DEV")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String oriGlItem;

  @Schema(description = "모듈명(모듈)", example = "UT")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String applName;
  
  @Schema(description = "회계유형(타입)", example = "TEST")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accountingType;
  
  @Schema(description = "GL항목(구분)", example = "DEV")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String glItem;
  
  @Schema(description = "적요")
  private String description;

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
}

