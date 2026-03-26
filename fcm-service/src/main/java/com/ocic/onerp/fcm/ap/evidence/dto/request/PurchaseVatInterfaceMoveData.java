/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceMoveData.java (fcm-service)
 * 설명        : 매입부가세 연동 사용내역 이동 데이터 DTO
 * 변경이력    :
 * - 2026.02.24 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "매입부가세 연동 사용내역 저장 데이터 DTO")
public class PurchaseVatInterfaceMoveData {

  @Schema(description = "보관함 (Y: 사용, N: 취소)", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "enabledFlag: Y/N 중 하나여야 합니다.")
  @Pattern(regexp = "^([NY])$", message = "enabledFlag: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String enabledFlag;

  @Schema(description = "ID", example = "20250504OSE100000053325", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "invSeq: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String invSeq;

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
