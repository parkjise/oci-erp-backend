/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EatKeyResponse.java (system-service)
 * 설명        : EAT_KEY 응답 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.file.dto;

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
@Schema(description = "EAT_KEY 응답 DTO")
public class EatKeyResponse {
  @Schema(description = "EAT_KEY", example = "1")
  private Long eatKey;
}

