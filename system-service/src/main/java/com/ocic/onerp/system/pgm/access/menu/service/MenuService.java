/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuService.java (system-service)
 * 설명        : 메뉴 관리 서비스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.menu.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.system.pgm.access.menu.dto.*;
import com.ocic.onerp.system.pgm.access.menu.mapper.MenuMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class MenuService {

  private final MenuMapper menuMapper;

  @Transactional(readOnly = true)
  public List<MenuDto> selectMenu() {
    return menuMapper.selectMenu(OnerpConstants.DEFAULT_OFFICE_ID);
  }

  /**
   * 권한이 있는 메뉴만 조회
   * 사용자의 역할에 따라 접근 가능한 메뉴만 반환합니다.
   *
   * @param empCode 사원 코드
   * @return 권한이 있는 메뉴 리스트
   */
  @Transactional(readOnly = true)
  public List<MenuDto> selectMenuByRole(String empCode) {
    return menuMapper.selectMenuByRole(OnerpConstants.DEFAULT_OFFICE_ID, empCode);
  }

  @Transactional(readOnly = true)
  public String getMaxPgmNo() {
    String maxPgmNo = menuMapper.getMaxPgmNo(OnerpConstants.DEFAULT_OFFICE_ID);
    return maxPgmNo != null ? maxPgmNo : "00001";
  }

  @Transactional(readOnly = true)
  public String getCountByParentPgmNo(String pgmNo) {
    return menuMapper.getCountByParentPgmNo(OnerpConstants.DEFAULT_OFFICE_ID, pgmNo);
  }

  @Transactional(readOnly = true)
  public String getParentPgmNo(String pgmNo) {
    return menuMapper.getParentPgmNo(OnerpConstants.DEFAULT_OFFICE_ID, pgmNo);
  }

  @Transactional
  public MenuSaveResponse saveMenu(MenuDto menuDto) {
    if (menuDto.getSystemId() == null) {
      menuDto.setSystemId(OnerpConstants.DEFAULT_OFFICE_ID);
    }

    String pgmNo = menuMapper.selectMenuByPgmNo(menuDto.getSystemId(),
        menuDto.getPgmNo());

    int iCnt = 0;
    int uCnt = 0;

    if (pgmNo == null || pgmNo.isEmpty()) {
      iCnt = menuMapper.insertMenu(menuDto);
    } else {
      uCnt = menuMapper.updateMenu(menuDto);
    }

    return new MenuSaveResponse("S", iCnt, uCnt, 0, menuDto.getPgmNo(), null);
  }

  /**
   * 메뉴와 버튼을 동일 트랜잭션으로 저장
   * 
   * @param menuDto    메뉴 정보
   * @param buttonList 버튼 리스트 (C, U, D 상태 포함)
   * @return 저장 결과
   */
  @Transactional
  public MenuSaveResponse saveMenuWithButtons(MenuDto menuDto, List<MenuButtonDto> buttonList) {
    if (menuDto.getSystemId() == null) {
      menuDto.setSystemId(OnerpConstants.DEFAULT_OFFICE_ID);
    }

    int totalInsertCount = 0;
    int totalUpdateCount = 0;
    int totalDeleteCount = 0;

    // 1. 메뉴 저장
    String pgmNo = menuMapper.selectMenuByPgmNo(menuDto.getSystemId(),
        menuDto.getPgmNo());

    if (pgmNo == null || pgmNo.isEmpty()) {
      totalInsertCount += menuMapper.insertMenu(menuDto);
    } else {
      totalUpdateCount += menuMapper.updateMenu(menuDto);
    }

    // 2. 버튼 저장 (C, U, D 상태만 처리)
    if (buttonList != null && !buttonList.isEmpty()) {
      // 같은 요청 내에서 중복 체크를 위한 Map
      java.util.Map<String, MenuButtonDto> objIdMap = new java.util.HashMap<>();

      for (MenuButtonDto button : buttonList) {
        if (button.getSystemId() == null) {
          button.setSystemId(OnerpConstants.DEFAULT_OFFICE_ID);
        }

        // pgmNo 검증
        if (button.getPgmNo() == null || button.getPgmNo().trim().isEmpty()) {
          log.warn("버튼 저장 시 pgmNo가 없습니다. 건너뜁니다.");
          continue;
        }

        String rowStatus = button.getRowStatus();

        // rowStatus가 null이거나 빈 문자열이면 무시
        if (rowStatus == null || rowStatus.trim().isEmpty()) {
          continue;
        }

        // 삭제가 아닌 경우 objId 검증 및 중복 체크
        if (!"D".equals(rowStatus)) {
          if (button.getObjId() == null || button.getObjId().trim().isEmpty()) {
            log.warn("버튼 저장 시 objId가 없습니다. 건너뜁니다.");
            continue;
          }

          // 같은 요청 내에서 중복 체크 (같은 pgmNo 내에서)
          String objIdKey = button.getPgmNo() + "_" + button.getObjId().trim();
          if (objIdMap.containsKey(objIdKey)) {
            log.warn("버튼 저장 시 같은 요청 내에서 objId가 중복됩니다. pgmNo: {}, objId: {}",
                button.getPgmNo(), button.getObjId());
            continue;
          }
          objIdMap.put(objIdKey, button);
        } else {
          // 삭제 시에도 objId 검증
          if (button.getObjId() == null || button.getObjId().trim().isEmpty()) {
            log.warn("버튼 삭제 시 objId가 없습니다. 건너뜁니다.");
            continue;
          }
        }

        if ("C".equals(rowStatus)) {
          totalInsertCount += menuMapper.insertMenuButton(button);
        } else if ("U".equals(rowStatus)) {
          totalUpdateCount += menuMapper.updateMenuButton(button);
        } else if ("D".equals(rowStatus)) {
          totalDeleteCount += menuMapper.deleteMenuButton(
              button.getSystemId(),
              button.getPgmNo(),
              button.getObjId());
        }
      }
    }

    return new MenuSaveResponse("S", totalInsertCount, totalUpdateCount, totalDeleteCount,
        menuDto.getPgmNo(), null);
  }

  @Transactional
  public MenuSaveResponse insertMenu(MenuDto menuDto) {
    if (menuDto.getSystemId() == null) {
      menuDto.setSystemId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    if (menuDto.getPgmNo() == null || menuDto.getPgmNo().isEmpty()) {
      menuDto.setPgmNo(getMaxPgmNo());
    }

    int iCnt = menuMapper.insertMenu(menuDto);
    return new MenuSaveResponse("S", iCnt, 0, 0, menuDto.getPgmNo(), null);
  }

  @Transactional
  public MenuSaveResponse deleteMenu(String pgmNo) {
    String nextSelectPgmNo = "";
    String nextSelectParentPgmNo = "";

    // 삭제 후 자동 선택을 위한 로직 (필요시 사용)
    String siblingPgmNo = menuMapper.getCountByParentPgmNo(OnerpConstants.DEFAULT_OFFICE_ID, pgmNo);

    if (siblingPgmNo != null && siblingPgmNo.equals(pgmNo)) {
      nextSelectParentPgmNo = menuMapper.getParentPgmNo(OnerpConstants.DEFAULT_OFFICE_ID, pgmNo);
    } else {
      nextSelectPgmNo = siblingPgmNo;
    }

    int dCnt = menuMapper.deleteMenu(OnerpConstants.DEFAULT_OFFICE_ID, pgmNo);

    return new MenuSaveResponse("S", 0, 0, dCnt, nextSelectPgmNo, nextSelectParentPgmNo);
  }

  @Transactional(readOnly = true)
  public List<MenuButtonDto> selectMenuButton(String pgmNo) {
    return menuMapper.selectMenuButton(OnerpConstants.DEFAULT_OFFICE_ID, pgmNo);
  }

}
