/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvRequest.java (system-service)
 * 설명        : 재고 관련 조회 요청 DTO (공통)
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
@Schema(description = "재고 관련 조회 요청 DTO")
public class InvRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "조직 ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "직원 ID", example = "EMP001")
  private String empyId;
  
  @Schema(description = "자재 분류", example = "MATCLASS001")
  private String matclass;
  
  @Schema(description = "자재 종류", example = "MATKIND001")
  private String matkind;
  
  @Schema(description = "자재 코드", example = "MATCODE001")
  private String matcode;
  
  @Schema(description = "세그먼트1", example = "SEG1")
  private String segment1;
  
  @Schema(description = "세그먼트2", example = "SEG2")
  private String segment2;
  
  @Schema(description = "세그먼트3", example = "SEG3")
  private String segment3;
  
  @Schema(description = "카테고리1", example = "CAT1")
  private String cate1;
  
  @Schema(description = "카테고리2", example = "CAT2")
  private String cate2;
  
  @Schema(description = "카테고리3", example = "CAT3")
  private String cate3;
  
  @Schema(description = "사용 유형", example = "USE_TYPE001")
  private String useType;
  
  @Schema(description = "사용 가능 여부", example = "Y")
  private String enabledFlag;
  
  @Schema(description = "L코드 여부", example = "Y")
  private String lcodeYn;
  
  @Schema(description = "년월", example = "202501")
  private String yyyyMm;
  
  @Schema(description = "창고 코드", example = "SUBINV001")
  private String subinvCode;
  
  @Schema(description = "창고", example = "SUBINV001")
  private String subinv;
}

