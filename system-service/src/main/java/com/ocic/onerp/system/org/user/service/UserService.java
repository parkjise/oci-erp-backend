/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserService.java (system-service)
 * 설명        : 사용자(사원) 관리 서비스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.user.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.page.PageResponse;
import com.ocic.onerp.system.org.user.dto.UserDto;
import com.ocic.onerp.system.org.user.dto.UserSearchRequest;
import com.ocic.onerp.system.org.user.mapper.UserMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

  private final UserMapper userMapper;
  private final PasswordEncoder passwordEncoder;

  /**
   * <pre>
   * 1. MethodName : findUsers
   * 2. Description: 페이징 처리된 모든 사용자 정보를 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 페이징 처리된 사용자 목록 {@link PageResponse}
   */
  @Transactional(readOnly = true)
  public PageResponse<UserDto> findUsers(UserSearchRequest searchRequest) {

    PageHelper.startPage(searchRequest.getPageNum(), searchRequest.getPageSize());

    String officeId = OnerpConstants.DEFAULT_OFFICE_ID;
    searchRequest.setOfficeId(officeId);

    List<UserDto> users = userMapper.findUsers(searchRequest);
    PageInfo<UserDto> pageInfo = new PageInfo<>(users);

    return new PageResponse<>(pageInfo);
  }

  /**
   * <pre>
   * 1. MethodName : findAllUsers
   * 2. Description: 페이징 처리 없이 모든 사용자 정보를 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO (페이징 파라미터 무시)
   * @return 사용자 목록
   */
  @Transactional(readOnly = true)
  public List<UserDto> findAllUsers(UserSearchRequest searchRequest) {
    // PageHelper 완전히 비활성화 (페이징 없이 전체 조회)
    // PageHelper.clearPage()를 먼저 호출하여 ThreadLocal 정리
    PageHelper.clearPage();

    // PageHelper가 자동 페이징을 적용하지 않도록 명시적으로 전체 조회 설정
    // Integer.MAX_VALUE를 사용하여 모든 데이터를 가져오도록 설정
    PageHelper.startPage(1, Integer.MAX_VALUE, false);

    String officeId = OnerpConstants.DEFAULT_OFFICE_ID;

    // 페이징 파라미터 없이 직접 파라미터를 전달하여 PageHelper 자동 페이징 방지
    // AS-IS와 동일하게 useYn이 "ALL"이거나 null이면 "%"로 변환하여 LIKE 검색
    String useYn = searchRequest.getUseYn();
    if (useYn == null || useYn.isEmpty() || "ALL".equals(useYn)) {
      useYn = "%";
    }

    searchRequest.setOfficeId(officeId);
    searchRequest.setUseYn(useYn);

    List<UserDto> result = userMapper.findUsersWithoutPaging(searchRequest);

    // PageHelper ThreadLocal 정리
    PageHelper.clearPage();

    return result;
  }

  /**
   * <pre>
   * 1. MethodName : getUserById
   * 2. Description: 특정 사용자 ID와 회사코드로 사용자 정보를 조회합니다.
   * </pre>
   * 
   * @param empCode  사용자 코드
   * @param officeId 회사코드
   * @return 조회된 사용자 정보 DTO
   * @throws OnerpBizException {@link ErrorCode#DATA_NOT_FOUND} 해당 사용자가 없을 경우
   */
  @Transactional(readOnly = true)
  public UserDto getUserById(String empCode, String officeId) {
    return Optional.ofNullable(userMapper.findUserById(empCode, officeId))
        .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));
  }

  /**
   * <pre>
   * 1. MethodName : createUser
   * 2. Description: 새로운 사용자 정보를 등록합니다.
   * </pre>
   * 
   * @param userDto 등록할 사용자 정보 DTO
   * @return 등록된 사용자 정보 DTO (일반적으로 입력된 DTO 반환 또는 ID 포함)
   * @throws OnerpBizException {@link ErrorCode#DUPLICATE_ENTRY} 이미 존재하는 사용자인 경우
   */
  @Transactional
  public UserDto createUser(UserDto userDto) {
    if (userMapper.countUserById(userDto.getEmpCode(), userDto.getOfficeId()) > 0) {
      throw new OnerpBizException(ErrorCode.DUPLICATE_ENTRY);
    }
    // 등록 시 비밀번호를 사번+"123!" 형태로 고정값 설정 (auth-service resetPassword 참고)
    String initialPassword = userDto.getEmpCode() + "123!";
    String encodedPassword = passwordEncoder.encode(initialPassword);
    userDto.setPassword(encodedPassword);
    userMapper.insertUser(userDto);
    // DTO에서 password 필드 제거 (보안상 API 응답에 포함하지 않음)
    userDto.setPassword(null);
    return userDto;
  }

  /**
   * <pre>
   * 1. MethodName : updateUser
   * 2. Description: 사용자 정보를 업데이트합니다.
   * </pre>
   * 
   * @param userDto 업데이트할 사용자 정보 DTO
   * @return 업데이트된 사용자 정보 DTO
   * @throws OnerpBizException {@link ErrorCode#DATA_NOT_FOUND} 해당 사용자가 없을 경우
   */
  @Transactional
  public UserDto updateUser(UserDto userDto) {
    if (userMapper.updateUser(userDto) == 0) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
    return userDto;
  }

  /**
   * <pre>
   * 1. MethodName : deleteUser
   * 2. Description: 특정 사용자 ID와 회사코드로 사용자 정보를 삭제합니다.
   * </pre>
   * 
   * @param empCode  사용자 코드
   * @param officeId 사무실 ID
   * @throws OnerpBizException {@link ErrorCode#DATA_NOT_FOUND} 해당 사용자가 없을 경우
   */
  @Transactional
  public void deleteUser(String empCode, String officeId) {
    if (userMapper.deleteUser(empCode, officeId) == 0) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
  }

  /**
   * <pre>
   * 1. MethodName : toggleApplUseYn
   * 2. Description: 전자결재 사용 여부를 토글합니다.
   * </pre>
   * 
   * @param officeId  사무실 ID
   * @param empCode   사용자 코드
   * @param applUseYn 전자결재 사용 여부 (YES 또는 NO)
   * @throws OnerpBizException {@link ErrorCode#DATA_NOT_FOUND} 해당 사용자가 없을 경우
   */
  @Transactional
  public void toggleApplUseYn(String officeId, String empCode, String applUseYn) {
    if (userMapper.updateApplUseYn(officeId, empCode, applUseYn) == 0) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
  }
}
