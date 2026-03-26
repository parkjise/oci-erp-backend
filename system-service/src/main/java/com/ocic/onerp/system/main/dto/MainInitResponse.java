/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MainInitResponse.java (system-service)
 * 설명        : 초기 데이터 조회 응답 DTO
 * 변경이력    :
 * - 2025.11.18 : 최초 작성
 */
package com.ocic.onerp.system.main.dto;

import com.ocic.onerp.system.pgm.access.menu.dto.MenuDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 초기 데이터 조회 응답 DTO
 * 메인 화면 초기화에 필요한 데이터를 담습니다.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MainInitResponse {

  /**
   * 메뉴 리스트
   */
  private List<MenuDto> menus;

}



