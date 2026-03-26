/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceSrchRequest.java (fcm-service)
 * 설명        : 법인카드 연동 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDate;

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
@Schema(description = "법인카드 연동 검색 요청 DTO")
public class CorpCardInterfaceSrchRequest {

  @JsonIgnore
  private String currentUser;
  @JsonIgnore
  private String currentUserOfficeId;

  @Schema(description = "구분 (N: 일반 조회, Y: 결재상신용 조회)", example = "N", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asGu: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "asGu: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asGu;

  @Schema(description = "보관함구분 (Y: 법인카드영수증, C: 취소사용분, P: 개인사용분)", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @Pattern(regexp = "^([CPY])$", message = "asMoveGu: Y/C/P 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asMoveGu;

  @Schema(description = "승인기간 From", example = "2025-12-01")
  @ISODate(message = "asDateFr: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateFr;

  @JsonIgnore
  public String getBasicIsoDateStringAsDateFr() {
    if (this.asDateFr == null) {
      return null;
    }
    return this.asDateFr.replaceAll("-", "");
  }

  @Schema(description = "승인기간 To", example = "2025-12-31")
  @ISODate(message = "asDateTo: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asDateTo;

  @JsonIgnore
  public String getBasicIsoDateStringAsDateTo() {
    if (this.asDateTo == null) {
      return null;
    }
    return this.asDateTo.replaceAll("-", "");
  }

  @Schema(description = "카드번호", example = "1111-1111-1111-1111")
  @StringTrimAndReplcEtyToNull
  private String asCardNo;

  @JsonIgnore
  public String getOnlyNumberAsCardNo() {
    if (this.asCardNo == null) {
      return null;
    }
    return this.asCardNo.replaceAll("-", "");
  }

  @Schema(description = "카드사용자", example = "11111")
  @StringTrimAndReplcEtyToNull
  private String asCardUser;

  @Schema(description = "사용부서", example = "111")
  @StringTrimAndReplcEtyToNull
  private String asCardDept;

  @Schema(description = "결재상태", example = "3")
  @StringTrimAndReplcEtyToNull
  private String asCdStatus;

  @Schema(description = "사용처", example = "")
  @StringTrimAndReplcEtyToNull
  private String asStore;

  @JsonIgnore
  public String getLikeAsStore() {
    if (this.asStore == null) {
      return null;
    }
    return String.format("%%%s%%", this.asStore);
  }

  @Schema(description = "카드별칭", example = "")
  @StringTrimAndReplcEtyToNull
  private String asCardAlias;

  @JsonIgnore
  public String getLikeAsCardAlias() {
    if (this.asCardAlias == null) {
      return null;
    }
    return String.format("%%%s%%", this.asCardAlias);
  }

  @Schema(description = "결재상신용 ACCRD_APV_ID", example = "11111")
  private BigDecimal asAccrdApvId;

  @JsonIgnore
  public LocalDate getToday() {
    return LocalDate.now();
  }

}
