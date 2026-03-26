/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EmployeeMapper.java (auth-service)
 * 설명        : 직원(Employee) 정보에 접근하기 위한 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.auth.mapper;

import com.ocic.onerp.auth.model.Employee;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface EmployeeMapper {
  /**
   * <pre>
   * 1. MethodName : findByEmpCodeAndOfficeId
   * 2. Description: 특정 사무실 ID와 사원 코드를 가진 직원을 조회합니다.
   * </pre>
   *
   * @param empCode 사원 코드
   * @param officeId 사무실 ID
   * @return 조회된 Employee 객체. 없으면 null 반환.
   */
  Employee findByEmpCodeAndOfficeId(@Param("empCode") String empCode,
      @Param("officeId") String officeId);

  /**
   * <pre>
   * 1. MethodName : findRolesByEmpCode
   * 2. Description: 특정 사원 코드에 매핑된 역할 목록을 조회합니다.
   * </pre>
   *
   * @param empCode 사원 코드
   * @return 해당 사원의 역할 코드 리스트 (예: "0000000018")
   */
  List<String> findRolesByEmpCode(@Param("empCode") String empCode);

  /**
   * 사용자 언어(LANG_TYPE) 업데이트
   *
   * @param empCode 사용자 사원 코드
   * @param officeId 사무실 ID
   * @param langType 갱신할 언어 코드 (예: "ko", "en")
   */
  void updateLangType(@Param("empCode") String empCode, @Param("officeId") String officeId,
      @Param("langType") String langType);

  /**
   * 비밀번호 업데이트
   *
   * @param empCode 사원 코드
   * @param officeId 사무실 ID
   * @param newPassword 새 비밀번호 (SHA-1 해시된 값)
   */
  void updatePassword(@Param("empCode") String empCode, @Param("officeId") String officeId,
      @Param("newPassword") String newPassword);

  /**
   * 계정 잠금 설정
   *
   * @param empCode 사원 코드
   * @param officeId 사무실 ID
   */
  void setLockYn(@Param("empCode") String empCode, @Param("officeId") String officeId);

  /**
   * 사용자 테마 업데이트
   *
   * @param empCode 사원 코드
   * @param officeId 사무실 ID
   * @param themeType 테마 타입
   */
  void updateThemeType(@Param("empCode") String empCode, @Param("officeId") String officeId,
      @Param("themeType") String themeType);

  /**
   * 사용자 환경 설정 업데이트
   *
   * @param empCode 사원 코드
   * @param officeId 사무실 ID
   * @param themeType 테마 타입
   * @param emailId 이메일 ID
   * @param emailReceiveYn 이메일 수신 여부
   * @param langType 언어 타입
   * @param mainType 메인 타입
   */
  void updateUserEnv(@Param("empCode") String empCode, @Param("officeId") String officeId,
      @Param("themeType") String themeType, @Param("emailId") String emailId,
      @Param("emailReceiveYn") String emailReceiveYn, @Param("langType") String langType,
      @Param("mainType") String mainType);

  /**
   * 비밀번호 초기화 플래그 업데이트
   *
   * @param empCode 사원 코드
   * @param officeId 사무실 ID
   * @param pwInit 비밀번호 초기화 플래그 (Y/N)
   */
  void updatePasswordInitFlag(@Param("empCode") String empCode, @Param("officeId") String officeId,
      @Param("pwInit") String pwInit);
}
