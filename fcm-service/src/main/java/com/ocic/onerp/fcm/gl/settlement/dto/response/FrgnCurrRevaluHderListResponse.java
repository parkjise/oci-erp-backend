/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluHderListResponse.java (fcm-service)
 * 설명        : 외화평가 헤더 목록 응답 DTO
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
@Schema(description = "외화평가 헤더 목록 응답 DTO")
public class FrgnCurrRevaluHderListResponse {
  
  @Schema(description = "평가구분", example = "AR")
  private String evalType;
  
  @Schema(description = "전표번호", example = "20251203-00001")
  private String slipNo;
  
  @Schema(description = "Reverse 전표번호", example = "20260101-00001")
  private String revSlipNo;
  
  @Schema(description = "평가구분코드", example = "AR")
  private String evaluationType;
  
  @Schema(description = "전표헤더ID", example = "12345")
  private String slpHeaderId;
  
  @Schema(description = "Reverse 전표헤더ID", example = "12346")
  private String revSlpHeaderId;
  
  @Schema(description = "기준일자", example = "20251203")
  private String stdDate;
  
  @Schema(description = "외화평가ID", example = "12345")
  private String frExEvalId;
  
  @Schema(description = "전표전기여부", example = "Y")
  private String slipNoPosted;
  
  @Schema(description = "Reverse 전표전기여부", example = "N")
  private String revSlipNoPosted;
  
  @Schema(description = "생성자", example = "USER001")
  private String createdBy;
  
  @Schema(description = "생성일시", example = "2025-12-03 10:00:00")
  private String creationDate;
  
  @Schema(description = "최종수정자", example = "USER001")
  private String lastUpdatedBy;
  
  @Schema(description = "최종수정일시", example = "2025-12-03 10:00:00")
  private String lastUpdateDate;
  
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  private String programId;
  
  @Schema(description = "터미널ID", example = "LOCAL")
  private String terminalId;
}

