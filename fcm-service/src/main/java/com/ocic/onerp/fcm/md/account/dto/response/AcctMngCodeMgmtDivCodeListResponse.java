/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeMgmtDivCodeListResponse.java (fcm-service)
 * 설명        : 회계관리코드 등록 관리구분 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.response;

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
@Schema(description = "회계관리코드 등록 관리구분코드 목록 응답 DTO")
public class AcctMngCodeMgmtDivCodeListResponse {
  
  @Schema(description = "타입")
  private String type;
}
