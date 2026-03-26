/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApiPermissionLog.java (common-lib)
 * 설명        : API 권한 변경 이력을 담는 모델 객체
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.common.security.model;

import java.io.Serializable;
import java.util.Date;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ApiPermissionLog implements Serializable {

  private static final long serialVersionUID = 1L;

  private Long logId;
  private String roleNo;
  private String apiId;
  private String actionType;
  private String userId;
  private String roles;
  private String apiPath;
  private String httpMethod;
  private String cacheInvalidated;
  private Date cacheInvalidatedDate;
  private String changedBy;
  private Date changeDate;
  private String programId;
}

