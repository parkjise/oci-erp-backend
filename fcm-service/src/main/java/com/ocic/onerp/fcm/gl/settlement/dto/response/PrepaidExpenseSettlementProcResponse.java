/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementProcResponse.java (fcm-service)
 * 설명        : 선급비용 정산 처리 전표 생성/취소 응답 DTO
 * 변경이력    :
 * - 2025.12.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto.response;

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
@Schema(description = "선급비용 정산 처리 전표 생성/취소 응답 DTO")
public class PrepaidExpenseSettlementProcResponse {

  @Schema(description = "결과코드", example = "S")
  private String result;

  @Schema(description = "오류메시지", example = "")
  private String errbuff;
}
