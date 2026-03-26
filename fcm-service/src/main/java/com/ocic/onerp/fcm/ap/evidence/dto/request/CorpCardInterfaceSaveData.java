/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceSaveData.java (fcm-service)
 * 설명        : 법인카드 연동 저장 데이터 DTO
 * 변경이력    :
 * - 2026.02.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;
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
@Schema(description = "법인카드 연동 저장 데이터 DTO")
public class CorpCardInterfaceSaveData {

  @Schema(description = "ID", example = "11111", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "accrdApvId: 필수 입력 항목입니다.")
  private BigDecimal accrdApvId;

  @Schema(description = "보관함구분 (Y: 법인카드영수증, C: 취소사용분, P: 개인사용분)", example = "Y")
  @Pattern(regexp = "^([CPY])$", message = "receiptMoveGu: Y/C/P 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String receiptMoveGu;

  @Schema(description = "영수증 공유자", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String shareUser;

  @Schema(description = "결재상신시 지결일자", example = "")
  @ISODate(message = "glDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String glDate;

  @Schema(description = "결재상신시 제목", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String description;

  // ------------------------------

  @JsonIgnore
  public String getBasicIsoDateStringGlDate() {
    if (this.glDate == null) {
      return null;
    }
    return this.glDate.replaceAll("-", "");
  }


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
  public String getBasicIsoDateStringLastUpdateDate() {
    return this.getLastUpdateDate().format(DateTimeFormatter.BASIC_ISO_DATE);
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    return "FCM-SERVICE";
  }

  // ------------------------------

}
