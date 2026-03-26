/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementProcRequest.java (fcm-service)
 * 설명        : 선급비용 정산 처리 전표 생성/취소 요청 DTO
 * 변경이력    :
 * - 2025.12.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto.request;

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
@Schema(description = "선급비용 정산 처리 전표 생성/취소 요청 DTO")
public class PrepaidExpenseSettlementProcRequest {

  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;

  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;

  @Schema(description = "부서코드", example = "DEPT001")
  private String dept;

  @Schema(description = "작성일자", example = "20250101")
  private String date;

  @Schema(description = "작성순번", example = "1")
  private String serPayCertf;

  @Schema(description = "작성세부순번", example = "1")
  private String seqPayCertf;

  @Schema(description = "적용년월", example = "202501")
  private String applyYm;

  @Schema(description = "GL 처리일자", example = "20250131")
  private String glDate;

  @Schema(description = "통화", example = "KRW")
  private String currency;

  @Schema(description = "사용자ID", example = "USER001")
  private String userId;

  @Schema(description = "전표ID", example = "1000001")
  private String accSlpId;

  @Schema(description = "판매유형", example = "EXPENSE")
  private String saleType;
}
