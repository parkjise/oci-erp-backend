/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GlobalExceptionHandler.java (auth-service)
 * 설명        : REST API에서 발생하는 모든 예외를 전역적으로 처리하는 핸들러 (auth-service 전용)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.config;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;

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
   * 1. MethodName : handleHttpRequestMethodNotSupportedException
   * 2. Description: 지원하지 않는 HTTP 메서드로 요청이 들어올 때 발생하는 예외를 처리합니다.
   *                 HTTP 상태 코드 405 Method Not Allowed를 반환합니다.
   * </pre>
   * 
   * @param ex 발생한 HttpRequestMethodNotSupportedException
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
  public ResponseEntity<ApiResponse<Void>> handleHttpRequestMethodNotSupportedException(
      HttpRequestMethodNotSupportedException ex) {
    // HTTP 메서드 오류는 예상된 오류이므로 WARN 레벨로 로깅
    log.warn("HttpRequestMethodNotSupportedException: {} - Supported methods: {}", ex.getMessage(),
        ex.getSupportedMethods() != null ? String.join(", ", ex.getSupportedMethods()) : "N/A");
    
    String supportedMethods = ex.getSupportedMethods() != null 
        ? String.join(", ", ex.getSupportedMethods()) 
        : "N/A";
    String msg = messageService.getMessage(ErrorCode.METHOD_NOT_SUPPORTED.getMessageKey(), 
        new Object[]{ex.getMethod(), supportedMethods}, null);
    
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.METHOD_NOT_SUPPORTED.getCode(), msg),
        HttpStatus.METHOD_NOT_ALLOWED);
  }

  /**
   * <pre>
   * 1. MethodName : handleMethodArgumentNotValidException
   * 2. Description: {@link jakarta.validation.Valid} 어노테이션을 사용한 DTO 유효성 검사 실패 시 발생하는 예외를 처리합니다.
   *                 HTTP 상태 코드 400 Bad Request를 반환합니다.
   * </pre>
   * 
   * @param ex 발생한 MethodArgumentNotValidException
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<Void>> handleMethodArgumentNotValidException(
      MethodArgumentNotValidException ex) {
    // Validation 오류는 예상된 오류이므로 WARN 레벨로 로깅
    log.warn("MethodArgumentNotValidException: {}", ex.getMessage());
    String defaultMessage = ex.getBindingResult().getFieldError() != null
        ? ex.getBindingResult().getFieldError().getDefaultMessage()
        : null;
    String msg = defaultMessage != null ? defaultMessage
        : messageService.getMessage(ErrorCode.INVALID_INPUT.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.INVALID_INPUT.getCode(), msg),
        HttpStatus.BAD_REQUEST);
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
   * 1. MethodName : handleDuplicateKeyException
   * 2. Description: 데이터베이스 Unique Constraint 위반 등의 중복 키 예외를 처리합니다.
   * </pre>
   * 
   * @param ex 발생한 DuplicateKeyException
   * @return ApiResponse<Void>
   */
  @ExceptionHandler(DuplicateKeyException.class)
  public ResponseEntity<ApiResponse<Void>> handleDuplicateKeyException(DuplicateKeyException ex) {
    // 중복 키 오류는 예상된 오류이므로 WARN 레벨로 로깅
    log.warn("DuplicateKeyException: {}", ex.getMessage());
    String dupMsg = messageService.getMessage(ErrorCode.DUPLICATE_ENTRY.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.DUPLICATE_ENTRY.getCode(), dupMsg),
        HttpStatus.CONFLICT);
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
    String remoteMsg = messageService.getMessage(ErrorCode.REMOTE_SERVICE_ERROR.getMessageKey());
    return new ResponseEntity<>(
        ApiResponse.fail(ErrorCode.REMOTE_SERVICE_ERROR.getCode(), remoteMsg), ex.getStatusCode());
  }

  /**
   * <pre>
   * 1. MethodName : handleGeneralException
   * 2. Description: 예상치 못한 모든 일반 예외를 처리합니다.
   *                 CommonExceptionProcessor로 위임합니다.
   * </pre>
   * 
   * @param ex 발생한 일반 예외
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiResponse<Void>> handleGeneralException(Exception ex) {
    return commonExceptionProcessor.processGeneralExceptionAsApiResponse(ex);
  }
}
