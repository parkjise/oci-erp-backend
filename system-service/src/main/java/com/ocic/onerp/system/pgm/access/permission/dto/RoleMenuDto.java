/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleMenuDto.java (system-service)
 * 설명        : 권한 메뉴 정보 DTO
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
 * 권한 메뉴 정보 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 메뉴 정보 DTO")
public class RoleMenuDto {

  @Schema(description = "시스템ID", example = "OSE")
  private String systemId;

  @Schema(description = "권한번호", example = "0000000001")
  private String roleNo;

  @Schema(description = "화면코드", example = "00001")
  private String pgmNo;

  @Schema(description = "화면부모코드(상위메뉴)", example = "00000")
  private String parentPgmNo;

  @Schema(description = "프로그램명", example = "권한관리")
  private String pgmName;

  @Schema(description = "레벨", example = "1")
  private Integer level;

  @Schema(description = "프로그램경로", example = "/system/pgm/access/permission")
  private String programPath;

  @Schema(description = "최종인지", example = "Y")
  private String isLeaf;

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

