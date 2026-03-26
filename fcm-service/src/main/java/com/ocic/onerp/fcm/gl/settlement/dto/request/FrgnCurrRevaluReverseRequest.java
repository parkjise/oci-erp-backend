/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluReverseRequest.java (fcm-service)
 * 설명        : 외화평가 Reverse 요청 DTO
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@Schema(description = "외화평가 Reverse 요청 DTO")
public class FrgnCurrRevaluReverseRequest {
  
  //모든 필드에 @JsonProperty 추가 사유: 필드명이 소문자로 시작하여 Swagger에서 첫 글자가 소문자로 표시되는 문제를 방지하기 위해 명시적으로 JSON 필드명을 지정합니다.
  @Schema(name = "pSlipId", description = "전표ID", example = "12345")
  @JsonProperty("pSlipId")
  private String pSlipId;
  
  @Schema(name = "pRevGlDate", description = "Reverse 회계일자", example = "20260101")
  @JsonProperty("pRevGlDate")
  private String pRevGlDate;
  
  @Schema(name = "pUserId", description = "사용자ID", example = "USER001")
  @JsonProperty("pUserId")
  private String pUserId;
  
  @Schema(name = "pProgramId", description = "프로그램ID", example = "FCM-SERVICE")
  @JsonProperty("pProgramId")
  private String pProgramId;
  
  @Schema(name = "pTerminalId", description = "터미널ID", example = "LOCAL")
  @JsonProperty("pTerminalId")
  private String pTerminalId;
}

