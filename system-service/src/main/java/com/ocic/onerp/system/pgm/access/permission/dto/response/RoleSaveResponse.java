/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleSaveResponse.java (system-service)
 * 설명        : 권한 저장 응답 DTO
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 권한 저장 응답 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 저장 응답 DTO")
public class RoleSaveResponse {

  @Schema(description = "결과 코드 (S: 성공, F: 실패)", example = "S")
  private String result;

  @Schema(description = "권한번호", example = "0000000001")
  private String roleNo;

  @Schema(description = "메시지", example = "저장 성공")
  private String message;
}

