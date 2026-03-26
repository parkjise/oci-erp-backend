/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiInfo.java (common-lib)
 * 설명        : API 정보를 담는 모델 객체
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.model;

import java.io.Serializable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiInfo implements Serializable {

  private static final long serialVersionUID = 1L;

  private String apiId;
  private String apiPath;
  private String httpMethodCode;
  private String serviceNameCode;
  private String apiName;
  private String apiDescription;
  private String requiresAuth;
  private String autoRegistered;
  private String useYn;

  // 감사(Audit) 필드
  private String createdBy;
  private String lastUpdatedBy;
  private String programId;
  private String terminalId;
}

