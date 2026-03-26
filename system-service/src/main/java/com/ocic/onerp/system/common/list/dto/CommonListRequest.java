/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CommonListRequest.java (system-service)
 * 설명        : 공통 목록 조회 요청 DTO (파라미터 없는 경우)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "공통 목록 조회 요청 DTO")
public class CommonListRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
}

