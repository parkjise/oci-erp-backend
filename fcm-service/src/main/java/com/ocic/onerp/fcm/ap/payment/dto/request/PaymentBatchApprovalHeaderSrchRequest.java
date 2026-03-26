/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchApprovalHeaderSrchRequest.java (fcm-service)
 * 설명        : 지급처리일괄결재 헤더 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "지급처리일괄결재 헤더 검색 요청 DTO")
public class PaymentBatchApprovalHeaderSrchRequest {

  @Schema(description = "법인ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asOfficeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "사업장", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "지급일자 From", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateFr: 필수 입력 항목입니다.")
  @ISODate(message = "asDateFr: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateFr;

  @Schema(description = "지급일자 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateTo: 필수 입력 항목입니다.")
  @ISODate(message = "asDateTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateTo;

  @Schema(description = "통화", example = "KRW", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asCurr: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asCurr;

  @Schema(description = "거래처", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asCustNo;

  @Schema(description = "지급번호", example = "12345")
  private Long asPaymentId;

  @Schema(description = "상태", example = "3")
  @StringTrimAndReplcEtyToNull
  private String asStatus;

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


}
