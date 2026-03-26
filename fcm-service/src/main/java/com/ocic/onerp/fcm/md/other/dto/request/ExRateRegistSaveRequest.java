/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistSaveRequest.java (fcm-service)
 * 설명        : 환율 등록 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "환율 등록 저장 요청 DTO")
public class ExRateRegistSaveRequest {

  @Valid
  @NotEmpty
  @Schema(description = "환율 목록")
  private List<ExRateRegistData> list;
}
