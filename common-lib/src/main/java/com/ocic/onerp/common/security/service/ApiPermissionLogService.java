/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiPermissionLogService.java (common-lib)
 * 설명        : API 권한 변경 이력 및 접근 거부 로깅 서비스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.service;

import com.ocic.onerp.common.security.mapper.ApiPermissionLogMapper;
import com.ocic.onerp.common.security.model.ApiPermissionLog;
import java.util.Date;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class ApiPermissionLogService {

  @Autowired(required = false)
  private ApiPermissionLogMapper logMapper;

  /**
   * 권한 거부 이벤트 로깅
   * 
   * @param userId 사용자 ID
   * @param roles 역할 목록 (쉼표로 구분)
   * @param apiPath API 경로
   * @param httpMethod HTTP 메서드
   */
  public void logAccessDenied(String userId, String roles, String apiPath, String httpMethod) {
    if (logMapper == null) {
      log.warn("ApiPermissionLogMapper is not available. Cannot log access denied event for user: {} on path: {}", userId, apiPath);
      return;
    }
    
    try {
      log.debug("Attempting to log access denied event - userId: {}, roles: {}, path: {}, method: {}", 
          userId, roles, apiPath, httpMethod);
      
      ApiPermissionLog permissionLog = new ApiPermissionLog();
      permissionLog.setUserId(userId);
      if (roles != null) {
        permissionLog.setRoles(roles);
      }
      permissionLog.setApiPath(apiPath);
      permissionLog.setHttpMethod(httpMethod);
      permissionLog.setActionType("ACCESS_DENIED");
      permissionLog.setChangedBy(userId);
      permissionLog.setChangeDate(new Date());
      permissionLog.setCacheInvalidated("N");
      permissionLog.setProgramId("SYSTEM-SERVICE");

      logMapper.insertAccessDeniedLog(permissionLog);
      log.info("Access denied log successfully recorded - userId: {}, path: {}, method: {}", 
          userId, apiPath, httpMethod);
    } catch (Exception e) {
      log.error("Failed to log access denied event for user: {} on path: {} - Error: {}", 
          userId, apiPath, e.getMessage(), e);
      // 예외를 다시 던지지 않고 로그만 기록 (서비스가 중단되지 않도록)
    }
  }

  /**
   * 권한 변경 이벤트 로깅
   * 
   * @param roleNo 역할 코드
   * @param apiId API ID
   * @param actionType 액션 타입 (GRANT, REVOKE, UPDATE)
   * @param changedBy 변경자
   */
  public void logPermissionChange(String roleNo, String apiId, String actionType,
      String changedBy) {
    if (logMapper == null) {
      log.warn("ApiPermissionLogMapper is not available. Cannot log permission change event for role: {} and apiId: {}", roleNo, apiId);
      return;
    }
    
    try {
      ApiPermissionLog permissionLog = new ApiPermissionLog();
      permissionLog.setRoleNo(roleNo);
      permissionLog.setApiId(apiId);
      permissionLog.setActionType(actionType);
      permissionLog.setChangedBy(changedBy);
      permissionLog.setChangeDate(new Date());
      permissionLog.setCacheInvalidated("N");
      permissionLog.setProgramId("SYSTEM-SERVICE");

      logMapper.insertPermissionChangeLog(permissionLog);
      log.info("Permission change log successfully recorded - role: {}, apiId: {}, actionType: {}", 
          roleNo, apiId, actionType);
    } catch (Exception e) {
      log.error("Failed to log permission change event for role: {} and apiId: {} - Error: {}", 
          roleNo, apiId, e.getMessage(), e);
      // 예외를 다시 던지지 않고 로그만 기록 (서비스가 중단되지 않도록)
    }
  }
}

