/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LookupRequest.java (system-service)
 * 설명        : 공통 코드 조회 요청 DTO (공통)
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
@Schema(description = "공통 코드 조회 요청 DTO")
public class LookupRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "조직 ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "조회 유형", example = "LOOKUP_TYPE001")
  private String lookupType;
  
  @Schema(description = "M 코드", example = "M001")
  private String mCd;
  
  @Schema(description = "S 코드", example = "S001")
  private String sCd;
  
  @Schema(description = "부서 코드", example = "DEPT001")
  private String deptCode;
  
  @Schema(description = "사용 가능 여부", example = "Y")
  private String enabledFlag;
  
  @Schema(description = "동기화 코드", example = "SYNC001")
  private String syncCode;
}

