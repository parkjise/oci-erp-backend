/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SaveEdimRequestWrapper.java (system-service)
 * 설명        : saveEdim 요청 래퍼 (dma_param 호환)
 * 변경이력    :
 * - 2025.02.03 : saveEdim API용 추가
 */
package com.ocic.onerp.system.approve.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "saveEdim 요청 래퍼 (레거시 dma_param)")
public class ApprovalSaveEdimRequestWrapper {

  @JsonProperty("dma_param")
  @NotNull(message = "dma_param은 필수입니다.")
  @Valid
  @Schema(description = "저장 파라미터")
  private ApprovalSaveEdimRequest dmaParam;
}
