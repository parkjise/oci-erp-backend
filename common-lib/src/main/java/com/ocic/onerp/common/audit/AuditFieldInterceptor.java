/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AuditFieldInterceptor.java (common-lib)
 * 설명        : MyBatis 감사 필드 자동 설정 인터셉터
 *              INSERT/UPDATE 시 createdBy, lastUpdatedBy, creationDate, lastUpdateDate 등을 자동 설정
 * 변경이력    :
 * - 2025.01.XX : ckkim (최초 작성)
 */
package com.ocic.onerp.common.audit;

import com.ocic.onerp.common.security.SecurityContextUtils;
import org.apache.ibatis.executor.Executor;
import org.apache.ibatis.mapping.MappedStatement;
import org.apache.ibatis.plugin.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import jakarta.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * MyBatis 감사 필드 자동 설정 인터셉터
 * INSERT/UPDATE 시 createdBy, lastUpdatedBy, creationDate, lastUpdateDate 등을 자동 설정
 */
@Intercepts({
    @Signature(type = Executor.class, method = "update", args = {MappedStatement.class, Object.class}),
    @Signature(type = Executor.class, method = "query", args = {MappedStatement.class, Object.class, org.apache.ibatis.session.RowBounds.class, org.apache.ibatis.session.ResultHandler.class})
})
@Component
public class AuditFieldInterceptor implements Interceptor {

    @Autowired(required = false)
    private SecurityContextUtils securityContextUtils;

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        Object[] args = invocation.getArgs();
        MappedStatement mappedStatement = (MappedStatement) args[0];
        Object parameter = args[1];
        
        if (parameter != null) {
            String currentUser = getCurrentUser();
            String programId = getProgramId(mappedStatement);
            String terminalId = getTerminalId();
            setAuditFields(parameter, currentUser, programId, terminalId);
        }
        
