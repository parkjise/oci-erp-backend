/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MessageSaveRequest.java (system-service)
 * 설명        : 다국어 메시지 저장 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageMessageSaveRequest에서 MessageSaveRequest로 변경)
 */
package com.ocic.onerp.system.pgm.lang.message.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 다국어 메시지 저장 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "다국어 메시지 저장 요청 DTO")
public class MessageSaveRequest {

  @Schema(description = "저장할 메시지 목록")
  private List<MessageItem> messages;

  @Data
  @Builder
  @NoArgsConstructor
  @AllArgsConstructor
  @Schema(description = "다국어 메시지 항목")
  public static class MessageItem {

    @Schema(description = "행 상태 (C: 추가, U: 수정, D: 삭제)", example = "C")
    private String rowStatus;

    @NotBlank(message = "언어 코드는 필수입니다.")
    @Schema(description = "언어 코드", example = "ko", required = true)
    private String lang;

    @NotBlank(message = "메시지 키는 필수입니다.")
    @Schema(description = "메시지 키", example = "MSG_CM_0001", required = true)
    private String msgKey;

    @NotBlank(message = "메시지 내용은 필수입니다.")
    @Schema(description = "메시지 내용", example = "저장 성공", required = true)
    private String msgContents;

    @Schema(description = "아이콘 타입", example = "INFO")
    private String msgIconType;

    @Schema(description = "메시지 버튼 타입", example = "OK")
    private String msgButtonType;

    @Schema(description = "사용여부", example = "Y")
    private String isUse;

    @Schema(description = "원본 언어 코드 (수정 시 사용)")
    private String oriLang;

    @Schema(description = "원본 메시지 키 (수정 시 사용)")
    private String oriMsgKey;
  }
}

