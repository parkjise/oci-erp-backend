/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GlobalExceptionHandler.java (system-service)
 * 설명        : REST API에서 발생하는 모든 예외를 전역적으로 처리하는 핸들러 (system-service 전용)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.config;

import java.sql.SQLException;
import java.sql.SQLTimeoutException;

import org.springframework.dao.DataAccessException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.QueryTimeoutException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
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
    try {
      org.slf4j.MDC.put("exceptionType", "ValidationError");
      org.slf4j.MDC.put("errorCode", ErrorCode.INVALID_INPUT.getCode());
      org.slf4j.MDC.put("action", "VALIDATION_ERROR");
      org.slf4j.MDC.put("module", "VALIDATION");
      
      String fieldName = ex.getBindingResult().getFieldError() != null
          ? ex.getBindingResult().getFieldError().getField() : "unknown";
      String defaultMessage = ex.getBindingResult().getFieldError() != null
          ? ex.getBindingResult().getFieldError().getDefaultMessage()
          : "Invalid input";
      
      org.slf4j.MDC.put("fieldName", fieldName);
      
      // Validation 오류는 예상된 오류이므로 WARN 레벨로 로깅
      log.warn("Validation error - Field: {}, Message: {}", fieldName, defaultMessage);
    } finally {
      org.slf4j.MDC.clear();
    }
    
    String defaultMessage = ex.getBindingResult().getFieldError() != null
        ? ex.getBindingResult().getFieldError().getDefaultMessage()
        : "Invalid input";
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
    try {
      org.slf4j.MDC.put("exceptionType", "DuplicateKeyException");
      org.slf4j.MDC.put("errorCode", ErrorCode.DUPLICATE_ENTRY.getCode());
      org.slf4j.MDC.put("action", "DB_DUPLICATE_KEY");
      org.slf4j.MDC.put("module", "DATABASE");
      // 중복 키 오류는 예상된 오류이므로 WARN 레벨로 로깅
      log.warn("DuplicateKeyException: {}", ex.getMessage());
    } finally {
      org.slf4j.MDC.clear();
    }
    String dupMsg = messageService.getMessage(ErrorCode.DUPLICATE_ENTRY.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.DUPLICATE_ENTRY.getCode(), dupMsg),
        HttpStatus.CONFLICT);
  }

  /**
   * <pre>
   * 1. MethodName : handleDataAccessException
   * 2. Description: 데이터베이스 접근 예외를 처리합니다 (Connection 오류, Deadlock 등).
   * </pre>
   * 
   * @param ex 발생한 DataAccessException
   * @return ApiResponse를 포함하는 ResponseEntity
   */
  @ExceptionHandler(DataAccessException.class)
  public ResponseEntity<ApiResponse<Void>> handleDataAccessException(DataAccessException ex) {
    try {
      org.slf4j.MDC.put("exceptionType", ex.getClass().getName());
      org.slf4j.MDC.put("action", "DB_ACCESS_ERROR");
      org.slf4j.MDC.put("module", "DATABASE");
      
      // SQLException 포함 여부 확인
      Throwable rootCause = ex.getRootCause();
      if (rootCause instanceof SQLException) {
        SQLException sqlException = (SQLException) rootCause;
        org.slf4j.MDC.put("sqlState", sqlException.getSQLState());
        org.slf4j.MDC.put("errorCode", String.valueOf(sqlException.getErrorCode()));
        
        // Oracle Deadlock 체크 (ORA-00060)
        if (sqlException.getErrorCode() == 60) {
          org.slf4j.MDC.put("errorType", "DEADLOCK");
          log.error("Database deadlock detected: {}", ex.getMessage(), ex);
        } else if (rootCause instanceof SQLTimeoutException || ex instanceof QueryTimeoutException) {
          org.slf4j.MDC.put("errorType", "TIMEOUT");
          log.error("Database timeout: {}", ex.getMessage(), ex);
        } else {
          org.slf4j.MDC.put("errorType", "CONNECTION_ERROR");
          log.error("Database connection error: {}", ex.getMessage(), ex);
        }
      } else {
        log.error("DataAccessException: {}", ex.getMessage(), ex);
      }
    } finally {
      org.slf4j.MDC.clear();
    }
    
    String msg = messageService.getMessage(ErrorCode.SYSTEM_ERROR.getMessageKey());
    return new ResponseEntity<>(ApiResponse.fail(ErrorCode.SYSTEM_ERROR.getCode(), msg),
        HttpStatus.INTERNAL_SERVER_ERROR);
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
