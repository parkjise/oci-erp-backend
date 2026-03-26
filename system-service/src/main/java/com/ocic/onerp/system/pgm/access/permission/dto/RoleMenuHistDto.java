/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleMenuHistDto.java (system-service)
 * 설명        : 권한 메뉴 이력 정보 DTO
 * 변경이력    :
 * - 2025.01.XX : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 권한 메뉴 이력 정보 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 메뉴 이력 정보 DTO")
public class RoleMenuHistDto {

  @Schema(description = "시스템ID", example = "OSE")
  private String systemId;

  @Schema(description = "권한번호", example = "0000000001")
  private String roleNo;

  @Schema(description = "화면코드", example = "00001")
  private String pgmNo;

  @Schema(description = "설명")
  private String description;

  @Schema(description = "이력 사용자")
  private String hisUser;

  @Schema(description = "이력 타입", example = "I")
  private String hisType;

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

  @Schema(description = "이력ID")
  private Long hisId;

  @Schema(description = "이력일시")
  private LocalDateTime hisDate;

  @Schema(description = "메뉴명")
  private String pgmName;

  @Schema(description = "메뉴ID(Path)")
  private String windowId;

  @Schema(description = "메뉴타입")
  private String pgmType;
}
