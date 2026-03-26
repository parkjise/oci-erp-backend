/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileSearchRequest.java (system-service)
 * 설명        : 파일 검색/삭제 요청 DTO (통합)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 * - 2025.11.17 : ckkim (FileDeleteRequest 통합)
 */
package com.ocic.onerp.system.common.file.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "파일 검색/삭제 요청 DTO")
public class FileSearchRequest {
  @NotNull(message = "EAT_KEY는 필수입니다.")
  @Schema(description = "EAT_KEY", example = "1", required = true)
  private Long asKey;
  
  @Schema(description = "EAT_IDX (검색 시 선택, 삭제 시 필수)", example = "1")
  private String asIdx;
  
  /**
   * asKey가 없으면 null 반환
   */
  public Long getEffectiveEatKey() {
    return asKey;
  }
  
  /**
   * asIdx 반환
   */
  public String getEffectiveEatIdx() {
    return asIdx;
  }
}

