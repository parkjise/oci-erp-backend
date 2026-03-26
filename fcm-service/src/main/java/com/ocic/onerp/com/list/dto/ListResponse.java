/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ListResponse.java (system-service)
 * 설명        : 공통 목록 조회 응답 DTO
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.com.list.dto;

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
@Schema(description = "공통 목록 조회 응답 DTO")
public class ListResponse {
  @Schema(description = "코드", example = "CODE001")
  private String code;

  @Schema(description = "이름", example = "코드명")
  private String name;

  @Schema(description = "설명", example = "코드 설명")
  private String description;

  @Schema(description = "추가 정보")
  private String additionalInfo;

  @Schema(description = "추가 정보 2")
  private String additionalInfo2;

  @Schema(description = "추가 정보 3")
  private String additionalInfo3;

  @Schema(description = "추가 정보 4")
  private String additionalInfo4;
}
