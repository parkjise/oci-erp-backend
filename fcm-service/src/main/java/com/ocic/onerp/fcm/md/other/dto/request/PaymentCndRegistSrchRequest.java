/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCndRegistSrchRequest.java (fcm-service)
 * 설명        : 지급조건 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import jakarta.validation.constraints.Pattern;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "지급조건 등록 검색 요청 DTO")
public class PaymentCndRegistSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  private String asOfficeId;
  
  @Schema(description = "구분 (A: AR, B: AP, C: CM)", example = "A", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  private String asType;
  
  @Schema(description = "사용여부", example = "Y", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @Pattern(regexp = "^([NY])$", message = "asUseYn: Y/N 중 하나여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asUseYn;

  @Schema(description = "Terms Code", example = "1", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @StringTrimAndReplcEtyToNull
  private String asTermsCode;

  public String getAsLikeTermsCode() {
    if (this.asTermsCode == null) {
      return null;
    }
    return String.format("%%%s%%", this.asTermsCode);
  }
}
