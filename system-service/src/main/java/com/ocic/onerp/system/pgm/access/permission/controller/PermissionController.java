/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PermissionController.java (system-service)
 * 설명        : 권한 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.access.permission.dto.MenuPickDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleTypeHistDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuHistDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleUserDto;
import com.ocic.onerp.system.pgm.access.permission.dto.UserPickDto;
import com.ocic.onerp.system.pgm.access.permission.dto.AuthTypeDto;
import com.ocic.onerp.system.pgm.access.permission.dto.request.*;
import com.ocic.onerp.system.pgm.access.permission.dto.response.RoleSaveResponse;
import com.ocic.onerp.system.pgm.access.permission.service.PermissionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 권한 관리 API
 */
@Tag(name = "권한 관리 API", description = "권한 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/pgm/access/permission")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PermissionController {

  private final PermissionService permissionService;

  // ========== 권한 타입 코드 조회 ==========
  /**
   * 권한 타입 코드 조회
   */
  @Operation(summary = "권한 타입 코드 조회", description = "권한 타입 코드 목록을 조회합니다.")
  @GetMapping("/auth-types")
  public ResponseEntity<ApiResponse<List<AuthTypeDto>>> getAuthTypes(
      @Parameter(description = "부모코드", example = "00000005") @RequestParam("parentCode") String parentCode) {
    List<AuthTypeDto> authTypes = permissionService.selectAuthType(parentCode);
    return ResponseEntity.ok(ApiResponse.success(authTypes));
  }

  // ========== 권한(Role) 관리 ==========
  /**
   * 사용자 추가를 위한 사용자 조회 (모달용)
   */
  @Operation(summary = "사용자 조회 (모달용)", description = "사용자 추가를 위해 사원 목록을 조회합니다.")
  @GetMapping("/roles/user-pick")
  public ResponseEntity<ApiResponse<List<UserPickDto>>> getUserPick(
      @Parameter(description = "권한타입", example = "EM") @RequestParam(value = "roleType", required = false) String roleType,
      @Parameter(description = "검색어(사번/성명)", example = "홍길동") @RequestParam(value = "searchText", required = false) String searchText) {
    List<UserPickDto> users = permissionService.selectUserPick(roleType, searchText);
    return ResponseEntity.ok(ApiResponse.success(users));
  }

  /**
   * 권한 목록 조회 (트리 구조)
   */
  @Operation(summary = "권한 목록 조회", description = "계층적 권한 목록을 조회합니다.")
  @GetMapping("/roles")
  public ResponseEntity<ApiResponse<List<RoleDto>>> getRoles(
      @Parameter(description = "최상위 권한번호", example = "0000000000") @RequestParam(value = "topRoleNo", required = false) String topRoleNo) {
    List<RoleDto> roles = permissionService.selectRole(topRoleNo);
    return ResponseEntity.ok(ApiResponse.success(roles));
  }

  /**
   * 권한 상세 조회
   */
  @Operation(summary = "권한 상세 조회", description = "특정 권한의 상세 정보를 조회합니다.")
  @GetMapping("/roles/{roleNo}")
  public ResponseEntity<ApiResponse<RoleDto>> getRole(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo) {
    RoleDto role = permissionService.selectRoleByRoleNo(roleNo);
    return ResponseEntity.ok(ApiResponse.success(role));
  }

  /**
   * 권한 추가
   */
  @Operation(summary = "권한 추가", description = "새로운 권한을 등록합니다.")
  @PostMapping("/roles")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> createRole(
      @Valid @RequestBody RoleSaveRequest request) {
    RoleSaveResponse response = permissionService.insertRole(request);
    return ResponseEntity.status(201).body(ApiResponse.success(response));
  }

  /**
   * 권한 수정
   */
  @Operation(summary = "권한 수정", description = "권한 정보를 수정합니다.")
  @PutMapping("/roles/{roleNo}")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> updateRole(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Valid @RequestBody RoleSaveRequest request) {
    RoleSaveResponse response = permissionService.updateRole(roleNo, request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 권한명 변경
   */
  @Operation(summary = "권한명 변경", description = "권한명만 변경합니다.")
  @PostMapping("/roles/{roleNo}/name")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> updateRoleName(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Valid @RequestBody RoleNameUpdateRequest request) {
    RoleSaveResponse response = permissionService.updateRoleName(roleNo, request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 권한 삭제
   */
  @Operation(summary = "권한 삭제", description = "권한을 삭제합니다.")
  @DeleteMapping("/roles/{roleNo}")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> deleteRole(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo) {
    RoleSaveResponse response = permissionService.deleteRole(roleNo);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 권한 복사
   */
  @Operation(summary = "권한 복사", description = "권한을 복사합니다.")
  @PostMapping("/roles/{roleNo}/copy")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> copyRole(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @RequestBody(required = false) RoleCopyRequest request) {
    if (request == null) {
      request = new RoleCopyRequest();
    }
    RoleSaveResponse response = permissionService.insertRoleCopy(roleNo, request);
    return ResponseEntity.status(201).body(ApiResponse.success(response));
  }

  // ========== 권한 사용자(RoleUser) 관리 ==========
  /**
   * 권한별 사용자 목록 조회
   */
  @Operation(summary = "권한별 사용자 목록 조회", description = "권한에 할당된 사용자 목록을 조회합니다.")
  @GetMapping("/roles/{roleNo}/users")
  public ResponseEntity<ApiResponse<List<RoleUserDto>>> getRoleUsers(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo) {
    List<RoleUserDto> users = permissionService.selectRoleUserList(roleNo);
    return ResponseEntity.ok(ApiResponse.success(users));
  }

  /**
   * 권한 사용자 저장 (추가/삭제 및 이력 저장)
   */
  @Operation(summary = "권한 사용자 저장", description = "권한에 사용자를 추가하거나 제거합니다. 변경 이력이 저장됩니다.")
  @PostMapping("/roles/{roleNo}/users")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> saveRoleUsers(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Valid @RequestBody RoleUserSaveRequest request) {
    RoleSaveResponse response = permissionService.saveRoleUser(roleNo, request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 권한 사용자 이력 조회
   */
  @Operation(summary = "권한 사용자 이력 조회", description = "권한 사용자 변경 이력을 조회합니다.")
  @GetMapping("/roles/{roleNo}/users/history")
  public ResponseEntity<ApiResponse<List<RoleTypeHistDto>>> getRoleUserHistory(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Parameter(description = "이력타입") @RequestParam(value = "hisType", required = false) String hisType,
      @Parameter(description = "변경일(시작)") @RequestParam(value = "dateFr", required = false) String dateFr,
      @Parameter(description = "변경일(종료)") @RequestParam(value = "dateTo", required = false) String dateTo,
      @Parameter(description = "검색어") @RequestParam(value = "description", required = false) String description) {
    List<RoleTypeHistDto> history = permissionService.selectRoleTypeHist(roleNo, hisType, dateFr, dateTo, description);
    return ResponseEntity.ok(ApiResponse.success(history));
  }

  // ========== 권한 메뉴(RoleMenu) 관리 ==========
  /**
   * 권한별 메뉴 목록 조회 (트리 구조)
   */
  @Operation(summary = "권한별 메뉴 목록 조회", description = "권한에 할당된 메뉴 목록을 트리 구조로 조회합니다.")
  @GetMapping("/roles/{roleNo}/menus")
  public ResponseEntity<ApiResponse<List<RoleMenuDto>>> getRoleMenus(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Parameter(description = "상위 메뉴번호", example = "00000") @RequestParam(value = "pgmNo", required = false) String pgmNo) {
    List<RoleMenuDto> menus = permissionService.selectRoleMenu(roleNo, pgmNo);
    return ResponseEntity.ok(ApiResponse.success(menus));
  }

  /**
   * 권한 메뉴 저장 (추가/삭제 및 이력 저장)
   */
  @Operation(summary = "권한 메뉴 저장", description = "권한에 메뉴를 추가하거나 제거합니다. 변경 이력이 저장됩니다.")
  @PostMapping("/roles/{roleNo}/menus")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> saveRoleMenus(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Valid @RequestBody RoleMenuSaveRequest request) {
    RoleSaveResponse response = permissionService.saveRoleMenu(roleNo, request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 권한 메뉴 이력 조회
   */
  @Operation(summary = "권한 메뉴 이력 조회", description = "권한 메뉴 변경 이력을 조회합니다.")
  @GetMapping("/roles/{roleNo}/menus/history")
  public ResponseEntity<ApiResponse<List<RoleMenuHistDto>>> getRoleMenuHistory(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Parameter(description = "이력타입") @RequestParam(value = "hisType", required = false) String hisType,
      @Parameter(description = "변경일(시작)") @RequestParam(value = "dateFr", required = false) String dateFr,
      @Parameter(description = "변경일(종료)") @RequestParam(value = "dateTo", required = false) String dateTo,
      @Parameter(description = "검색어") @RequestParam(value = "description", required = false) String description) {
    List<RoleMenuHistDto> history = permissionService.selectRoleMenuHist(roleNo, hisType, dateFr, dateTo, description);
    return ResponseEntity.ok(ApiResponse.success(history));
  }

  /**
   * 메뉴 설정을 위한 전체 메뉴 목록 조회
   */
  @Operation(summary = "메뉴 설정을 위한 전체 메뉴 목록 조회", description = "메뉴 설정을 위해 전체 메뉴를 조회하고 권한 할당 여부를 반환합니다.")
  @GetMapping("/roles/{roleNo}/menu-pick")
  public ResponseEntity<ApiResponse<List<MenuPickDto>>> getRoleMenuPick(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Parameter(description = "메뉴번호", example = "00000") @RequestParam(value = "pgmNo", required = false) String pgmNo) {
    List<MenuPickDto> menus = permissionService.selectRoleMenuPick(roleNo, pgmNo);
    return ResponseEntity.ok(ApiResponse.success(menus));
  }

  // ========== 권한 메뉴 객체(버튼) 관리 ==========
  /**
   * 버튼 권한 목록 조회
   */
  @Operation(summary = "버튼 권한 목록 조회", description = "특정 권한과 메뉴에 대한 버튼 권한 목록을 조회합니다.")
  @GetMapping("/roles/{roleNo}/menus/{pgmNo}/buttons")
  public ResponseEntity<ApiResponse<List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto>>> getRoleMenuButtons(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Parameter(in = ParameterIn.PATH, description = "메뉴번호", example = "00001", required = true) @PathVariable("pgmNo") String pgmNo) {
    List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto> buttons = permissionService
        .selectRoleMenuWinObjList(roleNo, pgmNo);
    return ResponseEntity.ok(ApiResponse.success(buttons));
  }

  /**
   * 버튼 권한 저장
   */
  @Operation(summary = "버튼 권한 저장", description = "특정 권한과 메뉴에 대한 버튼 권한을 저장합니다.")
  @PostMapping("/roles/{roleNo}/menus/{pgmNo}/buttons")
  public ResponseEntity<ApiResponse<RoleSaveResponse>> saveRoleMenuButtons(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Parameter(in = ParameterIn.PATH, description = "메뉴번호", example = "00001", required = true) @PathVariable("pgmNo") String pgmNo,
      @Valid @RequestBody RoleMenuWinObjSaveRequest request) {
    RoleSaveResponse response = permissionService.saveRoleMenuWinObj(roleNo, pgmNo, request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  /**
   * 버튼 권한 이력 조회
   */
  @Operation(summary = "버튼 권한 이력 조회", description = "특정 권한 및 메뉴의 버튼 권한 변경 이력을 조회합니다.")
  @GetMapping("/roles/{roleNo}/menus/{pgmNo}/buttons/history")
  public ResponseEntity<ApiResponse<List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjHistDto>>> getRoleMenuButtonsHistory(
      @Parameter(in = ParameterIn.PATH, description = "권한번호", example = "0000000001", required = true) @PathVariable("roleNo") String roleNo,
      @Parameter(in = ParameterIn.PATH, description = "메뉴번호", example = "91906", required = true) @PathVariable("pgmNo") String pgmNo,
      @Parameter(description = "이력타입") @RequestParam(value = "hisType", required = false) String hisType,
      @Parameter(description = "변경일(시작)") @RequestParam(value = "dateFr", required = false) String dateFr,
      @Parameter(description = "변경일(종료)") @RequestParam(value = "dateTo", required = false) String dateTo,
      @Parameter(description = "검색어") @RequestParam(value = "description", required = false) String description) {
    List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjHistDto> history = permissionService
        .selectRoleMenuWinObjHist(roleNo, pgmNo, hisType, dateFr, dateTo, description);
    return ResponseEntity.ok(ApiResponse.success(history));
  }

  /**
   * 로그인한 사용자의 다중 권한을 고려한 버튼 권한 목록 조회
   */
  @Operation(summary = "사용자 버튼 권한 조회", description = "로그인한 사용자의 모든 역할을 고려하여 특정 메뉴의 버튼 권한 목록을 조회합니다.")
  @GetMapping("/role-menu-buttons/{pgmNo}")
  public ResponseEntity<ApiResponse<List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto>>> getRoleMenuButtonsByCurrentUser(
      @Parameter(in = ParameterIn.PATH, description = "메뉴번호", example = "91906", required = true) @PathVariable("pgmNo") String pgmNo) {
    List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto> buttons = permissionService
        .selectRoleMenuWinObjListByCurrentUser(pgmNo);
    return ResponseEntity.ok(ApiResponse.success(buttons));
  }
}
