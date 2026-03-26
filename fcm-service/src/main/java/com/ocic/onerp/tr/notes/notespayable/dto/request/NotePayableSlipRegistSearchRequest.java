package com.ocic.onerp.tr.notes.notespayable.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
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
public class NotePayableSlipRegistSearchRequest {

  @Schema(description = "사무소ID", example = "OSE")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "사업부", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "결제일자 From", example = "2025-12-01")
  @ISODate(message = "asFrDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asFrDate;

  @JsonIgnore
  public LocalDate getDateAsFrDate() {
    if (this.asFrDate == null) {
      return null;
    }
    return LocalDate.parse(this.asFrDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @Schema(description = "결제일자 To", example = "2025-12-31")
  @ISODate(message = "asToDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asToDate;

  @JsonIgnore
  public LocalDate getDateAsToDate() {
    if (this.asToDate == null) {
      return null;
    }
    return LocalDate.parse(this.asToDate, DateTimeFormatter.ISO_LOCAL_DATE)
        .plusDays(1L);
  }

  @Schema(description = "어음번호", example = "NOTE-2026-001")
  @StringTrimAndReplcEtyToNull
  private String asNoteNum;

  @JsonIgnore
  public String getLikeAsNoteNum() {
    if (this.asNoteNum == null) {
      return null;
    }
    return "%" + this.asNoteNum + "%";
  }

  @Schema(description = "매입/미지급", example = "매입")
  @StringTrimAndReplcEtyToNull
  private String asDocument;

  @Schema(description = "거래처", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asCustno;

}
