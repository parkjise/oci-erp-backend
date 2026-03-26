/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuButtonDto.java (system-service)
 * 설명        : 메뉴 버튼 정보 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.menu.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MenuButtonDto {
  private String systemId;
  private String pgmNo;
  private String objId;
  private String objType;
  private String useYn;
  private String objName;
  private String visibleYn;
  private String rowStatus; // C: 생성, U: 수정, D: 삭제
  private String createdBy;
  private String lastUpdatedBy;
  private String programId;
  private String terminalId;
}

