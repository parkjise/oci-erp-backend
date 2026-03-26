package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * 전결 승인 요청 DTO (P_ACCRD_APPROVE, P_ACCRD_APPROVE_DEL 처리용)
 */
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
@Schema(description = "전결 승인 요청")
public class AccrdApproveRequest {
  @Schema(description = "사업장 ID (v_office_id)", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "사업장 ID는 필수입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "전자결재 ID (p_doc_id)", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "전자결재 ID는 필수입니다.")
  private BigDecimal docId;
}
