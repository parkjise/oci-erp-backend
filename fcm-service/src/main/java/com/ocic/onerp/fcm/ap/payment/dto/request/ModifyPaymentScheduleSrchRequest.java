/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ModifyPaymentScheduleSrchRequest.java (fcm-service)
 * 설명        : 지급예정자료수정 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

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
@Schema(description = "지급예정자료수정 검색 요청 DTO")
public class ModifyPaymentScheduleSrchRequest {

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asOfficeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "사업장", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "회계일자 From", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateFr: 필수 입력 항목입니다.")
  @ISODate(message = "asDateFr: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateFr;

  @Schema(description = "회계일자 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateTo: 필수 입력 항목입니다.")
  @ISODate(message = "asDateTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateTo;

  @Schema(description = "지급예정일자 From", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asHopeDateFr: 필수 입력 항목입니다.")
  @ISODate(message = "asHopeDateFr: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asHopeDateFr;

  @Schema(description = "지급예정일자 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asHopeDateTo: 필수 입력 항목입니다.")
  @ISODate(message = "asHopeDateTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asHopeDateTo;

  @Schema(description = "거래처", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asCustNo;

  @Schema(description = "당사조건_일반", example = "N")
  @Pattern(regexp = "^([NY])$", message = "asTermsYn: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asTermsYn;

  @Schema(description = "지급방법", example = "01")
  @StringTrimAndReplcEtyToNull
  private String asCstMthd;

  @Schema(description = "상태", example = "A0")
  @StringTrimAndReplcEtyToNull
  private String asStatus;

  // ------------------------------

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
  public String getBasicIsoDateStringAsHopeDateFr() {
    if (this.asHopeDateFr == null) {
      return null;
    }
    return this.asHopeDateFr.replaceAll("-", "");
  }

  @JsonIgnore
  public String getBasicIsoDateStringAsHopeDateTo() {
    if (this.asHopeDateTo == null) {
      return null;
    }
    return this.asHopeDateTo.replaceAll("-", "");
  }

}
