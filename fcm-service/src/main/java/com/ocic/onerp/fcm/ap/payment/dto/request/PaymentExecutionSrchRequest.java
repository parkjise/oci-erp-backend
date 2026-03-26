/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentExecutionSrchRequest.java (fcm-service)
 * 설명        : 자금집행내역 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.05 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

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
@Schema(description = "자금집행내역 검색 요청 DTO")
public class PaymentExecutionSrchRequest {

  @Schema(description = "사업장", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "통화", example = "KRW", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asCurr: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asCurr;

  @Schema(description = "일자 From", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateFr: 필수 입력 항목입니다.")
  @ISODate(message = "asDateFr: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateFr;

  @Schema(description = "일자 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateTo: 필수 입력 항목입니다.")
  @ISODate(message = "asDateTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateTo;

  @Schema(description = "미지급금/매입채무", example = "미지급금")
  @Pattern(regexp = "^(미지급금|매입채무)$", message = "asCrAcct: 미지급금/매입채무 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asCrAcct;

  @Schema(description = "계좌", example = "1111")
  @StringTrimAndReplcEtyToNull
  private String asAcctNbr;

  @Schema(description = "TR전표포함", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "asTrChk: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asTrChk;

  @Schema(description = "Pay Group", example = "[\"chk14\"]")
  private List<String> asPayGroup;

  // ------------------------------

  @JsonIgnore
  public LocalDate getDateAsDateFr() {
    if (this.asDateFr == null) {
      return null;
    }
    return LocalDate.parse(this.asDateFr, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  @JsonIgnore
  public LocalDate getDateAsDateTo() {
    if (this.asDateTo == null) {
      return null;
    }
    return LocalDate.parse(this.asDateTo, DateTimeFormatter.ISO_LOCAL_DATE)
        .plusDays(1L);
  }

  @JsonIgnore
  public String getBasicIsoDateStringAsDateFr() {
    if (this.asDateFr == null) {
      return null;
    }
    return this.asDateFr.replaceAll("-", "");
  }

  @JsonIgnore
  public String getBasicIsoDateStringAsDateTo() {
    if (this.asDateTo == null) {
      return null;
    }
    return this.asDateTo.replaceAll("-", "");
  }

  @JsonIgnore
  public String getLikeAsAcctNbr() {
    if (this.asAcctNbr == null) {
      return null;
    }
    return "%" + this.asAcctNbr + "%";
  }

  @JsonIgnore
  public String getAsAllPayGroup() {
    if (this.getAsPayGroup() == null) {
      return null;
    }
    if (this.getAsPayGroup().contains("all")) {
      return "Y";
    }
    return null;
  }

  @JsonIgnore
  public List<String> getAsCstPayMthdList() {
    if (this.asPayGroup == null) {
      return Collections.emptyList();
    }
    ArrayList<String> result = new ArrayList<>(14);
    for (String chk : this.asPayGroup) {
      if (!"all".equals(chk)) {
        result.add(chk);
      }
    }
    return result;
  }
}
