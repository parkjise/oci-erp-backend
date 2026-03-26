/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuSaveRequest.java (system-service)
 * 설명        : 메뉴 저장 요청 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.menu.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class MenuSaveRequest {
  private MenuDto menu;
  private List<MenuButtonDto> buttons;
}

