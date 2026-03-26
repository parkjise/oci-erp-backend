/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApproveLayoutRowDto.java (system-service)
 * 설명        : 전자결재 레이아웃 행 DTO (MCF_CODE_ID, MCF_CODE_NAME, MCF_EXEC)
 * 변경이력    :
 * - 2025.02.03 : 전자결재 HTML 조립 API용 추가
 */
package com.ocic.onerp.system.approve.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApproveLayoutRowDto {

  /** 레이아웃 코드 ID (예: DETAIL1, DETAIL2) */
  @JsonProperty("MCF_CODE_ID")
  private String mcfCodeId;
  /** 레이아웃 코드명 (예: STYLE, HEADER, TITLE) */
  @JsonProperty("MCF_CODE_NAME")
  private String mcfCodeName;
  /** 실행문(HTML 템플릿) */
  @JsonProperty("MCF_EXEC")
  private String mcfExec;
}
