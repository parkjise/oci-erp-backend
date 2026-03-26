/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CommonExceptionProcessor.java
 * 설명        : REST API 예외 처리에 대한 공통 로직을 담는 클래스.
 *               각 서비스의 GlobalExceptionHandler에서 위임받아 사용합니다.
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.exception;

import java.util.Arrays;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component; // Component 어노테이션 추가

import com.ocic.onerp.common.message.CommonMessageService;
import com.ocic.onerp.common.response.ApiResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class CommonExceptionProcessor {

  private final CommonMessageService messageService;

  /**
   * <pre>
   * 1. MethodName : handleOnerpBizExceptionAsApiResponse
   * 2. Description: {@link OnerpBizException} 타입의 예외를 처리하여 ApiResponse 형태로 반환하는 공통 로직.
   * </pre>
   * 
   * @param ex 발생한 OnerpBizException
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  public ResponseEntity<ApiResponse<Void>> handleOnerpBizExceptionAsApiResponse(
      OnerpBizException ex) {
    logOnerpBizException(ex);
    String message;
    if (ex.getErrorCode() == ErrorCode.DEFAULT_BIZ_ERROR && ex.getArgs() != null
        && ex.getArgs().length > 0 && ex.getArgs()[0] instanceof String) {
      // 서비스에서 전달한 메시지 키를 우선 사용
      String messageKey = (String) ex.getArgs()[0];
      Object[] remainingArgs =
          ex.getArgs().length > 1 ? Arrays.copyOfRange(ex.getArgs(), 1, ex.getArgs().length) : null;
      
      // 통일된 방식: @COMBINE 형식으로 처리
      // 프리픽스 메시지키(MSG_CM_PFX_****)는 자동으로 감지하여 처리
      if (messageKey.startsWith("@COMBINE:")) {
        message = processCombinedMessages(messageKey, remainingArgs);
      } else {
        message = messageService.getMessage(messageKey, remainingArgs, null);
      }
      
      return new ResponseEntity<>(ApiResponse.fail(ErrorCode.DEFAULT_BIZ_ERROR.getCode(), message),
          ErrorCode.DEFAULT_BIZ_ERROR.getHttpStatus());
    } else {
      message = messageService.getMessage(ex.getErrorCode().getMessageKey(), ex.getArgs(), null);
      return new ResponseEntity<>(ApiResponse.fail(ex.getErrorCode().getCode(), message),
          ex.getErrorCode().getHttpStatus());
    }
  }

  /**
   * <pre>
   * 1. MethodName : processCombinedMessages
   * 2. Description: 통일된 방식으로 메시지를 조합하여 처리합니다.
   *                 "@COMBINE:{messageKey1}:{messageKey2}" 또는 "@COMBINE:{messageKey1}:" 형식을 지원합니다.
   *                 
   *                 프리픽스 메시지키(MSG_CM_PFX_****)는 자동으로 감지하여 처리합니다.
   *                 - 메시지키1이 MSG_CM_PFX_로 시작하면 프리픽스로 인식
   *                 - 메시지키1의 인자에 행 번호가 포함되어 있으면 프리픽스 메시지로 처리
   *                 - 메시지키2가 있으면 두 메시지를 결합, 없으면 메시지1만 사용
   * </pre>
   * 
   * @param combinedKey 조합된 메시지 키
   * @param messageArgs 메시지에 전달될 인자들 [messageArgs1[], messageArgs2[]]
   * @return 최종 메시지 문자열
   */
  private String processCombinedMessages(String combinedKey, Object[] messageArgs) {
    try {
      // "@COMBINE:{messageKey1}:{messageKey2}" 또는 "@COMBINE:{messageKey1}:" 형식 파싱
      if (!combinedKey.startsWith("@COMBINE:")) {
        return messageService.getMessage(combinedKey, messageArgs, null);
      }
      
      String content = combinedKey.substring(9); // "@COMBINE:" 제거
      String[] parts = content.split(":", 2);
      
      if (parts.length < 1 || parts[0].isEmpty()) {
        log.warn("Invalid combined message format: {}", combinedKey);
        return messageService.getMessage(combinedKey, messageArgs, null);
      }
      
      String messageKey1 = parts[0];
      String messageKey2 = parts.length > 1 && !parts[1].isEmpty() ? parts[1] : null;
      
      // 인자 추출: [messageArgs1[], messageArgs2[]]
      Object[] args1 = null;
      Object[] args2 = null;
      if (messageArgs != null && messageArgs.length >= 2) {
        if (messageArgs[0] instanceof Object[]) {
          args1 = (Object[]) messageArgs[0];
        }
        if (messageArgs[1] instanceof Object[]) {
          args2 = (Object[]) messageArgs[1];
        }
      }
      
      // 첫 번째 메시지 조회
      String message1 = messageService.getMessage(messageKey1, args1, null);
      
      // 메시지키2가 있으면 두 메시지 결합, 없으면 메시지1만 반환
      if (messageKey2 != null && !messageKey2.isEmpty()) {
        // 두 번째 메시지 조회
        String message2 = messageService.getMessage(messageKey2, args2, null);
        // 두 메시지를 공백으로 결합
        return message1 + " " + message2;
      } else {
        // 메시지1만 반환
        return message1;
      }
    } catch (Exception e) {
      log.warn("Failed to process combined messages: {}", combinedKey, e);
      return messageService.getMessage(combinedKey, messageArgs, null);
    }
  }

  /**
   * OnerpBizException 로깅 (스택 트레이스 3줄로 제한, MDC 사용)
   */
  private void logOnerpBizException(OnerpBizException ex) {
    try {
      org.slf4j.MDC.put("exceptionType", ex.getClass().getName());
      org.slf4j.MDC.put("errorCode", ex.getErrorCode() != null ? ex.getErrorCode().getCode() : "UNKNOWN");
      org.slf4j.MDC.put("action", "BIZ_EXCEPTION");
      org.slf4j.MDC.put("module", "EXCEPTION_HANDLER");
      
      String message = ex.getMessage();
      StackTraceElement[] stackTrace = ex.getStackTrace();
      int maxLines = Math.min(3, stackTrace.length);

      StringBuilder logMessage = new StringBuilder("OnerpBizException: ").append(message);
      if (maxLines > 0) {
        logMessage.append("\n\tat ").append(stackTrace[0].toString());
        for (int i = 1; i < maxLines; i++) {
          logMessage.append("\n\tat ").append(stackTrace[i].toString());
        }
      }
      // 비즈니스 예외는 예상된 오류이므로 WARN 레벨로 로깅
      log.warn(logMessage.toString());
    } finally {
      org.slf4j.MDC.clear();
    }
  }


  /**
   * <pre>
   * 1. MethodName : processGeneralExceptionAsApiResponse
   * 2. Description: 예상치 못한 모든 일반 예외를 처리하여 ApiResponse 형태로 반환하는 공통 로직.
   *                 일관성 향상을 위해 추가된 메서드입니다.
   * </pre>
   * 
   * @param ex 발생한 일반 예외
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  public ResponseEntity<ApiResponse<Void>> processGeneralExceptionAsApiResponse(Exception ex) {
    try {
      org.slf4j.MDC.put("exceptionType", ex.getClass().getName());
      org.slf4j.MDC.put("errorCode", ErrorCode.SYSTEM_ERROR.getCode());
      org.slf4j.MDC.put("action", "SYSTEM_EXCEPTION");
      org.slf4j.MDC.put("module", "EXCEPTION_HANDLER");
      
      log.error("Unhandled Exception: {}", ex.getMessage(), ex);
    } finally {
      org.slf4j.MDC.clear();
    }
    
    String message = messageService.getMessage(ErrorCode.SYSTEM_ERROR.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.SYSTEM_ERROR.getCode(), message),
        HttpStatus.INTERNAL_SERVER_ERROR);
  }
}
