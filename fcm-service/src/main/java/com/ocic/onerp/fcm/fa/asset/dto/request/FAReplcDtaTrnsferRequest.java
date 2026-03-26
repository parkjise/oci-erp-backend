/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferRequest.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관/취소 요청 DTO
 * 변경이력    :
 * - 2026.01.07 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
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
@Schema(description = "고정자산 대체자료 이관/취소 요청 DTO")
public class FAReplcDtaTrnsferRequest {

  @Schema(description = "상태 (I: 이관, C: 이관취소)", example = "I", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "status: I/C 중 하나여야 합니다.")
  @Pattern(regexp = "^([CI])$", message = "status: I/C 중 하나여야 합니다.")
  private String status;

  @Schema(description = "사무소ID", example = "OSE")
  @NotBlank(message = "asOfficeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "사업장", example = "HO")
  @StringTrimAndReplcEtyToNull
  private String asOrgId;

  @Schema(description = "회계(출고)일자 To", example = "2025-12-31", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asToDate: 필수 입력 항목입니다.")
  @ISODate(message = "asToDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  @StringTrimAndReplcEtyToNull
  private String asToDate;

  @Valid
  @NotEmpty
  @Schema(description = "이관/취소 대상 목록")
  private List<FAReplcDtaTrnsferData> list;

}
