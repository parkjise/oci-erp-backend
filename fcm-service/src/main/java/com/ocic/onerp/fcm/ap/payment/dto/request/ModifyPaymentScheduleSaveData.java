/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ModifyPaymentScheduleSaveData.java (fcm-service)
 * 설명        : 지급예정자료수정 저장 데이터 DTO
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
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
@Schema(description = "지급예정자료수정 저장 데이터 DTO")
public class ModifyPaymentScheduleSaveData {

  @Schema(description = "지결회사", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "mkOfficeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String mkOfficeId;

  @Schema(description = "지결부서", example = "111", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "mkDeptPayCertf: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String mkDeptPayCertf;

  @Schema(description = "지결년월", example = "20250101", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "mkDatePayCertf: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String mkDatePayCertf;

  @Schema(description = "지결번호", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "serPayCertf: 필수 입력 항목입니다.")
  private BigDecimal serPayCertf;

  @Schema(description = "지급방법", example = "01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "cstPayMthd: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String cstPayMthd;

  @Schema(description = "지급조건", example = "당사조건_익월20일", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "paymentTerms: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String paymentTerms;

  @Schema(description = "지급희망일", example = "2025-01-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "payHopeDate: 필수 입력 항목입니다.")
  @ISODate(message = "payHopeDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String payHopeDate;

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

  public LocalDate getDatePayHopeDate() {
    if (this.payHopeDate == null) {
      return null;
    }
    return LocalDate.parse(this.payHopeDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

}
