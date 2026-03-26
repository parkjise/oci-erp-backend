/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiPermissionMapper.java (common-lib)
 * 설명        : API 권한 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.mapper;

import com.ocic.onerp.common.security.model.ApiInfo;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface ApiPermissionMapper {

  /**
   * 역할 목록 중 하나라도 API 접근 권한이 있으면 true 반환
   *
   * @param roles 역할 코드 목록
   * @param apiPath API 경로
   * @param httpMethod HTTP 메서드 코드
   * @return 권한 있음: true, 없음: false
   */
  boolean hasPermission(@Param("roles") List<String> roles, @Param("apiPath") String apiPath,
      @Param("httpMethod") String httpMethod);

  /**
   * API 정보 조회 (경로와 메서드로)
   *
   * @param apiPath API 경로
   * @param httpMethod HTTP 메서드 코드
   * @return API 정보
   */
  ApiInfo findApiByPathAndMethod(@Param("apiPath") String apiPath,
      @Param("httpMethod") String httpMethod);

  /**
   * 서비스의 모든 API 목록 조회
   *
   * @param serviceNameCode 서비스명 코드
   * @return API 목록
   */
  List<ApiInfo> findApisByService(@Param("serviceNameCode") String serviceNameCode);

  /**
   * API 정보 삽입 또는 업데이트 (MERGE)
   *
   * @param apiInfo API 정보
   */
  void upsertApi(ApiInfo apiInfo);
}



