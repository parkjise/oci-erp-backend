/*
 * 프로젝트 명  : ONERP
 * 파일 명     : QaLookupRequest.java (system-service)
 * 설명        : QA 조회 코드 조회 요청 DTO (QM 모듈)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "QA 조회 코드 조회 요청 DTO")
public class QaLookupRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "조직 ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "M 코드", example = "M001")
  private String mCd;
}

