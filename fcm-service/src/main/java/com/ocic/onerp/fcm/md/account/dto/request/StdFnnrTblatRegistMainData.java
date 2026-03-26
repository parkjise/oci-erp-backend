/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StdFnnrTblatRegistMainData.java (fcm-service)
 * 설명        : 표준재무제표 등록 메인 데이터 DTO
 * 변경이력    :
 * - 2025.12.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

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
@Schema(description = "표준재무제표 등록 메인 데이터 DTO")
public class StdFnnrTblatRegistMainData {

  @Schema(description = "행 상태 (C: 생성, U: 수정)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U 중 하나여야 합니다.")
  @Pattern(regexp = "^([CU])$", message = "rowStatus: C/U 중 하나여야 합니다.")
  private String rowStatus;
  
  @Schema(description = "표준재무제표유형", example = "D100500", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "repType: 필수 입력 항목입니다.")
  private String repType;
  
  @Schema(description = "코드", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "repCde: 필수 입력 항목입니다.")
  private String repCde;

  @Schema(description = "표준계정코드")
  private String accCdeN;

  @Schema(description = "표준계정코드명")
  private String accNmeN;
  
  @Schema(description = "출력명")
  private String accOutNme;
  
  @Schema(description = "사용여부", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "useYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String useYn;
}
