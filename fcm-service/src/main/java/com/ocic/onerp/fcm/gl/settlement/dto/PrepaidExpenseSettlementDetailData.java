/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementDetailData.java (fcm-service)
 * 설명        : 선급비용 정산 처리 상세 데이터 DTO
 * 변경이력    :
 * - 2025.12.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto;

import java.math.BigDecimal;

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
@Schema(description = "선급비용 정산 처리 상세 데이터 DTO")
public class PrepaidExpenseSettlementDetailData {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "작성부서", example = "DEPT001")
  private String mkDeptPayCertf;
  
  @Schema(description = "작성일자", example = "20250101")
  private String mkDatePayCertf;
  
  @Schema(description = "작성순번", example = "1")
  private String serPayCertf;
  
  @Schema(description = "작성세부순번", example = "1")
  private String seqPayCertf;
  
  @Schema(description = "적용년월", example = "202501")
  private String applyYm;
  
  @Schema(description = "월비용(원화)", example = "1000000")
  private BigDecimal monthAmt;
  
  @Schema(description = "월비용(외화)", example = "900.00")
  private BigDecimal monthForeAmt;
  
  @Schema(description = "발생금액(원화)", example = "5000000")
  private BigDecimal occurAmt;
  
  @Schema(description = "발생금액(외화)", example = "4500.00")
  private BigDecimal frgnCurrAmt;
  
  @Schema(description = "선급비용계정", example = "1210101")
  private String fromAccount;
  
  @Schema(description = "비용계정", example = "8210101")
  private String toAccount;
  
  @Schema(description = "발생부서", example = "DEPT100")
  private String fromDept;
  
  @Schema(description = "귀속부서", example = "DEPT200")
  private String toDept;
  
  @Schema(description = "회차", example = "1")
  private String numberTimes;
  
  @Schema(description = "거래처", example = "CUST001")
  private String supplier;
  
  @Schema(description = "발생일", example = "20241201")
  private String occurDate;
  
  @Schema(description = "만기일", example = "20251201")
  private String maturDate;
  
  @Schema(description = "적요", example = "정산 처리")
  private String attribute1;
  
  @Schema(description = "비고2", example = "")
  private String attribute2;
  
  @Schema(description = "비고3", example = "")
  private String attribute3;
  
  @Schema(description = "비용코드", example = "COST001")
  private String costCenter;
  
  @Schema(description = "인보이스ID", example = "123456")
  private String invoiceId;
  
  @Schema(description = "인보이스라인ID", example = "123456-1")
  private String invoiceLineId;
  
  @Schema(description = "통화", example = "KRW")
  private String currency;
  
  @Schema(description = "작성자", example = "user1")
  private String createdBy;
}

