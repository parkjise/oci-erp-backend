/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StdFnnrTblatRegistDetailData.java (fcm-service)
 * 설명        : 표준재무제표 등록 상세 데이터 DTO
 * 변경이력    :
 * - 2025.12.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Schema(description = "표준재무제표 등록 상세 데이터 DTO")
public class StdFnnrTblatRegistDetailData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "ID", example = "Number")
  @Pattern(regexp = "^(\\d{1,18})$", message = "id: 18자리 이하의 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String id;

  @Schema(description = "표준재무제표유형", example = "D100500")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String repType;

  @Schema(description = "코드")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String repCde;

  @Schema(description = "계정 From")
  private String onerpAccCdeF;

  @Schema(description = "계정 To")
  private String onerpAccCdeT;

  // ------------------------------

  @JsonIgnore
  public Long getLongId() {
    if (this.id == null) {
      return null;
    }
    return Long.valueOf(this.id);
  }
}
