/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessSaveRequest.java (fcm-service)
 * 설명        : 고정자산 대체처리 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.23 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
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
@Schema(description = "고정자산 대체처리 저장 요청 DTO")
public class FAReplcProcessSaveRequest {

  @Schema(description = "사무소ID", example = "OSE")
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "사업장", example = "HO")
  @NotBlank(message = "orgId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String orgId;

  @Schema(description = "회계일자", example = "2025-01-03")
  @NotBlank(message = "glDate: 필수 입력 항목입니다.")
  @ISODate(message = "glDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  private String glDate;

  @Valid
  @NotEmpty(message = "list: 필수 입력 항목입니다.")
  @Schema(description = "고정자산 대체처리 목록")
  private List<FAReplcProcessSaveData> list;

}
