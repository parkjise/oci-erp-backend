/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MainService.java (system-service)
 * 설명        : 메인 화면 초기 데이터 조회 서비스
 * 변경이력    :
 * - 2025.11.18 : 최초 작성
 */
package com.ocic.onerp.system.main.service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.security.user.UserPrincipal;
import com.ocic.onerp.system.main.dto.MainInitResponse;
import com.ocic.onerp.system.pgm.access.menu.dto.MenuDto;
import com.ocic.onerp.system.pgm.access.menu.service.MenuService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * 메인 화면 초기 데이터 조회 서비스
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MainService {

  private final MenuService menuService;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 초기 데이터 조회
   * 메뉴 리스트와 사용자 기본 정보를 조회합니다.
   * 권한이 있는 메뉴만 조회합니다.
   *
   * @return 초기 데이터 응답 DTO
   */
  @Transactional(readOnly = true)
  public MainInitResponse getInitData() {
    // 사용자 기본 정보 조회
    Optional<UserPrincipal> userPrincipal = securityContextUtils.getCurrentUserPrincipal();
    UserPrincipal principal = userPrincipal.get();

    // 권한이 있는 메뉴 리스트 조회
    List<MenuDto> menus = menuService.selectMenuByRole(principal.getEmpCode());

    return MainInitResponse.builder()
        .menus(menus)
        .build();
  }

}

