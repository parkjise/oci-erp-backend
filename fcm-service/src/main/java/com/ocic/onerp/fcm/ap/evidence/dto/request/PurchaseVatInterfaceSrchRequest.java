/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceSrchRequest.java (fcm-service)
 * 설명        : 매입부가세 연동 사용 내역 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.24 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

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
@Schema(description = "매입부가세 연동 사용 내역 검색 요청 DTO")
public class PurchaseVatInterfaceSrchRequest {

  @Schema(description = "세금계산서 발행일 From", example = "2025-12-01", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateFr: 필수 입력 항목입니다.")
  @ISODate(message = "asDateFr: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateFr;

  @Schema(description = "세금계산서 발행일 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asDateTo: 필수 입력 항목입니다.")
  @ISODate(message = "asDateTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateTo;

  @Schema(description = "종사업장", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "수신자", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asUser;

  @Schema(description = "거래처", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asCustNo;

  @Schema(description = "지결작성여부", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "asInvYn: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asInvYn;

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

}
