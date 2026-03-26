/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuDto.java (system-service)
 * 설명        : 메뉴 정보 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.menu.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class MenuDto {
  private Integer lvl;
  private String systemId;
  private String pgmNo;
  private String parentPgmNo;
  private String pgmType;
  private String windowId;
  private String pgmName;
  private Integer sort;
  private String useMenu;
  private String useYn;
  private String effectiveDateFrom;
  private String effectiveDateTo;
  private String hidden;
  private String exUserUseYn;
  private String initParam;
  private String createdBy;
  private Date creationDate;
  private String lastUpdatedBy;
  private Date lastUpdateDate;
  private String logYn;
  private String helpUrl;
  private String path;
  @JsonProperty("lKey")
  private String lKey; // 다국어 키 (L_KEY)
  private String oldWindowId;
  private String programId;
  private String terminalId;
  private String rowStatus; // C: 생성, U: 수정, D: 삭제
}

