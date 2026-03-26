/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessMergeRequest.java (fcm-service)
 * 설명        : 고정자산 대체처리 병합 생성/취소 요청 DTO
 * 변경이력    :
 * - 2026.02.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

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
@Schema(description = "고정자산 대체처리 병합 생성/취소 요청 DTO")
public class FAReplcProcessMergeRequest {

  @Schema(description = "상태 (C: 병합생성, D: 병합취소)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "status: C/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CD])$", message = "status: C/D 중 하나여야 합니다.")
  private String status;

  @Schema(description = "사무소ID", example = "OSE")
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String officeId;

  @Schema(description = "사업장", example = "HO")
  @NotBlank(message = "orgId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String orgId;

  @Schema(description = "병합대상", example = "1111")
  @NotBlank(message = "mergedCode: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d+)$", message = "mergedCode: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String mergedCode;

  @Valid
  @NotEmpty
  @Schema(description = "병합 생성 대상 목록")
  private List<BigDecimal> idList;

}
