/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleDto.java (system-service)
 * 설명        : 권한 정보 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 권한 정보 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 정보 DTO")
public class RoleDto {

  @Schema(description = "시스템ID", example = "OSE")
  private String systemId;

  @Schema(description = "권한번호", example = "0000000001")
  private String roleNo;

  @Schema(description = "권한타입", example = "EM")
  private String roleType;

  @Schema(description = "권한타입명", example = "임직원")
  private String roleTypeName;

  @Schema(description = "상위권한번호", example = "0000000000")
  private String parentRoleNo;

  @Schema(description = "권한명", example = "시스템 관리자")
  private String roleName;

  @Schema(description = "정렬순서", example = "1")
  private Integer sort;

  @Schema(description = "기본권한여부", example = "Y")
  private String defaultRoleYn;

  @Schema(description = "레벨", example = "1")
  private Integer level;

  @Schema(description = "자식여부", example = "Y")
  private String childChk;

  @Schema(description = "생성자")
  private String createdBy;

  @Schema(description = "생성일")
  private LocalDateTime creationDate;

  @Schema(description = "최종수정자")
  private String lastUpdatedBy;

  @Schema(description = "최종수정일")
  private LocalDateTime lastUpdateDate;

  @Schema(description = "수정프로그램")
  private String programId;

  @Schema(description = "수정IP")
  private String terminalId;
}
