/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateHeaderData.java (fcm-service)
 * 설명        : 선급비용자료생성 헤더 데이터 DTO
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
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
@Schema(description = "선급비용자료생성 헤더 데이터 DTO")
public class PrepaidExpenseCreateHeaderData {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "사업장ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "작성부서", example = "DEPT001")
  private String mkDeptPayCertf;
  
  @Schema(description = "작성일자", example = "20251201")
  private String mkDatePayCertf;
  
  @Schema(description = "일련번호", example = "1")
  private String serPayCertf;
  
  @Schema(description = "라인번호", example = "1")
  private String seqPayCertf;
  
  @Schema(description = "인보이스ID", example = "12345")
  private String invoiceId;
  
  @Schema(description = "인보이스라인ID", example = "123456")
  private String invoiceLineId;
  
  @Schema(description = "발생금액", example = "1000000")
  private BigDecimal occurAmt;
  
  @Schema(description = "외화금액", example = "1000.00")
  private BigDecimal frgnCurrAmt;
  
  @Schema(description = "발생일자", example = "20251201")
  private String occurDate;
  
  @Schema(description = "만기일자", example = "20251231")
  private String maturDate;
  
  @Schema(description = "생성여부", example = "Y")
  private String creationYn;
  
  @Schema(description = "정산금액", example = "1000000")
  private BigDecimal applyAmount;
  
  @Schema(description = "선급비용계정", example = "ACC001")
  private String fromAccount;
  
  @Schema(description = "비용계정", example = "ACC002")
  private String toAccount;
  
  @Schema(description = "FROM귀속부서", example = "DEPT001")
  private String fromDept;
  
  @Schema(description = "TO귀속부서", example = "DEPT002")
  private String toDept;
  
  @Schema(description = "거래처코드", example = "CUST001")
  private String supplier;
  
  @Schema(description = "횟수", example = "12")
  private String numberTimes;
  
  @Schema(description = "공정코드", example = "COST001")
  private String costCenter;
  
  @Schema(description = "사업부", example = "DVS001")
  private String dvs;
  
  @Schema(description = "화폐", example = "USD")
  private String currency;
  
  @Schema(description = "차량번호", example = "12가3456")
  private String carNum;
  
  @Schema(description = "비고", example = "비고")
  private String attribute1;
  
  @Schema(description = "속성2", example = "")
  private String attribute2;
  
  @Schema(description = "월할여부", example = "Y")
  private String attribute3;
  
  @Schema(description = "속성4", example = "")
  private String attribute4;
  
  @Schema(description = "속성5", example = "")
  private String attribute5;
  
  @Schema(description = "속성6", example = "")
  private String attribute6;
  
  @Schema(description = "속성7", example = "")
  private String attribute7;
  
  @Schema(description = "속성8", example = "")
  private String attribute8;
  
  @Schema(description = "속성9", example = "")
  private String attribute9;
  
  @Schema(description = "속성10", example = "")
  private String attribute10;
  
  @Schema(description = "EAT_KEY", example = "553565")
  private Long eatKey;
  
  @Schema(description = "DOC_ID", example = "187130")
  private Long docId;
  
  @Schema(description = "행상태", example = "C")
  private String rowStatus;
}









