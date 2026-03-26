/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UserController.java (system-service)
 * 설명        : 사용자(사원) 정보 API 컨트롤러
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.page.PageResponse;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.system.org.user.dto.UserDto;
import com.ocic.onerp.system.org.user.dto.UserSearchRequest;
import com.ocic.onerp.system.org.user.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "사용자 API", description = "사용자(사원) 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/org/user")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class UserController {

  private final UserService userService;

  /** Spring Security 컨텍스트에서 사용자 정보를 가져오는 유틸리티 */
  private final SecurityContextUtils securityContextUtils;

  /**
   * <pre>
   * 1. MethodName : getMyInfo
   * 2. Description: 현재 로그인한 사용자(JWT 토큰 기반)의 상세 정보를 조회합니다.
   *                 SecurityContext에서 인증된 사용자 정보를 가져옵니다.
   *                 Gateway에서 검증된 사용자 정보가 InternalUserAuthenticationFilter에 의해
   *                 SecurityContext에 설정되어 있습니다.
   * </pre>
   * 
   * @return 조회된 User 객체를 포함하는 ResponseEntity
   */
  @Operation(summary = "내 사용자 정보 조회", description = "현재 로그인한 사용자(JWT 토큰 기반)의 상세 정보를 조회합니다.")
  @GetMapping("/me")
  public ResponseEntity<ApiResponse<UserDto>> getMyInfo() {
    // SecurityContext에서 현재 인증된 사용자의 empCode 가져오기
    String empCode = securityContextUtils.getCurrentEmpCode()
        .orElseThrow(() -> new OnerpBizException(ErrorCode.UNAUTHORIZED));

    log.info("Request for user info for empCode: {}", empCode);
    UserDto user = userService.getUserById(empCode, OnerpConstants.DEFAULT_OFFICE_ID);
    return ResponseEntity.ok(ApiResponse.success(user));
  }

  /**
   * <pre>
   * 1. MethodName : getAllUsers
   * 2. Description: 페이징 처리된 모든 사용자 정보를 조회합니다.
   * </pre>
   */
  @Operation(summary = "사용자 검색 (페이징)", description = "시스템에 등록된 사용자 정보를 페이징하여 검색조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<PageResponse<UserDto>>> getAllUsers(
      @Valid @ModelAttribute UserSearchRequest userSearchRequest) {
    PageResponse<UserDto> users = userService.findUsers(userSearchRequest);
    return ResponseEntity.ok(ApiResponse.success(users));
  }

  /**
   * <pre>
   * 1. MethodName : getAllUsersWithoutPaging
   * 2. Description: 페이징 처리 없이 모든 사용자 정보를 조회합니다.
   * </pre>
   */
  @Operation(summary = "사용자 전체 조회 (페이징 없음)", description = "시스템에 등록된 모든 사용자 정보를 페이징 없이 조회합니다.")
  @GetMapping("/all")
  public ResponseEntity<ApiResponse<List<UserDto>>> getAllUsersWithoutPaging(
      @Parameter(description = "사용자 이름 (부분일치)", required = false) @RequestParam(value = "empName", required = false) String empName,
      @Parameter(description = "부서 코드 또는 명칭", required = false) @RequestParam(value = "department", required = false) String department,
      @Parameter(description = "사용자 코드 (정확 검색)", required = false) @RequestParam(value = "empCode", required = false) String empCode,
      @Parameter(description = "사용 여부 (ALL: 전체, Y: 사용, N: 미사용)", required = false) @RequestParam(value = "useYn", required = false) String useYn) {
    UserSearchRequest searchRequest = UserSearchRequest.builder()
        .empName(empName)
        .department(department)
        .empCode(empCode)
        .useYn(useYn != null ? useYn : "ALL")
        .build();

    List<UserDto> users = userService.findAllUsers(searchRequest);
    return ResponseEntity.ok(ApiResponse.success(users));
  }

  /**
   * <pre>
   * 1. MethodName : getUserById
   * 2. Description: 특정 사용자 ID와 사무실 ID로 사용자 정보를 조회합니다.
   * </pre>
   */
  @Operation(summary = "사용자 상세 조회", description = "특정 사용자 ID로 사용자 정보를 조회합니다.")
  @GetMapping("/{empCode}")
  public ResponseEntity<ApiResponse<UserDto>> getUserById(
      @Parameter(in = ParameterIn.PATH, name = "empCode", description = "사용자 코드", example = "EMP001", required = true) @PathVariable("empCode") String empCode) {
    UserDto user = userService.getUserById(empCode, OnerpConstants.DEFAULT_OFFICE_ID);
    return ResponseEntity.ok(ApiResponse.success(user));
  }

  /**
   * <pre>
   * 1. MethodName : createUser
   * 2. Description: 새로운 사용자 정보를 등록합니다.
   * </pre>
   */
  @Operation(summary = "사용자 등록", description = "새로운 사용자 정보를 등록합니다.")
  @PostMapping
  public ResponseEntity<ApiResponse<UserDto>> createUser(
      @Valid @RequestBody UserDto userDto) {
    UserDto createdUser = userService.createUser(userDto);
    return ResponseEntity.status(201).body(ApiResponse.success(createdUser));
  }

  /**
   * <pre>
   * 1. MethodName : updateUser
   * 2. Description: 사용자 정보를 업데이트합니다.
   * </pre>
   */
  @Operation(summary = "사용자 정보 업데이트", description = "특정 사용자의 정보를 업데이트합니다.")
  @PutMapping("/{empCode}")
  public ResponseEntity<ApiResponse<UserDto>> updateUser(
      @Parameter(description = "사용자 코드", example = "NEW_EMP01") @PathVariable("empCode") String empCode,
      @Valid @RequestBody UserDto userDto) {
    // 경로 변수와 DTO의 ID 일치 확인 (필요시)
    userDto.setEmpCode(empCode);
    userDto.setOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    UserDto updatedUser = userService.updateUser(userDto);
    return ResponseEntity.ok(ApiResponse.success(updatedUser));
  }

  /**
   * <pre>
   * 1. MethodName : deleteUser
   * 2. Description: 특정 사용자 ID로 사용자 정보를 삭제합니다.
   * </pre>
   */
  @Operation(summary = "사용자 삭제", description = "특정 사용자 ID로 사용자 정보를 삭제합니다.")
  @DeleteMapping("/{empCode}")
  public ResponseEntity<ApiResponse<Void>> deleteUser(
      @Parameter(description = "사용자 코드", example = "EMP001") @PathVariable("empCode") String empCode) {
    userService.deleteUser(empCode, OnerpConstants.DEFAULT_OFFICE_ID);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * <pre>
   * 1. MethodName : toggleApplUseYn
   * 2. Description: 전자결재 사용 여부를 토글합니다.
   * </pre>
   */
  @Operation(summary = "전자결재 사용 여부 토글", description = "사용자의 전자결재 사용 여부를 변경합니다.")
  @PostMapping("/toggleApplUseYn")
  public ResponseEntity<ApiResponse<Void>> toggleApplUseYn(
      @Valid @RequestBody ToggleApplUseYnRequest request) {
    userService.toggleApplUseYn(request.getOfficeId(), request.getEmpCode(), request.getApplUseYn());
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  /**
   * 전자결재 사용 여부 토글 요청 DTO
   */
  public static class ToggleApplUseYnRequest {
    private String officeId;
    private String empCode;
    private String applUseYn;

    public String getOfficeId() {
      return officeId;
    }

    public void setOfficeId(String officeId) {
      this.officeId = officeId;
    }

    public String getEmpCode() {
      return empCode;
    }

    public void setEmpCode(String empCode) {
      this.empCode = empCode;
    }

    public String getApplUseYn() {
      return applUseYn;
    }

    public void setApplUseYn(String applUseYn) {
      this.applUseYn = applUseYn;
    }
  }
}
