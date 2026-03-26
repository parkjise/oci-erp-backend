/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateInvoiceLineData.java (fcm-service)
 * 설명        : 선급비용자료생성 인보이스라인 데이터 DTO
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto;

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
@Schema(description = "선급비용자료생성 인보이스라인 데이터 DTO")
public class PrepaidExpenseCreateInvoiceLineData {
  
  @Schema(description = "선급비용여부", example = "Y")
  private String prepaidExp;
  
  @Schema(description = "인보이스라인ID", example = "123456")
  private String invoiceLineId;
  
  @Schema(description = "행상태", example = "U")
  private String rowStatus;
}









