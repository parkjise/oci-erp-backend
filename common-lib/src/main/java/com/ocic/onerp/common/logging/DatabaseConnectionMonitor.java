/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DatabaseConnectionMonitor.java (common-lib)
 * 설명        : DB 커넥션 풀 모니터링 및 이벤트 로깅
 *              Connection 오류, Deadlock, Timeout 등을 기록
 * 변경이력    :
 * - 2025.11.04 : ckkim (최초 작성)
 */
package com.ocic.onerp.common.logging;

import java.sql.Connection;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.zaxxer.hikari.HikariDataSource;
import com.zaxxer.hikari.HikariPoolMXBean;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * DB 커넥션 풀 모니터링 및 이벤트 로깅
 */
@Slf4j
@Component
@ConditionalOnClass(HikariDataSource.class)
@RequiredArgsConstructor
@EnableScheduling
public class DatabaseConnectionMonitor {

    private static final Logger dbLogger = LoggerFactory.getLogger("com.ocic.onerp.common.logging.DatabaseLogger");
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    
    static {
        dateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Seoul"));
    }

    private final DataSource dataSource;

    /**
     * Health Check 수행 (Actuator HealthIndicator는 각 서비스에서 구현)
     * 여기서는 로깅만 수행합니다.
     */
    public void performHealthCheck() {
        try {
            if (dataSource instanceof HikariDataSource) {
                HikariDataSource hikariDataSource = (HikariDataSource) dataSource;
                HikariPoolMXBean poolBean = hikariDataSource.getHikariPoolMXBean();
                
                if (poolBean != null) {
                    int activeConnections = poolBean.getActiveConnections();
                    int idleConnections = poolBean.getIdleConnections();
                    int totalConnections = poolBean.getTotalConnections();
                    int threadsAwaitingConnection = poolBean.getThreadsAwaitingConnection();
                    
                    // Health Check 로깅
                    logHealthCheck(hikariDataSource.getJdbcUrl(), activeConnections, idleConnections, 
                        totalConnections, threadsAwaitingConnection);
                    
                    if (activeConnections >= hikariDataSource.getMaximumPoolSize() * 0.9) {
                        logConnectionWarning("Connection pool nearly exhausted", activeConnections, 
                            hikariDataSource.getMaximumPoolSize());
                    }
                    
                    if (threadsAwaitingConnection > 0) {
                        logConnectionWarning("Threads waiting for connection", threadsAwaitingConnection, 0);
                    }
                }
            }
            
            // 기본 연결 테스트
            try (Connection connection = dataSource.getConnection()) {
                if (connection.isValid(5)) {
                    logHealthCheck("unknown", 0, 0, 0, 0);
                }
            }
        } catch (Exception e) {
            logConnectionError("Health check failed", e);
        }
    }

    /**
     * 주기적으로 커넥션 풀 상태를 로깅 (5분마다)
     */
    @Scheduled(fixedRate = 300000) // 5분
    public void monitorConnectionPool() {
        try {
            if (dataSource instanceof HikariDataSource) {
                HikariDataSource hikariDataSource = (HikariDataSource) dataSource;
                HikariPoolMXBean poolBean = hikariDataSource.getHikariPoolMXBean();
                
                if (poolBean != null) {
                    int activeConnections = poolBean.getActiveConnections();
                    int idleConnections = poolBean.getIdleConnections();
                    int totalConnections = poolBean.getTotalConnections();
                    int threadsAwaitingConnection = poolBean.getThreadsAwaitingConnection();
                    long connectionTimeout = hikariDataSource.getConnectionTimeout();
                    
                    MDC.put("timestamp", dateFormat.format(new Date()));
                    MDC.put("level", "INFO");
                    MDC.put("module", "DB_CONNECTION_POOL");
                    MDC.put("action", "MONITOR");
                    MDC.put("activeConnections", String.valueOf(activeConnections));
                    MDC.put("idleConnections", String.valueOf(idleConnections));
                    MDC.put("totalConnections", String.valueOf(totalConnections));
                    MDC.put("threadsAwaitingConnection", String.valueOf(threadsAwaitingConnection));
                    MDC.put("connectionTimeout", String.valueOf(connectionTimeout));
                    
                    dbLogger.info("Connection pool status - Active: {}, Idle: {}, Total: {}, Waiting: {}", 
                        activeConnections, idleConnections, totalConnections, threadsAwaitingConnection);
                    
                    MDC.clear();
                }
            }
        } catch (Exception e) {
            log.warn("Failed to monitor connection pool: {}", e.getMessage());
        }
    }

