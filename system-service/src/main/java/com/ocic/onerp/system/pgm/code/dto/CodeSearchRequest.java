/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CodeSearchRequest.java (system-service)
 * 설명        : 공통코드 검색 요청 DTO
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.dto;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "공통코드 검색 요청 DTO")
public class CodeSearchRequest {
  @Schema(description = "회사코드 (내부 자동 설정)", example = "OSE", hidden = true)
  private String officeId;
  
  @NotBlank(message = "모듈은 필수입니다.")
  @Schema(description = "모듈(SYS:시스템, GL:회계, AR:매출, INV:재고)", example = "SYS", required = true)
  private String module;
  
  @NotNull(message = "타입은 필수입니다.")
  @Schema(description = "타입 목록 (여러 타입 조회 가능)", example = "[\"FIXTRS\", \"SHIPNO\"]", required = true)
  private List<String> types;
  
  @Schema(description = "사용여부 필터 (Y: 사용, N: 미사용, null: 전체)", example = "Y")
  private String enabledFlag;
  
  @Schema(description = "날짜 범위 체크 여부", example = "true")
  private Boolean checkDateRange;

  @Schema(description = "코드", example = "AUTO_NUM")
  private String code;
}

