/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StdFnnrTblatRegistSrchRequest.java (fcm-service)
 * 설명        : 표준재무제표 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import jakarta.validation.constraints.NotBlank;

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
@Schema(description = "표준재무제표 등록 검색 요청 DTO")
public class StdFnnrTblatRegistSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  private String asOfficeId;
  
  @Schema(description = "표준재무제표유형", example = "D100500", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "repType: 필수 입력 항목입니다.")
  private String asRepType;
}
