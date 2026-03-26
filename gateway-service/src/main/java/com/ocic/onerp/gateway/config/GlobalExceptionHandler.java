/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GlobalExceptionHandler.java (gateway-service)
 * 설명        : REST API에서 발생하는 모든 예외를 전역적으로 처리하는 핸들러 (gateway-service 전용 - WebFlux 기반)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.gateway.config;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.server.ServerWebExchange;
import java.net.ConnectException;

import com.ocic.onerp.common.exception.CommonExceptionProcessor;
import com.ocic.onerp.common.message.CommonMessageService;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.ApiResponse;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

  private final CommonExceptionProcessor commonExceptionProcessor;
  private final CommonMessageService messageService;

  /**
   * <pre>
   * 1. MethodName : handleOnerpBizException
   * 2. Description: {@link OnerpBizException} 타입의 예외를 처리합니다.
   *                 common-lib의 CommonExceptionProcessor로 위임합니다.
   * </pre>
   * 
   * @param ex 발생한 OnerpBizException
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(OnerpBizException.class)
  public ResponseEntity<ApiResponse<Void>> handleOnerpBizException(OnerpBizException ex) {
    return commonExceptionProcessor.handleOnerpBizExceptionAsApiResponse(ex);
  }

  /**
   * <pre>
   * 1. MethodName : handleAccessDeniedException
   * 2. Description: Spring Security의 {@link AccessDeniedException}를 처리합니다.
   *                 인증은 되었지만 권한이 없는 경우 HTTP 상태 코드 403 Forbidden을 반환합니다.
   * </pre>
   * 
   * @param ex 발생한 AccessDeniedException
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(AccessDeniedException.class)
  public ResponseEntity<ApiResponse<Void>> handleAccessDeniedException(AccessDeniedException ex) {
    // 403 권한 오류는 예상된 오류이므로 WARN 레벨로 로깅
    log.warn("AccessDeniedException: {}", ex.getMessage());
    String msg = messageService.getMessage(ErrorCode.ACCESS_DENIED.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.ACCESS_DENIED.getCode(), msg),
        HttpStatus.FORBIDDEN);
  }

  /**
   * <pre>
   * 1. MethodName : handleHttpClientErrorException
   * 2. Description: HTTP 클라이언트 오류 (4xx 에러)를 처리합니다.
   * </pre>
   * 
   * @param ex 발생한 HttpClientErrorException
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(HttpClientErrorException.class)
  public ResponseEntity<ApiResponse<Void>> handleHttpClientErrorException(
      HttpClientErrorException ex) {
    // 4xx 클라이언트 오류는 예상된 오류이므로 WARN 레벨로 로깅
    log.warn("HttpClientErrorException: {} (Status: {})", ex.getMessage(), ex.getStatusCode());
    String msg = messageService.getMessage(ErrorCode.REMOTE_SERVICE_ERROR.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.REMOTE_SERVICE_ERROR.getCode(), msg),
        ex.getStatusCode());
  }

  /**
   * <pre>
   * 1. MethodName : handleResponseStatusException
   * 2. Description: WebFlux의 {@link ResponseStatusException}을 처리합니다.
   * </pre>
   * 
   * @param ex 발생한 ResponseStatusException
   * @param exchange ServerWebExchange 객체
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(ResponseStatusException.class)
  public ResponseEntity<ApiResponse<Void>> handleResponseStatusException(ResponseStatusException ex,
      ServerWebExchange exchange) {
    // 4xx 오류는 예상된 오류이므로 WARN 레벨로 로깅, 5xx는 ERROR
    if (ex.getStatusCode().is4xxClientError()) {
      log.warn("ResponseStatusException: {} (Path: {}, Status: {})", ex.getReason(),
          exchange.getRequest().getPath(), ex.getStatusCode());
    } else {
      log.error("ResponseStatusException: {} (Path: {}, Status: {})", ex.getReason(),
          exchange.getRequest().getPath(), ex.getStatusCode(), ex);
    }
    String message = ex.getReason() != null ? ex.getReason()
        : messageService.getMessage(ErrorCode.INVALID_INPUT.getMessageKey());
    return new ResponseEntity<>(
        ApiResponse.fail(String.valueOf(ex.getStatusCode().value()), message), ex.getStatusCode());
  }

  /**
   * <pre>
   * 1. MethodName : handleConnectException
   * 2. Description: 백엔드 서비스 연결 실패 시 발생하는 예외를 처리합니다.
   *                 서비스가 실행되지 않았거나 네트워크 문제일 수 있습니다.
   * </pre>
   * 
   * @param ex 발생한 ConnectException
   * @param exchange ServerWebExchange 객체
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(ConnectException.class)
  public ResponseEntity<ApiResponse<Void>> handleConnectException(ConnectException ex,
      ServerWebExchange exchange) {
    // 연결 오류는 서비스 상태 문제이므로 ERROR 레벨로 로깅
    log.error("Connection error: {} (Path: {}) - Backend service may not be running", ex.getMessage(),
        exchange.getRequest().getPath(), ex);
    
    String msg = messageService.getMessage(ErrorCode.GATEWAY_ERROR.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.GATEWAY_ERROR.getCode(), msg),
        HttpStatus.BAD_GATEWAY);
  }


  /**
   * <pre>
   * 1. MethodName : handleGeneralException
   * 2. Description: 예상치 못한 모든 일반 예외를 처리합니다.
   *                 CommonExceptionProcessor로 위임하여 처리하고, 결과를 ApiResponse 형태로 래핑합니다.
   *                 연결 관련 예외도 여기서 처리합니다.
   * </pre>
   * 
   * @param ex 발생한 일반 예외
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiResponse<Void>> handleGeneralException(Exception ex) {
    // Netty의 연결 오류 감지 (클래스 이름으로 확인)
    if (ex.getClass().getSimpleName().contains("ConnectException") || 
        (ex.getCause() != null && ex.getCause() instanceof ConnectException)) {
      log.error("Connection error detected: {} - Backend service may not be running", ex.getMessage(), ex);
      String msg = messageService.getMessage(ErrorCode.GATEWAY_ERROR.getMessageKey());
      return new ResponseEntity<>(ApiResponse.fail(ErrorCode.GATEWAY_ERROR.getCode(), msg),
          HttpStatus.BAD_GATEWAY);
    }
    
    return commonExceptionProcessor.processGeneralExceptionAsApiResponse(ex);
  }
}
