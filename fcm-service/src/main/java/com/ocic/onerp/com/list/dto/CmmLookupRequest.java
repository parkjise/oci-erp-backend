/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CmmLookupRequest.java (system-service)
 * 설명        : CMMS 공통 코드 조회 요청 DTO (공통)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "CMMS 공통 코드 조회 요청 DTO")
public class CmmLookupRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "조직 ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "M 코드", example = "M001")
  @JsonProperty("mCd")
  private String mCd;
  
  @Schema(description = "S 코드", example = "S001")
  private String sCd;
  
  @Schema(description = "부서 코드", example = "DEPT001")
  private String deptCode;
  
  @Schema(description = "동기화 코드", example = "SYNC001")
  private String syncCode;
  
  @Schema(description = "세그먼트1", example = "SEG1")
  private String segment1;
  
  @Schema(description = "창고", example = "SUBINV001")
  private String subinv;
  
  @Schema(description = "장비 ID", example = "EQ001")
  private String eqId;
  
  @Schema(description = "중요도 부문", example = "IMPORTANCE_PART001")
  private String importancePart;
}