        return invocation.proceed();
    }

    private String getCurrentUser() {
        try {
            if (securityContextUtils != null) {
                return securityContextUtils.getCurrentEmpCodeOrSystem();
            }
        } catch (Exception e) {
            // 무시
        }
        return "SYSTEM";
    }

    /**
     * 프로그램 ID 추출 (MappedStatement의 ID에서 추출, 최대 30자)
     */
    private String getProgramId(MappedStatement mappedStatement) {
        try {
            String mappedStatementId = mappedStatement.getId();
            if (mappedStatementId != null && !mappedStatementId.isEmpty()) {
                // 예: com.ocic.onerp.system.pgm.access.menu.mapper.MenuMapper.insertMenu
                // -> MenuMapper.insertMenu 또는 insertMenu로 단순화
                String[] parts = mappedStatementId.split("\\.");
                if (parts.length > 0) {
                    String methodName = parts[parts.length - 1]; // 메서드명
                    String className = parts.length > 1 ? parts[parts.length - 2] : ""; // 클래스명
                    
                    // 클래스명.메서드명 형식으로 조합 (30자 제한)
                    String programId = className.isEmpty() ? methodName : className + "." + methodName;
                    if (programId.length() > 30) {
                        programId = programId.substring(0, 30);
                    }
                    return programId;
                }
            }
        } catch (Exception e) {
            // 무시
        }
        return "SYSTEM-SERVICE";
    }

    /**
     * 클라이언트 IP 주소 추출 (IPv4 형식만)
     */
    private String getTerminalId() {
        try {
            ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
            if (attributes != null) {
                HttpServletRequest request = attributes.getRequest();
                if (request != null) {
                    // X-Forwarded-For 헤더 확인 (프록시/로드밸런서 환경)
                    String xForwardedFor = request.getHeader("X-Forwarded-For");
                    if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
                        // 여러 IP가 있을 경우 첫 번째 IP 사용
                        String ip = xForwardedFor.split(",")[0].trim();
                        String ipv4 = extractIPv4(ip);
                        if (ipv4 != null && !ipv4.isEmpty()) {
                            return ipv4;
                        }
                    }
                    
                    // X-Real-IP 헤더 확인
                    String xRealIp = request.getHeader("X-Real-IP");
                    if (xRealIp != null && !xRealIp.isEmpty()) {
                        String ipv4 = extractIPv4(xRealIp);
                        if (ipv4 != null && !ipv4.isEmpty()) {
                            return ipv4;
                        }
                    }
                    
                    // 직접 연결인 경우
                    String remoteAddr = request.getRemoteAddr();
                    if (remoteAddr != null && !remoteAddr.isEmpty()) {
                        String ipv4 = extractIPv4(remoteAddr);
                        if (ipv4 != null && !ipv4.isEmpty()) {
                            return ipv4;
                        }
                    }
                }
            }
        } catch (Exception e) {
            // 무시
        }
        return "LOCAL";
    }
    
    /**
     * IP 주소에서 IPv4 주소만 추출
     * IPv4 형식이면 그대로 반환, IPv6이거나 형식이 맞지 않으면 null 반환
     */
    private String extractIPv4(String ip) {
        if (ip == null || ip.isEmpty()) {
            return null;
        }
        
        // 포트 번호 제거 (예: "192.168.1.1:8080" -> "192.168.1.1")
        String ipWithoutPort = ip.split(":")[0];
        
        // IPv4 형식 검증 (예: 192.168.1.1)
        // IPv4는 점(.)으로 구분된 4개의 숫자로 구성 (각 0-255)
        if (isValidIPv4(ipWithoutPort)) {
            return ipWithoutPort;
        }
        
        return null;
    }
    
    /**
     * IPv4 주소 형식 검증
     */
    private boolean isValidIPv4(String ip) {
        if (ip == null || ip.isEmpty()) {
            return false;
        }
        
        // IPv6 형식 확인 (콜론 포함)
        if (ip.contains(":")) {
            return false;
        }
        
        // 점으로 구분된 4개의 숫자인지 확인
        String[] parts = ip.split("\\.");
        if (parts.length != 4) {
            return false;
        }
        
        try {
            for (String part : parts) {
                int num = Integer.parseInt(part);
                if (num < 0 || num > 255) {
                    return false;
                }
            }
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private void setAuditFields(Object parameter, String currentUser, String programId, String terminalId) {
        if (parameter == null) {
            return;
        }

        Class<?> clazz = parameter.getClass();
        
        // Map 타입인 경우 처리하지 않음 (복잡한 쿼리 파라미터)
        if (java.util.Map.class.isAssignableFrom(clazz)) {
            return;
        }

        try {
            // lastUpdatedBy 설정 (항상 업데이트)
            setFieldIfExists(parameter, clazz, "lastUpdatedBy", currentUser, String.class);
            
            // lastUpdateDate 설정
            setFieldIfExists(parameter, clazz, "lastUpdateDate", new Date(), Date.class);
            setFieldIfExists(parameter, clazz, "lastUpdateDate", LocalDateTime.now(), LocalDateTime.class);
            
            // createdBy는 null일 때만 설정 (신규 등록인 경우)
            Object createdBy = getFieldValue(parameter, clazz, "createdBy");
            if (createdBy == null) {
                setFieldIfExists(parameter, clazz, "createdBy", currentUser, String.class);
            }
            
            // creationDate는 null일 때만 설정
            Object creationDate = getFieldValue(parameter, clazz, "creationDate");
            if (creationDate == null) {
                setFieldIfExists(parameter, clazz, "creationDate", new Date(), Date.class);
                setFieldIfExists(parameter, clazz, "creationDate", LocalDateTime.now(), LocalDateTime.class);
            }
            
            // hisUser 설정 (null일 때만 설정 - 이력 필드)
            Object hisUser = getFieldValue(parameter, clazz, "hisUser");
            if (hisUser == null) {
                setFieldIfExists(parameter, clazz, "hisUser", currentUser, String.class);
            }
            
            // createUser 설정 (null일 때만 설정 - FileService 등에서 사용)
            Object createUser = getFieldValue(parameter, clazz, "createUser");
            if (createUser == null) {
                setFieldIfExists(parameter, clazz, "createUser", currentUser, String.class);
            }
            
            // modifyUser 설정 (항상 업데이트 - FileService 등에서 사용)
            setFieldIfExists(parameter, clazz, "modifyUser", currentUser, String.class);
            
            // programId 설정 (null일 때만 설정)
            Object existingProgramId = getFieldValue(parameter, clazz, "programId");
            if (existingProgramId == null) {
                setFieldIfExists(parameter, clazz, "programId", programId, String.class);
            }
            
            // terminalId 설정 (null일 때만 설정)
            Object existingTerminalId = getFieldValue(parameter, clazz, "terminalId");
            if (existingTerminalId == null) {
                setFieldIfExists(parameter, clazz, "terminalId", terminalId, String.class);
            }

            // officeId 설정 (null일 때만 설정) - SecurityContextUtils에서 가져옴
            Object existingOfficeId = getFieldValue(parameter, clazz, "officeId");
            if (existingOfficeId == null && securityContextUtils != null) {
                 try {
                     // getCurrentOfficeId() 반환타입 Optional<String> 가정
                     // securityContextUtils.getCurrentOfficeId().ifPresent(oid -> ...);
                     // 여기서는 Reflection을 써야하므로 값을 명시적으로 가져옴
                     String officeId = securityContextUtils.getCurrentOfficeId().orElse(null);
                     if (officeId != null) {
                         setFieldIfExists(parameter, clazz, "officeId", officeId, String.class);
                     }
                 } catch (Exception e) {
                     // 무시
                 }
            }
        } catch (Exception e) {
            // 필드가 없거나 설정할 수 없는 경우 무시
        }
    }

    private void setFieldIfExists(Object obj, Class<?> clazz, String fieldName, Object value, Class<?> valueType) {
        try {
            String setterName = "set" + capitalize(fieldName);
            Method setter = findSetter(clazz, setterName, valueType);
            if (setter != null) {
                setter.invoke(obj, value);
            }
        } catch (Exception e) {
            // 무시
        }
    }

    private Object getFieldValue(Object obj, Class<?> clazz, String fieldName) {
        try {
            String getterName = "get" + capitalize(fieldName);
            Method getter = clazz.getMethod(getterName);
            return getter.invoke(obj);
        } catch (Exception e) {
            return null;
        }
    }

    private Method findSetter(Class<?> clazz, String setterName, Class<?> paramType) {
        try {
            return clazz.getMethod(setterName, paramType);
        } catch (NoSuchMethodException e) {
            // 타입이 다른 경우도 시도 (예: Date vs LocalDateTime)
            Method[] methods = clazz.getMethods();
            for (Method method : methods) {
                if (method.getName().equals(setterName) && method.getParameterCount() == 1) {
                    Class<?> methodParamType = method.getParameterTypes()[0];
                    if (isCompatibleType(paramType, methodParamType)) {
                        return method;
                    }
                }
            }
            return null;
        }
    }

    private boolean isCompatibleType(Class<?> source, Class<?> target) {
        if (source == target) {
            return true;
        }
        // Date와 LocalDateTime 호환성 체크는 하지 않음 (각각 별도로 시도)
        return false;
    }

    private String capitalize(String str) {
        if (str == null || str.isEmpty()) {
            return str;
        }
        return str.substring(0, 1).toUpperCase() + str.substring(1);
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }
}

