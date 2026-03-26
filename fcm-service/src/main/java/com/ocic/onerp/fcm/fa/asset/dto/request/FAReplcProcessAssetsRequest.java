/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessAssetsRequest.java (fcm-service)
 * 설명        : 고정자산 대체처리 자산 등재/취소 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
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
@Schema(description = "고정자산 대체처리 자산 등재/취소 요청 DTO")
public class FAReplcProcessAssetsRequest {

  @Schema(description = "상태 (C: 자산등재, D: 자산취소)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "status: C/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CD])$", message = "status: C/D 중 하나여야 합니다.")
  private String status;

  @Schema(description = "사무소ID", example = "OSE")
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String officeId;

  @Schema(description = "회계일자", example = "2025-01-03")
  @NotBlank(message = "glDate: 필수 입력 항목입니다.")
  @ISODate(message = "glDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  private String glDate;

  @Valid
  @NotEmpty
  @Schema(description = "자산 등재/취소 대상 목록")
  private List<BigDecimal> idList;

}
