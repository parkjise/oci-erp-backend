/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuMapper.java (system-service)
 * 설명        : 메뉴 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.menu.mapper;

import com.ocic.onerp.system.pgm.access.menu.dto.MenuButtonDto;
import com.ocic.onerp.system.pgm.access.menu.dto.MenuDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface MenuMapper {

  // 메뉴관리 조회
  List<MenuDto> selectMenu(@Param("systemId") String systemId);

  // 권한이 있는 메뉴만 조회 (사용자 역할 기반)
  List<MenuDto> selectMenuByRole(@Param("systemId") String systemId, @Param("empCode") String empCode);

  String selectMenuByPgmNo(@Param("systemId") String systemId, @Param("pgmNo") String pgmNo);

  String getMaxPgmNo(@Param("systemId") String systemId);

  String getCountByParentPgmNo(@Param("systemId") String systemId, @Param("pgmNo") String pgmNo);

  String getParentPgmNo(@Param("systemId") String systemId, @Param("pgmNo") String pgmNo);

  // 메뉴관리(기본정보) C, U, D
  int insertMenu(MenuDto menuDto);

  int updateMenu(MenuDto menuDto);

  int deleteMenu(@Param("systemId") String systemId, @Param("pgmNo") String pgmNo);

  // 메뉴관리(버튼정보) 조회
  List<MenuButtonDto> selectMenuButton(@Param("systemId") String systemId,
      @Param("pgmNo") String pgmNo);

  // 메뉴관리(버튼정보) C, U, D
  int insertMenuButton(MenuButtonDto buttonDto);

  int updateMenuButton(MenuButtonDto buttonDto);

  int deleteMenuButton(@Param("systemId") String systemId, @Param("pgmNo") String pgmNo,
      @Param("objId") String objId);
}

