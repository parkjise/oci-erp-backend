/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuSaveResponse.java (system-service)
 * 설명        : 메뉴 저장 응답 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.menu.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MenuSaveResponse {
  private String status;
  private int insertCount;
  private int updateCount;
  private int deleteCount;
  private String pgmNo;
  private String parentPgmNo;
}

