/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuController.java (system-service)
 * 설명        : 메뉴 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.menu.controller;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.access.menu.dto.*;
import com.ocic.onerp.system.pgm.access.menu.service.MenuService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "메뉴 관리 API", description = "메뉴 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/pgm/access/menu")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class MenuController {

  private final MenuService menuService;

  /**
   * <pre>
   * 1. MethodName : searchMenu
   * 2. Description: 조회조건에 따른 메뉴관리 리스트를 조회합니다.
   * </pre>
   */
  @Operation(summary = "메뉴 리스트 조회", description = "메뉴관리 리스트를 조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<MenuDto>>> searchMenu() {
    List<MenuDto> menuList = menuService.selectMenu();
    return ResponseEntity.ok(ApiResponse.success(menuList));
  }

  /**
   * <pre>
   * 1. MethodName : searchMenuButton
   * 2. Description: 메뉴 버튼 리스트를 조회합니다.
   * </pre>
   */
  @Operation(summary = "메뉴 버튼 리스트 조회", description = "특정 메뉴의 버튼 리스트를 조회합니다.")
  @GetMapping("/{pgmNo}/buttons")
  public ResponseEntity<ApiResponse<List<MenuButtonDto>>> searchMenuButton(
      @PathVariable("pgmNo") String pgmNo) {
    List<MenuButtonDto> buttonList = menuService.selectMenuButton(pgmNo);
    return ResponseEntity.ok(ApiResponse.success(buttonList));
  }

  /**
   * <pre>
   * 1. MethodName : saveMenu
   * 2. Description: 메뉴관리 리스트를 등록 수정 삭제 합니다.
   * </pre>
   */
  @Operation(summary = "메뉴 저장", description = "메뉴관리 정보를 등록/수정하고 버튼 정보도 함께 저장합니다.")
  @PostMapping
  public ResponseEntity<ApiResponse<MenuSaveResponse>> saveMenu(
      @Valid @RequestBody MenuSaveRequest request) {
    if (request.getMenu() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 메뉴와 버튼을 동일 트랜잭션으로 저장
    MenuSaveResponse result = menuService.saveMenuWithButtons(request.getMenu(), request.getButtons());

    return ResponseEntity.ok(ApiResponse.success(result, "MSG_SY_0065"));
  }

  /**
   * <pre>
   * 1. MethodName : insertMenu
   * 2. Description: 메뉴를 추가합니다.
   * </pre>
   */
  @Operation(summary = "메뉴 추가", description = "새로운 메뉴를 추가합니다.")
  @PostMapping("/insert")
  public ResponseEntity<ApiResponse<MenuSaveResponse>> insertMenu(
      @Valid @RequestBody MenuDto menuDto) {
    MenuSaveResponse result = menuService.insertMenu(menuDto);
    return ResponseEntity.ok(ApiResponse.success(result, "MSG_SY_0066"));
  }

  /**
   * <pre>
   * 1. MethodName : deleteMenu
   * 2. Description: 메뉴를 삭제합니다.
   * </pre>
   */
  @Operation(summary = "메뉴 삭제", description = "메뉴를 삭제합니다.")
  @DeleteMapping("/{pgmNo}")
  public ResponseEntity<ApiResponse<MenuSaveResponse>> deleteMenu(
      @PathVariable("pgmNo") String pgmNo) {
    MenuSaveResponse result = menuService.deleteMenu(pgmNo);
    return ResponseEntity.ok(ApiResponse.success(result, "MSG_SY_0067"));
  }
}
