/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GlobalExceptionHandler.java (appr-service)
 * 설명        : REST API에서 발생하는 모든 예외를 전역적으로 처리하는 핸들러 (appr-service 전용)
 * 변경이력    :
 * - 2026.01.09 : ckkim (최초 작성 및 표준화)
 */
package com.ocic.onerp.appr.config;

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

    @ExceptionHandler(OnerpBizException.class)
    public ResponseEntity<ApiResponse<Void>> handleOnerpBizException(OnerpBizException ex) {
        return commonExceptionProcessor.handleOnerpBizExceptionAsApiResponse(ex);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException ex) {
        try {
            org.slf4j.MDC.put("exceptionType", "ValidationError");
            org.slf4j.MDC.put("errorCode", ErrorCode.INVALID_INPUT.getCode());
            org.slf4j.MDC.put("action", "VALIDATION_ERROR");
            org.slf4j.MDC.put("module", "VALIDATION");

            String fieldName = ex.getBindingResult().getFieldError() != null
                    ? ex.getBindingResult().getFieldError().getField()
                    : "unknown";
            String defaultMessage = ex.getBindingResult().getFieldError() != null
                    ? ex.getBindingResult().getFieldError().getDefaultMessage()
                    : "Invalid input";

            org.slf4j.MDC.put("fieldName", fieldName);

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

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponse<Void>> handleAccessDeniedException(AccessDeniedException ex) {
        log.warn("AccessDeniedException: {}", ex.getMessage());
        String msg = messageService.getMessage(ErrorCode.ACCESS_DENIED.getMessageKey());
        return new ResponseEntity<>(ApiResponse.fail(ErrorCode.ACCESS_DENIED.getCode(), msg),
                HttpStatus.FORBIDDEN);
    }

    @ExceptionHandler(DuplicateKeyException.class)
    public ResponseEntity<ApiResponse<Void>> handleDuplicateKeyException(DuplicateKeyException ex) {
        try {
            org.slf4j.MDC.put("exceptionType", "DuplicateKeyException");
            org.slf4j.MDC.put("errorCode", ErrorCode.DUPLICATE_ENTRY.getCode());
            org.slf4j.MDC.put("action", "DB_DUPLICATE_KEY");
            org.slf4j.MDC.put("module", "DATABASE");
            log.warn("DuplicateKeyException: {}", ex.getMessage());
        } finally {
            org.slf4j.MDC.clear();
        }
        String dupMsg = messageService.getMessage(ErrorCode.DUPLICATE_ENTRY.getMessageKey());
        return new ResponseEntity<>(ApiResponse.fail(ErrorCode.DUPLICATE_ENTRY.getCode(), dupMsg),
                HttpStatus.CONFLICT);
    }

    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<ApiResponse<Void>> handleDataAccessException(DataAccessException ex) {
        try {
            org.slf4j.MDC.put("exceptionType", ex.getClass().getName());
            org.slf4j.MDC.put("action", "DB_ACCESS_ERROR");
            org.slf4j.MDC.put("module", "DATABASE");

            Throwable rootCause = ex.getRootCause();
            if (rootCause instanceof SQLException) {
                SQLException sqlException = (SQLException) rootCause;
                org.slf4j.MDC.put("sqlState", sqlException.getSQLState());
                org.slf4j.MDC.put("errorCode", String.valueOf(sqlException.getErrorCode()));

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

    @ExceptionHandler(HttpClientErrorException.class)
    public ResponseEntity<ApiResponse<Void>> handleHttpClientErrorException(
            HttpClientErrorException ex) {
        log.warn("HttpClientErrorException: {} (Status: {})", ex.getMessage(), ex.getStatusCode());
        String remoteMsg = messageService.getMessage(ErrorCode.REMOTE_SERVICE_ERROR.getMessageKey());
        return new ResponseEntity<>(
                ApiResponse.fail(ErrorCode.REMOTE_SERVICE_ERROR.getCode(), remoteMsg), ex.getStatusCode());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleGeneralException(Exception ex) {
        return commonExceptionProcessor.processGeneralExceptionAsApiResponse(ex);
    }
}
