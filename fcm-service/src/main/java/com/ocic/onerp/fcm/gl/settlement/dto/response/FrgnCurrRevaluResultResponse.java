/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluResultResponse.java (fcm-service)
 * 설명        : 외화평가 처리 결과 응답 DTO
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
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
@Schema(description = "외화평가 처리 결과 응답 DTO")
public class FrgnCurrRevaluResultResponse {
  
  @Schema(description = "처리결과", example = "S")
  private String pResult;
  
  @Schema(description = "에러메시지", example = "")
  private String pErrbuff;
  
  @Schema(description = "전표헤더ID", example = "12345")
  private Long slpHeaderId;
}

