/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistInitResponse.java (fcm-service)
 * 설명        : 회계기간 등록 초기화 응답 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Schema(description = "회계기간 등록 초기화 응답 DTO")
public class AcctPdRegistInitResponse {

  @JsonIgnore
  private Long count;
  
  @Schema(description = "결과", example = "Y")
  private String result;
  
  @Schema(description = "최소연도", example = "2020")
  private String min;
  
  @Schema(description = "최대연도", example = "2025")
  private String max;
}

