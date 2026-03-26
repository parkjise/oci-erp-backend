/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistCopyNextYearResponse.java (fcm-service)
 * 설명        : 회계기간 등록 다음연도 복사 응답 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@Schema(description = "회계기간 등록 다음연도 복사 응답 DTO")
public class AcctPdRegistCopyNextYearResponse {
  
  @Schema(description = "결과건수", example = "12")
  private Integer resultCount;
}

