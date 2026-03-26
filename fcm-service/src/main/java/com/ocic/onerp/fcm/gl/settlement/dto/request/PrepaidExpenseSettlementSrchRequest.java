/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementSrchRequest.java (fcm-service)
 * 설명        : 지선급비용 정산 처리 조회 요청 DTO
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
@Schema(description = "선급비용 정산 처리 조회 요청 DTO")
public class PrepaidExpenseSettlementSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "조직ID", example = "ORG001")
  private String asOrgId;
  
  @Schema(description = "거래처번호", example = "CUST001")
  private String asSupplier;
  
  @Schema(description = "부서코드", example = "DEPT001")
  private String asDept;
  
  @Schema(description = "적용시작년월", example = "202501")
  private String asMonthFr;
  
  @Schema(description = "적용종료년월", example = "202512")
  private String asMonthTo;
  
  @Schema(description = "전표생성여부", example = "N")
  private String asRbYn;
  
  @Schema(description = "GL수기처리여부", example = "N")
  private String asAttribute8;
  
  @Schema(description = "기준통화", example = "KRW")
  private String asGCurr;
  
  @Schema(description = "기준통화자릿수", example = "2")
  private String asGCurrDeci;
  
  @Schema(description = "기준통화포맷", example = "###,###,###,##0")
  private String asGCurrFormat;
}



