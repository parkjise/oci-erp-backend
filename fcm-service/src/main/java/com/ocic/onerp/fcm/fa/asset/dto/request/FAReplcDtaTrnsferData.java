/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferData.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관/이관취소 신청 데이터 DTO
 * 변경이력    :
 * - 2026.01.13 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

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
@Schema(description = "고정자산 대체자료 이관/이관취소 신청 데이터 DTO")
public class FAReplcDtaTrnsferData {

  @Schema(description = "SRC ID", example = "1111")
  @NotBlank(message = "id: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d+)$", message = "id: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String id;

  @Schema(description = "Type", example = "INV")
  @NotBlank(message = "type: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String type;

}
