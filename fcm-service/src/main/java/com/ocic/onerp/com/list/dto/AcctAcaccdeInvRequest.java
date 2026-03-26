/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctAcaccdeInvRequest.java (system-service)
 * 설명        : 회계 계정코드(재고) 조회 요청 DTO
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "회계 계정코드(재고) 조회 요청 DTO")
public class AcctAcaccdeInvRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
}

