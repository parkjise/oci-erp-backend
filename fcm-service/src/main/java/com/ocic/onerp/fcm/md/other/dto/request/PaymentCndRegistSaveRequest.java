/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCndRegistSaveRequest.java (fcm-service)
 * 설명        : 지급조건 등록 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "지급조건 등록 저장 요청 DTO")
public class PaymentCndRegistSaveRequest {

  @Valid
  @NotEmpty
  @Schema(description = "지급조건 목록")
  private List<PaymentCndRegistData> list;
}
