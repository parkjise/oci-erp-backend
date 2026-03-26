/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipTransferRequest.java (fcm-service)
 * 설명        : 매출이관 요청 DTO
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출이관 요청")
public class SalesSlipTransferRequest {

  @Schema(description = "전자결재 문서 ID", example = "12345")
  @NotNull(message = "문서 ID는 필수입니다")
  private Long docId;
}

