/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OnerpConstants.java
 * 설명        : 프로젝트 전체에서 사용되는 공통 상수 정의
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.constants;

public final class OnerpConstants {

  private OnerpConstants() {
    // 인스턴스화 방지
  }

  /**
   * 기본 회사코드 (예: OSE, 실제 운영 환경에 맞게 조정)
   */
  public static final String DEFAULT_OFFICE_ID = "OSE";

  /**
   * 기본 로케일 (언어 설정)
   */
  public static final String DEFAULT_LOCALE = "ko";

  /**
   * 로케일 정보를 전달할 HTTP 헤더 이름
   */
  public static final String LOCALE_HEADER = "X-User-Locale";

  /**
   * 사용자 ID 정보를 전달할 HTTP 헤더 이름
   */
  public static final String USER_ID_HEADER = "X-User-Id";

  /**
   * 사용자 이름 정보를 전달할 HTTP 헤더 이름
   */
  public static final String USER_NAME_HEADER = "X-User-Name";

  /**
   * 부서 코드 정보를 전달할 HTTP 헤더 이름
   */
  public static final String DEPT_CODE_HEADER = "X-Dept-Code";

  /**
   * 사용자 역할 정보를 전달할 HTTP 헤더 이름 (쉼표로 구분된 역할 목록)
   */
  public static final String USER_ROLES_HEADER = "X-User-Roles";
}
