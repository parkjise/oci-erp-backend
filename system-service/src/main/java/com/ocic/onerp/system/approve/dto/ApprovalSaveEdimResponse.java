/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SaveEdimResponse.java (system-service)
 * 설명        : 전자결재(EDIM) 문서 저장 응답 DTO (NO_IDX 반환)
 * 변경이력    :
 * - 2025.02.03 : saveEdim API용 추가
 */
package com.ocic.onerp.system.approve.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전자결재(EDIM) 문서 저장 응답")
public class ApprovalSaveEdimResponse {

  @JsonProperty("NO_IDX")
  @Schema(description = "결재 문서 번호 (팝업 URL에 사용)")
  private String noIdx;
}
