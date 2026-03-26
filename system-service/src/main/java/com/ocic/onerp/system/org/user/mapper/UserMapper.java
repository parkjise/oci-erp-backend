/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserMapper.java (system-service)
 * 설명        : 사용자(사원) 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.user.mapper;

import com.ocic.onerp.system.org.user.dto.UserDto;
import com.ocic.onerp.system.org.user.dto.UserSearchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper {

  /**
   * <pre>
   * 1. MethodName : findAllUsers
   * 2. Description: 모든 사용자 정보를 조회합니다. (PageHelper에 의해 페이징 처리됩니다)
   * </pre>
   * 
   * @return 사용자 목록 (PageHelper를 사용하면 이 리스트가 Page 객체로 반환될 수 있습니다)
   */
  List<UserDto> findAllUsers();

  /**
   * <pre>
   * 1. MethodName : findUserById
   * 2. Description: 특정 사용자 ID와 회사코드로 사용자 정보를 조회합니다.
   * </pre>
   * 
   * @param empCode 사용자 코드
   * @param officeId 사무실 ID
   * @return 조회된 사용자 정보 DTO. 없으면 null 반환.
   */
  UserDto findUserById(@Param("empCode") String empCode,
      @Param("officeId") String officeId);

  /**
   * <pre>
   * 1. MethodName : insertUser
   * 2. Description: 새로운 사용자 정보를 등록합니다.
   * </pre>
   * 
   * @param userDto 등록할 사용자 정보 DTO
   * @return 삽입된 레코드 수
   */
  int insertUser(UserDto userDto);

  /**
   * <pre>
   * 1. MethodName : updateUser
   * 2. Description: 사용자 정보를 업데이트합니다.
   * </pre>
   * 
   * @param userDto 업데이트할 사용자 정보 DTO
   * @return 업데이트된 레코드 수
   */
  int updateUser(UserDto userDto);

  /**
   * <pre>
   * 1. MethodName : deleteUser
   * 2. Description: 특정 사용자 ID와 회사코드로 사용자 정보를 삭제합니다.
   * </pre>
   * 
   * @param empCode 사용자 코드
   * @param officeId 회사코드
   * @return 삭제된 레코드 수
   */
  int deleteUser(@Param("empCode") String empCode, @Param("officeId") String officeId);

  /**
   * <pre>
   * 1. MethodName : countUserById
   * 2. Description: 특정 사용자 ID와 회사코드를 가진 사용자의 수를 조회합니다. (중복 체크용)
   * </pre>
   * 
   * @param empCode 사용자 코드
   * @param officeId 회사코드
   * @return 사용자 수
   */
  int countUserById(@Param("empCode") String empCode, @Param("officeId") String officeId);

  /**
   * 동적 검색: 이름(부분검색) 및 부서 조건을 사용한 검색 namePattern은 SQL LIKE 패턴(%...%) 형태로 전달됩니다. null이면 해당 조건 생략.
   */
  List<UserDto> findUsers(UserSearchRequest searchRequest);

  /**
   * 동적 검색: 페이징 없이 전체 조회 (PageHelper 자동 페이징 방지용)
   */
  List<UserDto> findUsersWithoutPaging(UserSearchRequest searchRequest);

  /**
   * <pre>
   * 1. MethodName : updateApplUseYn
   * 2. Description: 전자결재 사용 여부를 업데이트합니다.
   * </pre>
   * 
   * @param officeId 사무실 ID
   * @param empCode 사용자 코드
   * @param applUseYn 전자결재 사용 여부 (YES 또는 NO)
   * @return 업데이트된 레코드 수
   */
  int updateApplUseYn(@Param("officeId") String officeId, @Param("empCode") String empCode, @Param("applUseYn") String applUseYn);
}

