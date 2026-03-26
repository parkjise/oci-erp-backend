/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistCountResponse.java (fcm-service)
 * 설명        : 환율 등록 중복 조회 응답 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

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
@Schema(description = "환율 등록 중복 조회 응답 DTO")
public class ExRateRegistCountResponse {
  
  @Schema(description = "중복건수", example = "5")
  private Integer dupCnt;
}
