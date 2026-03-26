/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CodeDetailSearchRequest.java (system-service)
 * 설명        : 공통코드 상세 검색 요청 DTO (헤더 + 상세)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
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
@Schema(description = "공통코드 상세 검색 요청 DTO")
public class CodeDetailSearchRequest {
  @Schema(description = "회사코드 (내부 자동 설정)", example = "OSE", hidden = true)
  private String officeId;

  @NotBlank(message = "모듈은 필수입니다.")
  @Schema(description = "모듈(SYS:시스템, GL:회계, AR:매출, INV:재고)", example = "SYS", required = true)
  private String module;

  @NotBlank(message = "타입은 필수입니다.")
  @Schema(description = "타입, 부모코드", example = "FIXTRS", required = true)
  private String type;

  @Schema(description = "사용여부 필터 (Y: 사용, N: 미사용, null: 전체)", example = "Y")
  private String enabledFlag;

  @Schema(description = "날짜 범위 체크 여부", example = "true")
  private Boolean checkDateRange;

  @Schema(description = "속성4", example = "CUST")
  private String attribute4;
}
