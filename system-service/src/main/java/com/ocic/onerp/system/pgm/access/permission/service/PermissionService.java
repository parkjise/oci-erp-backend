/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PermissionService.java (system-service)
 * 설명        : 권한 관리 서비스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.system.pgm.access.permission.dto.MenuPickDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuHistDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleTypeHistDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleUserDto;
import com.ocic.onerp.system.pgm.access.permission.dto.UserPickDto;
import com.ocic.onerp.system.pgm.access.permission.dto.AuthTypeDto;
import com.ocic.onerp.system.pgm.access.permission.dto.request.*;
import com.ocic.onerp.system.pgm.access.permission.dto.response.RoleSaveResponse;
import com.ocic.onerp.system.pgm.access.permission.mapper.PermissionMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 권한 관리 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PermissionService {

  private final PermissionMapper permissionMapper;
  private final SecurityContextUtils securityContextUtils;

  // ========== 권한 타입 코드 조회 ==========
  /**
   * 권한 타입 코드 조회
   */
  @Transactional(readOnly = true)
  public List<AuthTypeDto> selectAuthType(String parentCode) {
    String officeId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectAuthType(officeId, parentCode);
  }

  // ========== 권한(Role) 관리 ==========
  /**
   * 권한 목록 조회 (트리 구조)
   */
  @Transactional(readOnly = true)
  public List<RoleDto> selectRole(String topRoleNo) {
    RoleSearchRequest request = RoleSearchRequest.builder()
        .systemId(OnerpConstants.DEFAULT_OFFICE_ID)
        .topRoleNo(topRoleNo != null ? topRoleNo : "0000000000")
        .build();
    return permissionMapper.selectRole(request);
  }

  /**
   * 권한 상세 조회
   */
  @Transactional(readOnly = true)
  public RoleDto selectRoleByRoleNo(String roleNo) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    RoleDto role = permissionMapper.selectRoleByRoleNo(systemId, roleNo);
    if (role == null) {
      throw new OnerpBizException("MSG_SY_0121");
    }
    return role;
  }

  /**
   * 권한 등록
   */
  @Transactional
  public RoleSaveResponse insertRole(RoleSaveRequest request) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;

    // 권한번호 생성
    String roleNo = request.getRoleNo();
    if (roleNo == null || roleNo.isEmpty()) {
      roleNo = permissionMapper.getMaxRoleNo(systemId);
      if (roleNo == null) {
        roleNo = "0000000001";
      }
    }

    // 부모 권한번호 설정
    String parentRoleNo = request.getParentRoleNo();
    if (parentRoleNo == null || parentRoleNo.isEmpty()) {
      parentRoleNo = "0000000000";
    }

    // 레벨 타입에 따른 부모 권한번호 조정
    if ("E".equals(request.getLevelType())) {
      // 동일 레벨: 선택된 권한의 부모를 부모로 설정
      RoleDto selectedRole = permissionMapper.selectRoleByRoleNo(systemId, parentRoleNo);
      if (selectedRole != null) {
        parentRoleNo = selectedRole.getParentRoleNo() != null ? selectedRole.getParentRoleNo() : "0000000000";
      }
    }

    RoleDto roleDto = RoleDto.builder()
        .systemId(systemId)
        .roleNo(roleNo)
        .roleType(request.getRoleType())
        .parentRoleNo(parentRoleNo)
        .roleName(request.getRoleName())
        .sort(request.getSort() != null ? request.getSort() : 0)
        .defaultRoleYn(request.getDefaultRoleYn() != null ? request.getDefaultRoleYn() : "N")
        .build();

    permissionMapper.insertRole(roleDto);

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(roleNo)
        .message("저장 성공")
        .build();
  }

  /**
   * 권한 수정
   */
  @Transactional
  public RoleSaveResponse updateRole(String roleNo, RoleSaveRequest request) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;

    RoleDto existingRole = permissionMapper.selectRoleByRoleNo(systemId, roleNo);
    if (existingRole == null) {
      throw new OnerpBizException("MSG_SY_0121");
    }

    RoleDto roleDto = RoleDto.builder()
        .systemId(systemId)
        .roleNo(roleNo)
        .roleType(request.getRoleType())
        .parentRoleNo(request.getParentRoleNo() != null ? request.getParentRoleNo() : existingRole.getParentRoleNo())
        .roleName(request.getRoleName())
        .sort(request.getSort() != null ? request.getSort() : existingRole.getSort())
        .defaultRoleYn(
            request.getDefaultRoleYn() != null ? request.getDefaultRoleYn() : existingRole.getDefaultRoleYn())
        .build();

    permissionMapper.updateRole(roleDto);

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(roleNo)
        .message("수정 성공")
        .build();
  }

  /**
   * 권한명 변경
   */
  @Transactional
  public RoleSaveResponse updateRoleName(String roleNo, RoleNameUpdateRequest request) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;

    RoleDto existingRole = permissionMapper.selectRoleByRoleNo(systemId, roleNo);
    if (existingRole == null) {
      throw new OnerpBizException("MSG_SY_0121");
    }

    permissionMapper.updateRoleName(systemId, roleNo, request.getRoleName());

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(roleNo)
        .message("변경 성공")
        .build();
  }

  /**
   * 권한 삭제
   */
  @Transactional
  public RoleSaveResponse deleteRole(String roleNo) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;

    // 하위 권한 존재 여부 확인
    int childCount = permissionMapper.countChildRole(systemId, roleNo);
    if (childCount > 0) {
      throw new OnerpBizException("MSG_SY_0122");
    }

    permissionMapper.deleteRole(systemId, roleNo);

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(roleNo)
        .message("삭제 성공")
        .build();
  }

  /**
   * 권한 복사
   */
  @Transactional
  public RoleSaveResponse insertRoleCopy(String roleNo, RoleCopyRequest request) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    String userId = request.getUserId() != null ? request.getUserId()
        : securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");

    // 원본 권한 존재 확인
    RoleDto originalRole = permissionMapper.selectRoleByRoleNo(systemId, roleNo);
    if (originalRole == null) {
      throw new OnerpBizException("MSG_SY_0121");
    }

    int result = permissionMapper.insertRoleCopy(systemId, roleNo, userId);
    if (result == 0) {
      throw new OnerpBizException("MSG_SY_0123");
    }

    // 복사된 권한번호 조회
    String newRoleNo = permissionMapper.getMaxRoleNo(systemId);
    // 최대값이므로 -1 해야 함
    if (newRoleNo != null) {
      try {
        int roleNoInt = Integer.parseInt(newRoleNo) - 1;
        newRoleNo = String.format("%010d", roleNoInt);
      } catch (NumberFormatException e) {
        log.warn("권한번호 파싱 실패: {}", newRoleNo);
      }
    }

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(newRoleNo)
        .message("복사 성공")
        .build();
  }

  // ========== 권한 사용자(RoleUser) 관리 ==========
  /**
   * 권한별 사용자 목록 조회
   */
  @Transactional(readOnly = true)
  public List<RoleUserDto> selectRoleUserList(String roleNo) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectRoleUserList(systemId, roleNo);
  }

  /**
   * 권한 사용자 저장 (추가/삭제 및 이력 저장)
   */
  @Transactional
  public RoleSaveResponse saveRoleUser(String roleNo, RoleUserSaveRequest request) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;

    // 추가할 사용자 등록
    if (request.getInsertUsers() != null && !request.getInsertUsers().isEmpty()) {
      for (RoleUserDto userDto : request.getInsertUsers()) {
        userDto.setSystemId(systemId);
        userDto.setRoleNo(roleNo);
        userDto.setRoleType(request.getRoleType());
        // 감사 필드는 인터셉터에서 자동 설정

        permissionMapper.insertRoleUser(userDto);

        // 이력 저장 (hisUser, programId, terminalId는 인터셉터에서 자동 설정)
        RoleTypeHistDto roleTypeHistDto = RoleTypeHistDto.builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .typeId(userDto.getTypeId())
            .typeName(userDto.getTypeName())
            .roleType(request.getRoleType())
            .description(request.getDescription())
            .hisType("I")
            .build();
        permissionMapper.insertRoleTypeHist(roleTypeHistDto);
      }
    }

    // 삭제할 사용자 제거
    if (request.getDeleteUsers() != null && !request.getDeleteUsers().isEmpty()) {
      for (RoleUserDto userDto : request.getDeleteUsers()) {
        permissionMapper.deleteRoleUser(systemId, roleNo, userDto.getTypeId());

        // 이력 저장 (hisUser, programId, terminalId는 인터셉터에서 자동 설정)
        RoleTypeHistDto roleTypeHistDto = RoleTypeHistDto.builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .typeId(userDto.getTypeId())
            .typeName(userDto.getTypeName())
            .roleType(userDto.getRoleType())
            .description(request.getDescription())
            .hisType("D")
            .build();
        permissionMapper.insertRoleTypeHist(roleTypeHistDto);
      }
    }

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(roleNo)
        .message("저장 성공")
        .build();
  }

  /**
   * 권한 사용자 이력 조회
   */
  @Transactional(readOnly = true)
  public List<RoleTypeHistDto> selectRoleTypeHist(String roleNo, String hisType, String dateFr, String dateTo,
      String description) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectRoleTypeHist(systemId, roleNo, hisType, dateFr, dateTo, description);
  }

  /**
   * 사용자 추가를 위한 사용자 조회 (모달용)
   */
  @Transactional(readOnly = true)
  public List<UserPickDto> selectUserPick(String roleType, String searchText) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectUserPick(systemId, roleType, searchText);
  }

  // ========== 권한 메뉴(RoleMenu) 관리 ==========
  /**
   * 권한별 메뉴 목록 조회 (트리 구조)
   */
  @Transactional(readOnly = true)
  public List<RoleMenuDto> selectRoleMenu(String roleNo, String pgmNo) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectRoleMenu(systemId, roleNo, pgmNo);
  }

  /**
   * 권한 메뉴 저장 (추가/삭제 및 이력 저장)
   */
  @Transactional
  public RoleSaveResponse saveRoleMenu(String roleNo, RoleMenuSaveRequest request) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;

    // 추가할 메뉴 등록
    if (request.getInsertMenuNos() != null && !request.getInsertMenuNos().isEmpty()) {
      for (String pgmNo : request.getInsertMenuNos()) {
        RoleMenuDto roleMenuDto = RoleMenuDto.builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .pgmNo(pgmNo)
            .build();

        permissionMapper.insertRoleMenu(roleMenuDto);

        // 이력 저장 (hisUser, programId, terminalId는 인터셉터에서 자동 설정)
        RoleMenuHistDto roleMenuHistDto = RoleMenuHistDto.builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .pgmNo(pgmNo)
            .description(request.getDescription())
            .hisType("I")
            .build();
        permissionMapper.insertRoleMenuHist(roleMenuHistDto);
      }
    }

    // 삭제할 메뉴 제거
    if (request.getDeleteMenuNos() != null && !request.getDeleteMenuNos().isEmpty()) {
      for (String pgmNo : request.getDeleteMenuNos()) {
        permissionMapper.deleteRoleMenu(systemId, roleNo, pgmNo);

        // 이력 저장 (hisUser, programId, terminalId는 인터셉터에서 자동 설정)
        RoleMenuHistDto roleMenuHistDto = RoleMenuHistDto.builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .pgmNo(pgmNo)
            .description(request.getDescription())
            .hisType("D")
            .build();
        permissionMapper.insertRoleMenuHist(roleMenuHistDto);
      }
    }

    // 복구할 메뉴 등록
    if (request.getRestoreMenuNos() != null && !request.getRestoreMenuNos().isEmpty()) {
      for (String pgmNo : request.getRestoreMenuNos()) {
        RoleMenuDto roleMenuDto = RoleMenuDto.builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .pgmNo(pgmNo)
            .build();

        permissionMapper.insertRoleMenu(roleMenuDto);

        // 이력 저장 (hisUser, programId, terminalId는 인터셉터에서 자동 설정)
        RoleMenuHistDto roleMenuHistDto = RoleMenuHistDto.builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .pgmNo(pgmNo)
            .description(request.getDescription())
            .hisType("R")
            .build();
        permissionMapper.insertRoleMenuHist(roleMenuHistDto);
      }
    }

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(roleNo)
        .message("저장 성공")
        .build();
  }

  /**
   * 권한 메뉴 이력 조회
   */
  @Transactional(readOnly = true)
  public List<RoleMenuHistDto> selectRoleMenuHist(String roleNo, String hisType, String dateFr, String dateTo,
      String description) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectRoleMenuHist(systemId, roleNo, hisType, dateFr, dateTo, description);
  }

  /**
   * 메뉴 설정을 위한 메뉴 선택 리스트 조회
   */
  @Transactional(readOnly = true)
  public List<MenuPickDto> selectRoleMenuPick(String roleNo, String pgmNo) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectRoleMenuPick(systemId, roleNo, pgmNo);
  }

  // ========== 권한 메뉴 객체(버튼) 관리 ==========
  /**
   * 버튼 권한 목록 조회
   */
  @Transactional(readOnly = true)
  public List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto> selectRoleMenuWinObjList(
      String roleNo, String pgmNo) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectRoleMenuWinObjList(systemId, roleNo, pgmNo);
  }

  /**
   * 버튼 권한 저장
   */
  @Transactional
  public RoleSaveResponse saveRoleMenuWinObj(String roleNo, String pgmNo, RoleMenuWinObjSaveRequest request) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    String currentUser = securityContextUtils.getCurrentUserIdOrSystem();

    // 1. 새로운 버튼 권한 등록 및 이력 저장 (Merge 방식)
    if (request.getButtons() != null && !request.getButtons().isEmpty()) {
      for (com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto button : request.getButtons()) {
        button.setSystemId(systemId);
        button.setRoleNo(roleNo);
        button.setPgmNo(pgmNo);

        // 이력 저장 객체 생성
        com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjHistDto hist = com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjHistDto
            .builder()
            .systemId(systemId)
            .roleNo(roleNo)
            .pgmNo(pgmNo)
            .objectId(button.getObjectId())
            .objectType(button.getObjectType())
            .roleEnabled(button.getRoleEnabled())
            .retrieveEnabled(button.getRetrieveEnabled())
            .createEnabled(button.getCreateEnabled())
            .updateEnabled(button.getUpdateEnabled())
            .deleteEnabled(button.getDeleteEnabled())
            .hisType("U") // Update (Merge)
            .hisUser(currentUser)
            .description(request.getDescription())
            .build();

        // 이력 먼저 저장 후 Upsert 수행
        permissionMapper.insertRoleMenuWinObjHist(hist);
        permissionMapper.upsertRoleMenuWinObj(button);
      }
    }

    return RoleSaveResponse.builder()
        .result("S")
        .roleNo(roleNo)
        .message("저장 성공")
        .build();
  }

  /**
   * 버튼 권한 이력 조회
   */
  @Transactional(readOnly = true)
  public List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjHistDto> selectRoleMenuWinObjHist(
      String roleNo, String pgmNo, String hisType, String dateFr, String dateTo, String description) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;
    return permissionMapper.selectRoleMenuWinObjHist(systemId, roleNo, pgmNo, hisType, dateFr, dateTo, description);
  }

  /**
   * 로그인한 사용자의 다중 권한을 고려한 버튼 권한 목록 조회
   */
  @Transactional(readOnly = true)
  public List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto> selectRoleMenuWinObjListByCurrentUser(
      String pgmNo) {
    String systemId = OnerpConstants.DEFAULT_OFFICE_ID;

    // 현재 로그인한 사용자의 역할 목록 추출
    List<String> roleNos = securityContextUtils.getCurrentUserPrincipal()
        .map(principal -> {
          String roles = principal.getRoles();
          if (roles == null || roles.isEmpty()) {
            return List.of("ROLE_USER"); // 기본 권한
          }
          return java.util.Arrays.asList(roles.split(","));
        })
        .orElse(List.of("ROLE_USER"));

    return permissionMapper.selectRoleMenuWinObjListByUserRoles(systemId, pgmNo, roleNos);
  }
}
