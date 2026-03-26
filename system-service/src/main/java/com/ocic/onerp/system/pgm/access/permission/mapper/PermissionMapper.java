/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PermissionMapper.java (system-service)
 * 설명        : 권한 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.mapper;

import com.ocic.onerp.system.pgm.access.permission.dto.RoleDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuHistDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleTypeHistDto;
import com.ocic.onerp.system.pgm.access.permission.dto.RoleUserDto;
import com.ocic.onerp.system.pgm.access.permission.dto.AuthTypeDto;
import com.ocic.onerp.system.pgm.access.permission.dto.MenuPickDto;
import com.ocic.onerp.system.pgm.access.permission.dto.UserPickDto;
import com.ocic.onerp.system.pgm.access.permission.dto.request.RoleSearchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PermissionMapper {

        // ========== 권한 타입 코드 조회 ==========
        /**
         * 권한 타입 코드 조회
         */
        List<AuthTypeDto> selectAuthType(@Param("officeId") String officeId, @Param("parentCode") String parentCode);

        // ========== 권한(Role) 관리 ==========
        /**
         * 권한 목록 조회 (트리 구조)
         */
        List<RoleDto> selectRole(RoleSearchRequest request);

        /**
         * 권한 상세 조회
         */
        RoleDto selectRoleByRoleNo(@Param("systemId") String systemId, @Param("roleNo") String roleNo);

        /**
         * 권한 등록
         */
        int insertRole(RoleDto roleDto);

        /**
         * 권한 수정
         */
        int updateRole(RoleDto roleDto);

        /**
         * 권한명 변경
         */
        int updateRoleName(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("roleName") String roleName);

        /**
         * 권한 삭제
         */
        int deleteRole(@Param("systemId") String systemId, @Param("roleNo") String roleNo);

        /**
         * 권한 복사
         */
        int insertRoleCopy(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("userId") String userId);

        /**
         * 최대 권한번호 조회
         */
        String getMaxRoleNo(@Param("systemId") String systemId);

        /**
         * 하위 권한 존재 여부 확인
         */
        int countChildRole(@Param("systemId") String systemId, @Param("roleNo") String roleNo);

        // ========== 권한 사용자(RoleUser) 관리 ==========
        /**
         * 권한별 사용자 목록 조회
         */
        List<RoleUserDto> selectRoleUserList(@Param("systemId") String systemId, @Param("roleNo") String roleNo);

        /**
         * 권한 사용자 등록
         */
        int insertRoleUser(RoleUserDto roleUserDto);

        /**
         * 권한 사용자 삭제
         */
        int deleteRoleUser(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("typeId") String typeId);

        /**
         * 권한 사용자 이력 저장
         */
        int insertRoleTypeHist(RoleTypeHistDto roleTypeHistDto);

        /**
         * 권한 사용자 이력 조회
         */
        List<RoleTypeHistDto> selectRoleTypeHist(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("hisType") String hisType, @Param("dateFr") String dateFr,
                        @Param("dateTo") String dateTo,
                        @Param("description") String description);

        /**
         * 사용자 추가를 위한 사용자 조회 (모달용)
         */
        List<UserPickDto> selectUserPick(@Param("systemId") String systemId, @Param("roleType") String roleType,
                        @Param("searchText") String searchText);

        // ========== 권한 메뉴(RoleMenu) 관리 ==========
        /**
         * 권한별 메뉴 목록 조회 (트리 구조)
         */
        List<RoleMenuDto> selectRoleMenu(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("pgmNo") String pgmNo);

        /**
         * 권한 메뉴 등록
         */
        int insertRoleMenu(RoleMenuDto roleMenuDto);

        /**
         * 권한 메뉴 삭제
         */
        int deleteRoleMenu(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("pgmNo") String pgmNo);

        /**
         * 권한 메뉴 이력 저장
         */
        int insertRoleMenuHist(RoleMenuHistDto roleMenuHistDto);

        /**
         * 권한 메뉴 이력 조회
         */
        List<RoleMenuHistDto> selectRoleMenuHist(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("hisType") String hisType, @Param("dateFr") String dateFr,
                        @Param("dateTo") String dateTo,
                        @Param("description") String description);

        /**
         * 메뉴 설정을 위한 메뉴 선택 리스트 조회
         */
        List<MenuPickDto> selectRoleMenuPick(@Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("pgmNo") String pgmNo);

        // ========== 권한 메뉴 객체(버튼) 관리 ==========
        /**
         * 버튼 권한 목록 조회
         */
        List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto> selectRoleMenuWinObjList(
                        @Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("pgmNo") String pgmNo);

        /**
         * 버튼 권한 저장 (Merge)
         */
        int upsertRoleMenuWinObj(com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto roleMenuWinObjDto);

        /**
         * 버튼 권한 이력 저장
         */
        int insertRoleMenuWinObjHist(
                        com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjHistDto roleMenuWinObjHistDto);

        /**
         * 버튼 권한 이력 조회
         */
        List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjHistDto> selectRoleMenuWinObjHist(
                        @Param("systemId") String systemId, @Param("roleNo") String roleNo,
                        @Param("pgmNo") String pgmNo,
                        @Param("hisType") String hisType, @Param("dateFr") String dateFr,
                        @Param("dateTo") String dateTo,
                        @Param("description") String description);

        /**
         * 버튼 권한 목록 조회 (사용자 다중 권한 고려)
         */
        List<com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto> selectRoleMenuWinObjListByUserRoles(
                        @Param("systemId") String systemId, @Param("pgmNo") String pgmNo,
                        @Param("roleNos") List<String> roleNos);
}
