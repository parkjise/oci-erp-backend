/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipTransferResponse.java (fcm-service)
 * 설명        : 매출이관 응답 DTO
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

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
@Schema(description = "매출이관 응답")
public class SalesSlipTransferResponse {

  @Schema(description = "처리 결과 코드", example = "S")
  private String resultCode;

  @Schema(description = "처리 결과 메시지", example = "성공")
  private String resultMessage;

  @Schema(description = "처리된 건수", example = "5")
  private int processedCount;
}