    /**
     * DB 연결 오류 로깅
     */
    public void logConnectionError(String message, Exception exception) {
        try {
            MDC.put("timestamp", dateFormat.format(new Date()));
            MDC.put("level", "ERROR");
            MDC.put("module", "DB_CONNECTION");
            MDC.put("action", "CONNECTION_ERROR");
            MDC.put("exceptionType", exception.getClass().getName());
            MDC.put("message", message);
            
            if (exception instanceof SQLException) {
                SQLException sqlException = (SQLException) exception;
                MDC.put("sqlState", sqlException.getSQLState());
                MDC.put("errorCode", String.valueOf(sqlException.getErrorCode()));
                
                // Oracle 특정 오류 코드 체크
                int errorCode = sqlException.getErrorCode();
                if (errorCode == 1017 || errorCode == 1034) { // Invalid username/password
                    MDC.put("errorType", "AUTHENTICATION_FAILED");
                } else if (errorCode == 17008) { // Connection reset
                    MDC.put("errorType", "CONNECTION_RESET");
                } else if (errorCode == 12154 || errorCode == 17002) { // TNS error
                    MDC.put("errorType", "TNS_ERROR");
                }
            }
            
            dbLogger.error("Database connection error: {}", message, exception);
        } finally {
            MDC.clear();
        }
    }

    /**
     * Deadlock 로깅
     */
    public void logDeadlock(String details) {
        try {
            MDC.put("timestamp", dateFormat.format(new Date()));
            MDC.put("level", "ERROR");
            MDC.put("module", "DB_DEADLOCK");
            MDC.put("action", "DEADLOCK_DETECTED");
            MDC.put("message", details);
            
            dbLogger.error("Database deadlock detected: {}", details);
        } finally {
            MDC.clear();
        }
    }

    /**
     * Timeout 로깅
     */
    public void logTimeout(String operation, long timeoutMs) {
        try {
            MDC.put("timestamp", dateFormat.format(new Date()));
            MDC.put("level", "ERROR");
            MDC.put("module", "DB_TIMEOUT");
            MDC.put("action", "TIMEOUT");
            MDC.put("operation", operation);
            MDC.put("timeoutMs", String.valueOf(timeoutMs));
            
            dbLogger.error("Database timeout - Operation: {}, Timeout: {}ms", operation, timeoutMs);
        } finally {
            MDC.clear();
        }
    }

    private void logConnectionWarning(String message, int current, int max) {
        try {
            MDC.put("timestamp", dateFormat.format(new Date()));
            MDC.put("level", "ERROR");
            MDC.put("module", "DB_CONNECTION_POOL");
            MDC.put("action", "WARNING");
            MDC.put("message", message);
            MDC.put("current", String.valueOf(current));
            MDC.put("max", String.valueOf(max));
            
            dbLogger.warn("Connection pool warning: {} - Current: {}, Max: {}", message, current, max);
        } finally {
            MDC.clear();
        }
    }

    private void logHealthCheck(String jdbcUrl, int active, int idle, int total, int waiting) {
        try {
            MDC.put("timestamp", dateFormat.format(new Date()));
            MDC.put("level", "INFO");
            MDC.put("module", "HEALTH_CHECK");
            MDC.put("action", "DB_HEALTH_CHECK");
            MDC.put("jdbcUrl", maskJdbcUrl(jdbcUrl));
            MDC.put("activeConnections", String.valueOf(active));
            MDC.put("idleConnections", String.valueOf(idle));
            MDC.put("totalConnections", String.valueOf(total));
            MDC.put("waitingConnections", String.valueOf(waiting));
            
            dbLogger.info("Database health check - Active: {}, Idle: {}, Total: {}, Waiting: {}", 
                active, idle, total, waiting);
        } finally {
            MDC.clear();
        }
    }

    private String maskJdbcUrl(String jdbcUrl) {
        if (jdbcUrl == null || jdbcUrl.isEmpty()) {
            return "unknown";
        }
        // 패스워드 정보 마스킹
        return jdbcUrl.replaceAll("password=[^;@]*", "password=***");
    }
}

