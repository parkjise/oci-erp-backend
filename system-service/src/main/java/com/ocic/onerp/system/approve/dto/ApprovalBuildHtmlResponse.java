/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BuildApprovalHtmlResponse.java (system-service)
 * 설명        : 전자결재 HTML 조립 API 응답 DTO
 * 변경이력    :
 * - 2025.02.03 : 전자결재 HTML 조립 API용 추가
 */
package com.ocic.onerp.system.approve.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApprovalBuildHtmlResponse {

  /** 조립된 HTML 문자열 */
  private String html;
}
