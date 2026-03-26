/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MessageSearchRequest.java (system-service)
 * 설명        : 다국어 메시지 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageMessageSearchRequest에서 MessageSearchRequest로 변경)
 */
package com.ocic.onerp.system.pgm.lang.message.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 다국어 메시지 검색 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "다국어 메시지 검색 요청 DTO")
public class MessageSearchRequest {

  @Schema(description = "언어 코드", example = "ko")
  private String lang;

  @Schema(description = "메시지 키", example = "MSG_CM_0001")
  private String msgKey;

  @Schema(description = "메시지 내용", example = "저장 성공")
  private String msgContents;

  @Schema(description = "사용여부", example = "Y")
  private String isUse;
}
