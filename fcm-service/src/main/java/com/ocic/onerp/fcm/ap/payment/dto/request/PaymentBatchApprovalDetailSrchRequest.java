/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchApprovalDetailSrchRequest.java (fcm-service)
 * 설명        : 지급처리일괄결재 상세 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;
import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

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
@Schema(description = "지급처리일괄결재 상세 검색 요청 DTO")
public class PaymentBatchApprovalDetailSrchRequest {

  @Schema(description = "법인ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "asOfficeId: 필수 입력 항목입니다.")
  @StringTrimAndReplcEtyToNull
  private String asOfficeId;

  @Schema(description = "지급번호", example = "12345", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "asPaymentId: 필수 입력 항목입니다.")
  private Long asPaymentId;

}
