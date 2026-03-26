/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleMenuSaveRequest.java (system-service)
 * 설명        : 권한 메뉴 저장 요청 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 권한 메뉴 저장 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 메뉴 저장 요청 DTO")
public class RoleMenuSaveRequest {

  @Schema(description = "변경 사유", example = "메뉴 권한 변경")
  private String description;

  @Schema(description = "추가할 메뉴 번호 목록")
  private List<String> insertMenuNos;

  @Schema(description = "삭제할 메뉴 번호 목록")
  private List<String> deleteMenuNos;

  @Schema(description = "복구할 메뉴 번호 목록")
  private List<String> restoreMenuNos;
}

