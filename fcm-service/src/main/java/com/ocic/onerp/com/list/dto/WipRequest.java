/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WipRequest.java (system-service)
 * 설명        : 생산(WIP) 관련 조회 요청 DTO (공통)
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
@Schema(description = "생산(WIP) 관련 조회 요청 DTO")
public class WipRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "조직 ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "조회 유형", example = "LOOKUP_TYPE001")
  private String lookupType;
  
  @Schema(description = "T 유형", example = "T_TYPE001")
  private String tType;
  
  @Schema(description = "구분", example = "GUBUN001")
  private String gubun;
  
  @Schema(description = "사용 가능 여부", example = "Y")
  private String enabledFlag;
  
  @Schema(description = "원가 코드", example = "COST_CODE001")
  private String costCode;
  
  @Schema(description = "원가 레벨", example = "3")
  private String costLevel;
  
  @Schema(description = "유형", example = "TYPE001")
  private String type;
}

