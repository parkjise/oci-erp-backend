/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeSrchRequest.java (fcm-service)
 * 설명        : 회계관리코드 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import jakarta.validation.constraints.NotBlank;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@Schema(description = "회계관리코드 등록 검색 요청 DTO")
public class AcctMngCodeSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "모듈", example = "GL")
  @NotBlank(message = "asModule: 필수 입력 항목입니다.")
  private String asModule;
  
  @Schema(description = "타입", example = "ACCMNG")
  @NotBlank(message = "asType: 필수 입력 항목입니다.")
  private String asType;
  
  @Schema(description = "코드", example = "")
  private String asCode;
}
