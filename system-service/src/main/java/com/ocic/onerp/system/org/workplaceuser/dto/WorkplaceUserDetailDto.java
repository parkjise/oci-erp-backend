/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceUserDetailDto.java (system-service)
 * 설명        : 사업장사용자 상세 정보 DTO (사용자별 사업장 목록)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplaceuser.dto;

import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "사업장사용자 상세 정보 DTO")
public class WorkplaceUserDetailDto {
  @Schema(description = "회사코드", example = "OSE", required = true)
  private String officeId;
  
  @Schema(description = "사원코드", example = "EMP001", required = true)
  private String empyId;
  
  @Schema(description = "사업장코드", example = "ORG001", required = true)
  private String orgId;
  
  @Schema(description = "원본 사업장코드 (수정/삭제용)", example = "ORG001", hidden = true)
  private String oriOrgId;
  
  @Schema(description = "다중사업장 여부 (S: 단일, M: 다중)", example = "M")
  private String multiOrgYno;
  
  @Schema(description = "사용자코드", example = "USER001")
  private String userId;
  
  @Schema(description = "작업일자", example = "2025-11-25")
  private String wrkDate;
  
  @Schema(description = "소속사업장 (Y: Primary, N: 일반)", example = "Y", required = true)
  private String primary;
  
  @Schema(description = "생성자", example = "SYSTEM", hidden = true)
  private String createdBy;
  
  @Schema(description = "생성일", example = "2025-11-25T00:00:00", hidden = true)
  private LocalDateTime creationDate;
  
  @Schema(description = "최종수정자", example = "SYSTEM", hidden = true)
  private String lastUpdatedBy;
  
  @Schema(description = "최종수정일", example = "2025-11-25T00:00:00", hidden = true)
  private LocalDateTime lastUpdateDate;
  
  @Schema(description = "프로그램ID", example = "SYSTEM-SERVICE", hidden = true)
  private String programId;
  
  @Schema(description = "사용자IP", example = "LOCAL", hidden = true)
  private String terminalId;
  
  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
  private String rowStatus;
}

