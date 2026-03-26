/*
 * 프로젝트 명  : ONERP
 * 파일 명     : OnerpCodeSearchRequest.java (system-service)
 * 설명        : ONERP_CODE 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.dto;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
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
@Schema(description = "ONERP_CODE 검색 요청 DTO")
public class OnerpCodeSearchRequest {
  @NotEmpty(message = "부모코드 목록은 필수입니다.")
  @Schema(description = "부모코드 목록", example = "[\"PARENT001\", \"PARENT002\"]", required = true)
  private List<String> parentCodes;
  
  @Schema(description = "사용여부 필터 (Y: 사용, N: 미사용, null: 전체)", example = "Y")
  private String useYn;
}

