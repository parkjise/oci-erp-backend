package com.ocic.onerp.tr.notes.notespayable.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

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
public class NotePayableSlipRegistSlipRequest {

  @Schema(description = "종류 (C: 전표생성, D: 전표취소)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "type: C/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CD])$", message = "type: C/D 중 하나여야 합니다.")
  private String type;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "일자", example = "2025-01-01")
  @ISODate(message = "glDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String glDate;

  @JsonIgnore
  public LocalDate getDateGlDate() {
    if (this.glDate == null) {
      return null;
    }
    return LocalDate.parse(this.glDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Builder.Default
  @NotEmpty
  private List<Long> idList = new ArrayList<>();

  // 전표생성 후 생성된 전표 ID
  @JsonIgnore
  private BigDecimal slpHeaderId;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  private String lastUpdatedBy;

  @JsonIgnore
  private String terminalId;

  @JsonIgnore
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  public String getBasicIsoDateStringLastUpdateDate() {
    return this.getLastUpdateDate().format(DateTimeFormatter.BASIC_ISO_DATE);
  }

  @JsonIgnore
  public String getProgramId() {
    return "FCM-SERVICE";
  }

  // ------------------------------

}
