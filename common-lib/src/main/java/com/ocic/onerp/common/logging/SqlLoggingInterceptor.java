/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SqlLoggingInterceptor.java (common-lib)
 * 설명        : MyBatis SQL 실행 로그를 JSON 포맷으로 기록하는 인터셉터
 *              SQL, 파라미터, 수행시간, 사용자 ID를 포함
 * 변경이력    :
 * - 2025.11.04 : ckkim (최초 작성)
 */
package com.ocic.onerp.common.logging;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Plugin;
import org.apache.ibatis.plugin.Signature;
import org.apache.ibatis.session.ResultHandler;
import org.apache.ibatis.session.RowBounds;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ocic.onerp.common.security.SecurityContextUtils;

/**
 * MyBatis SQL 실행 로깅 인터셉터
 * SQL, 파라미터, 수행시간, 사용자 ID를 JSON 포맷으로 기록
 */
@Intercepts({
    @Signature(type = Executor.class, method = "update", args = {MappedStatement.class, Object.class}),
    @Signature(type = Executor.class, method = "query", args = {MappedStatement.class, Object.class, RowBounds.class, ResultHandler.class})
})
@Component
public class SqlLoggingInterceptor implements Interceptor {

    @Autowired(required = false)
    private SecurityContextUtils securityContextUtils;

    private static final Logger sqlLogger = LoggerFactory.getLogger("com.ocic.onerp.common.logging.SqlLogger");
    private static final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ", Locale.US);
    
    static {
        dateFormat.setTimeZone(TimeZone.getTimeZone("Asia/Seoul"));
    }

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = null;
        Exception exception = null;

        try {
            result = invocation.proceed();
            return result;
        } catch (Exception e) {
            exception = e;
            throw e;
        } finally {
            try {
                MappedStatement mappedStatement = (MappedStatement) invocation.getArgs()[0];
                Object parameter = invocation.getArgs()[1];
                BoundSql boundSql = mappedStatement.getBoundSql(parameter);

                long duration = System.currentTimeMillis() - startTime;
                String sql = boundSql.getSql().replaceAll("\\s+", " ").trim();
                String sqlParams = formatSqlParams(boundSql.getParameterMappings(), parameter);
                String userId = getUserId();
                String module = mappedStatement.getId().substring(0, Math.min(50, mappedStatement.getId().length()));

                // MDC 설정
                MDC.put("timestamp", dateFormat.format(new Date()));
                MDC.put("level", exception != null ? "ERROR" : "INFO");
                MDC.put("userId", userId != null ? userId : "SYSTEM");
                MDC.put("module", module);
                MDC.put("action", "SQL_EXECUTE");
                MDC.put("duration", String.valueOf(duration));
                MDC.put("sql", sql);
                MDC.put("sqlParams", sqlParams);
                
                if (exception != null) {
                    MDC.put("exceptionType", exception.getClass().getName());
                    MDC.put("message", exception.getMessage());
                    sqlLogger.error("SQL execution failed: {}", exception.getMessage(), exception);
                } else {
                    int rowCount = getRowCount(result);
                    MDC.put("rowCount", String.valueOf(rowCount));
                    sqlLogger.info("SQL executed successfully: {}", sql.substring(0, Math.min(100, sql.length())));
                }
            } catch (Exception e) {
                // 로깅 실패가 애플리케이션 로직에 영향을 주지 않도록 예외 무시
                sqlLogger.warn("Failed to log SQL execution: {}", e.getMessage());
            } finally {
                // MDC 정리
                MDC.clear();
            }
        }
    }

    private String formatSqlParams(List<org.apache.ibatis.mapping.ParameterMapping> parameterMappings, Object parameter) {
        if (parameterMappings == null || parameterMappings.isEmpty()) {
            return "{}";
        }
        
        try {
            StringBuilder params = new StringBuilder("{");
            for (int i = 0; i < parameterMappings.size(); i++) {
                if (i > 0) params.append(", ");
                org.apache.ibatis.mapping.ParameterMapping mapping = parameterMappings.get(i);
                String property = mapping.getProperty();
                Object value = getParameterValue(parameter, property);
                params.append(property).append("=").append(formatValue(value));
            }
            params.append("}");
            return params.toString();
        } catch (Exception e) {
            return "{error: " + e.getMessage() + "}";
        }
    }

    private Object getParameterValue(Object parameter, String property) {
        if (parameter == null) {
            return null;
        }
        
        try {
            if (parameter instanceof java.util.Map) {
                return ((java.util.Map<?, ?>) parameter).get(property);
            } else {
                // Reflection을 사용하여 프로퍼티 값 가져오기
                java.lang.reflect.Method getter = findGetter(parameter.getClass(), property);
                if (getter != null) {
                    return getter.invoke(parameter);
                }
            }
        } catch (Exception e) {
            // 무시
        }
        return parameter;
    }

    private java.lang.reflect.Method findGetter(Class<?> clazz, String property) {
        String capitalized = property.substring(0, 1).toUpperCase() + property.substring(1);
        try {
            return clazz.getMethod("get" + capitalized);
        } catch (NoSuchMethodException e) {
            try {
                return clazz.getMethod("is" + capitalized);
            } catch (NoSuchMethodException ex) {
                return null;
            }
        }
    }

    private String formatValue(Object value) {
        if (value == null) {
            return "null";
        }
        if (value instanceof String) {
            return "\"" + value + "\"";
        }
        if (value instanceof Number || value instanceof Boolean) {
            return value.toString();
        }
        return "\"" + value.toString().replace("\"", "\\\"") + "\"";
    }

    private String getUserId() {
        try {
            if (securityContextUtils != null) {
                return securityContextUtils.getCurrentUserId().orElse(null);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    private int getRowCount(Object result) {
        if (result instanceof List) {
            return ((List<?>) result).size();
        }
        if (result instanceof Integer) {
            return (Integer) result;
        }
        return result != null ? 1 : 0;
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }
}

