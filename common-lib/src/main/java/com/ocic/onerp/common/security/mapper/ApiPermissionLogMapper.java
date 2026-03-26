/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiPermissionLogMapper.java (common-lib)
 * 설명        : API 권한 변경 이력 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.mapper;

import com.ocic.onerp.common.security.model.ApiPermissionLog;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface ApiPermissionLogMapper {

  /**
   * 접근 거부 이벤트 로그 삽입
   *
   * @param log 로그 정보
   */
  @Insert("INSERT INTO ONERP_API_PERMISSION_LOG ("
      + "LOG_ID, USER_ID, API_PATH, HTTP_METHOD, ACTION_TYPE, "
      + "CACHE_INVALIDATED, CHANGED_BY, CHANGE_DATE, PROGRAM_ID" + ") VALUES ("
      + "SEQ_API_PERMISSION_LOG.NEXTVAL, "
      + "#{userId}, #{apiPath}, #{httpMethod}, #{actionType}, "
      + "COALESCE(#{cacheInvalidated}, 'N'), #{changedBy}, CURRENT_TIMESTAMP, #{programId}" + ")")
  @Options(useGeneratedKeys = false)
  void insertAccessDeniedLog(ApiPermissionLog log);

  /**
   * 권한 변경 이벤트 로그 삽입
   *
   * @param log 로그 정보
   */
  @Insert("INSERT INTO ONERP_API_PERMISSION_LOG (" + "LOG_ID, ROLE_NO, API_ID, ACTION_TYPE, "
      + "CACHE_INVALIDATED, CHANGED_BY, CHANGE_DATE, PROGRAM_ID" + ") VALUES ("
      + "SEQ_API_PERMISSION_LOG.NEXTVAL, " + "#{roleNo}, #{apiId}, #{actionType}, "
      + "COALESCE(#{cacheInvalidated}, 'N'), #{changedBy}, CURRENT_TIMESTAMP, #{programId}" + ")")
  @Options(useGeneratedKeys = false)
  void insertPermissionChangeLog(ApiPermissionLog log);
}


