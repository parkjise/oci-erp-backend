/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RequestResponseLoggingFilter.java (common-lib)
 * 설명        : HTTP Request/Response 로깅 필터 (JSON 포맷)
 *              요청/응답 정보, 수행시간, 사용자 ID, HTTP 상태 코드 등을 기록
 * 변경이력    :
 * - 2025.11.04 : ckkim (최초 작성)
 */
package com.ocic.onerp.common.logging;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import org.springframework.web.util.ContentCachingRequestWrapper;
import org.springframework.web.util.ContentCachingResponseWrapper;

import com.ocic.onerp.common.security.SecurityContextUtils;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@Order(Ordered.HIGHEST_PRECEDENCE + 1)
@RequiredArgsConstructor
public class RequestResponseLoggingFilter extends OncePerRequestFilter {

    private final SecurityContextUtils securityContextUtils;
    private static final Logger requestLogger = LoggerFactory.getLogger("com.ocic.onerp.common.logging.RequestLogger");
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    
    static {
        dateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Seoul"));
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        
        long startTime = System.currentTimeMillis();
        String requestId = UUID.randomUUID().toString();
        ContentCachingRequestWrapper wrappedRequest = new ContentCachingRequestWrapper(request);
        ContentCachingResponseWrapper wrappedResponse = new ContentCachingResponseWrapper(response);
        
        Exception exception = null;
        
        try {
            // 요청 전 로깅
            logRequest(wrappedRequest, requestId);
            
            // 필터 체인 실행
            filterChain.doFilter(wrappedRequest, wrappedResponse);
            
        } catch (Exception e) {
            exception = e;
            throw e;
        } finally {
            // 응답 로깅
            long duration = System.currentTimeMillis() - startTime;
            logResponse(wrappedRequest, wrappedResponse, requestId, duration, exception);
            
            // 응답 복사 (한 번만 읽을 수 있으므로)
            wrappedResponse.copyBodyToResponse();
        }
    }

    private void logRequest(HttpServletRequest request, String requestId) {
        try {
            String userId = getUserId();
            String method = request.getMethod();
            String path = request.getRequestURI();
            String queryString = request.getQueryString();
            String fullPath = queryString != null ? path + "?" + queryString : path;
            String clientIp = getClientIp(request);
            String userAgent = request.getHeader("User-Agent");
            
            // MDC 설정
            MDC.put("timestamp", dateFormat.format(new Date()));
            MDC.put("level", "INFO");
            MDC.put("userId", userId != null ? userId : "ANONYMOUS");
            MDC.put("module", "HTTP_REQUEST");
            MDC.put("action", "REQUEST");
            MDC.put("requestId", requestId);
            MDC.put("httpMethod", method);
            MDC.put("httpPath", fullPath);
            MDC.put("clientIp", clientIp);
            if (userAgent != null) {
                MDC.put("userAgent", userAgent.length() > 200 ? userAgent.substring(0, 200) : userAgent);
            }
            
            requestLogger.info("HTTP Request: {} {}", method, fullPath);
        } catch (Exception e) {
            log.warn("Failed to log request: {}", e.getMessage());
        } finally {
            MDC.clear();
        }
    }

    private void logResponse(HttpServletRequest request, HttpServletResponse response,
            String requestId, long duration, Exception exception) {
        try {
            String userId = getUserId();
            String method = request.getMethod();
            String path = request.getRequestURI();
            int statusCode = response.getStatus();
            String statusReason = getStatusReason(statusCode);
            
            // MDC 설정
            // 4xx는 WARN, 5xx 또는 exception이 있으면 ERROR, 나머지는 INFO
            String logLevel = exception != null || statusCode >= 500 ? "ERROR" 
                            : statusCode >= 400 ? "WARN" : "INFO";
            MDC.put("timestamp", dateFormat.format(new Date()));
            MDC.put("level", logLevel);
            MDC.put("userId", userId != null ? userId : "ANONYMOUS");
            MDC.put("module", "HTTP_RESPONSE");
            MDC.put("action", "RESPONSE");
            MDC.put("duration", String.valueOf(duration));
            MDC.put("requestId", requestId);
            MDC.put("httpMethod", method);
            MDC.put("httpPath", path);
            MDC.put("httpStatus", String.valueOf(statusCode));
            
            if (exception != null) {
                // 예상치 못한 예외는 ERROR
                MDC.put("exceptionType", exception.getClass().getName());
                MDC.put("message", exception.getMessage());
                requestLogger.error("HTTP Response Error: {} {} - Status: {} - Duration: {}ms - Error: {}", 
                    method, path, statusCode, duration, exception.getMessage(), exception);
            } else if (statusCode >= 500) {
                // 5xx 서버 오류는 ERROR
                MDC.put("message", statusReason);
                requestLogger.error("HTTP Response Error: {} {} - Status: {} - Duration: {}ms", 
                    method, path, statusCode, duration);
            } else if (statusCode >= 400) {
                // 4xx 클라이언트 오류는 WARN (예상된 오류)
                MDC.put("message", statusReason);
                requestLogger.warn("HTTP Response Warning: {} {} - Status: {} - Duration: {}ms", 
                    method, path, statusCode, duration);
            } else {
                requestLogger.info("HTTP Response: {} {} - Status: {} - Duration: {}ms", 
                    method, path, statusCode, duration);
            }
        } catch (Exception e) {
            log.warn("Failed to log response: {}", e.getMessage());
        } finally {
            MDC.clear();
        }
    }

    private String getUserId() {
        try {
            return securityContextUtils.getCurrentUserId().orElse(null);
        } catch (Exception e) {
            return null;
        }
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("WL-Proxy-Client-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }

    private String getStatusReason(int statusCode) {
        switch (statusCode) {
            case 200: return "OK";
            case 201: return "Created";
            case 400: return "Bad Request";
            case 401: return "Unauthorized";
            case 403: return "Forbidden";
            case 404: return "Not Found";
            case 500: return "Internal Server Error";
            case 502: return "Bad Gateway";
            case 503: return "Service Unavailable";
            default: return "Unknown";
        }
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getRequestURI();
        // Health check, Swagger, Actuator 엔드포인트는 제외 (별도 로깅)
        return path.startsWith("/actuator") || 
               path.startsWith("/v3/api-docs") || 
               path.startsWith("/swagger-ui") ||
               path.startsWith("/webjars") ||
               path.equals("/favicon.ico");
    }
}

