/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MessageController.java (system-service)
 * 설명        : 다국어 메시지 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 * - 2025.12.01 : ckkim (LanguageMessageController에서 MessageController로 변경)
 */
package com.ocic.onerp.system.pgm.lang.message.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.lang.message.dto.MessageDto;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.pgm.lang.message.dto.request.MessageSearchRequest;
import com.ocic.onerp.system.pgm.lang.message.dto.request.MessageSaveRequest;
import com.ocic.onerp.system.pgm.lang.message.service.MessageService;
import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * 다국어 메시지 관리 API
 */
@Tag(name = "다국어 메시지 관리", description = "다국어 메시지 관리 API")
@Slf4j
@RestController
@RequestMapping("/system/pgm/lang/message")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class MessageController {

  private final MessageService messageService;

  // ========== 조회 ==========
  /**
   * 검색 조건에 따른 다국어 메시지 목록 조회 (페이징 포함)
   */
  @Operation(summary = "메시지 목록 조회", description = "검색 조건에 따른 다국어 메시지 목록을 조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<MessageDto>>> searchMessages(
      @Parameter(description = "언어 코드", example = "ko") @RequestParam(value = "lang", required = false) String lang,
      @Parameter(description = "메시지 키", example = "MSG_CM_0001") @RequestParam(value = "msgKey", required = false) String msgKey,
      @Parameter(description = "메시지 내용", example = "저장 성공") @RequestParam(value = "msgContents", required = false) String msgContents) {
    MessageSearchRequest request = MessageSearchRequest.builder()
        .lang(lang)
        .msgKey(msgKey)
        .msgContents(msgContents)
        .build();
    List<MessageDto> response = messageService.searchMessageList(request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 다국어 메시지 상세 조회
   */
  @Operation(summary = "메시지 상세 조회", description = "특정 다국어 메시지의 상세 정보를 조회합니다.")
  @GetMapping("/{lang}/{msgKey}")
  public ResponseEntity<ApiResponse<MessageDto>> getMessageByKey(
      @Parameter(in = ParameterIn.PATH, description = "언어 코드", example = "ko", required = true) @PathVariable("lang") String lang,
      @Parameter(in = ParameterIn.PATH, description = "메시지 키", example = "MSG_CM_0001", required = true) @PathVariable("msgKey") String msgKey) {
    MessageDto message = messageService.selectMessageByKey(lang, msgKey);
    return ResponseEntity.ok(ApiResponse.success(message));
  }

  // ========== 저장 ==========
  /**
   * 다국어 메시지 저장 (추가/수정/삭제)
   */
  @Operation(summary = "메시지 저장", description = "다국어 메시지를 추가, 수정, 삭제합니다.")
  @PostMapping
  public ResponseEntity<ApiResponse<SaveResponse>> saveMessage(
      @Valid @RequestBody MessageSaveRequest request) {
    SaveResponse response = messageService.saveMessage(request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }
}
