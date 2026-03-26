/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluDetailListResponse.java (fcm-service)
 * 설명        : 외화평가 상세 목록 응답 DTO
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
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "외화평가 상세 목록 응답 DTO")
public class FrgnCurrRevaluDetailListResponse {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "기준일자", example = "20251203")
  private String stdDate;
  
  @Schema(description = "평가구분", example = "AR")
  private String evaluationType;
  
  @Schema(description = "통화", example = "USD")
  private String currency;
  
  @Schema(description = "계정코드", example = "1111205")
  private String accCde;
  
  @Schema(description = "계정명", example = "외상매출금")
  private String accName;
  
  @Schema(description = "관리번호1", example = "CUST001")
  private String accMgmtNbr1;
  
  @Schema(description = "관리번호1명", example = "거래처명")
  private String accMgmtNbr1Name;
  
  @Schema(description = "관리번호2", example = "")
  private String accMgmtNbr2;
  
  @Schema(description = "환율", example = "1300.00")
  private BigDecimal exchangeRate;
  
  @Schema(description = "외화금액", example = "1000.00")
  private BigDecimal occurAmtFr;
  
  @Schema(description = "원화금액", example = "1300000")
  private BigDecimal occurAmt;
  
  @Schema(description = "평가환율", example = "1350.00")
  private BigDecimal evaluExRate;
  
  @Schema(description = "환산금액", example = "1350000")
  private BigDecimal exchangeAmt;
  
  @Schema(description = "환산평가손익", example = "50000")
  private BigDecimal gainLossAmt;
  
  @Schema(description = "전표헤더ID", example = "12345")
  private String slpHeaderId;
  
  @Schema(description = "전표번호", example = "20251203-00001")
  private String slipNo;
  
  @Schema(description = "속성01", example = "")
  private String attribute01;
  
  @Schema(description = "속성02", example = "")
  private String attribute02;
  
  @Schema(description = "속성03", example = "")
  private String attribute03;
  
  @Schema(description = "속성04", example = "")
  private String attribute04;
  
  @Schema(description = "속성05", example = "")
  private String attribute05;
  
  @Schema(description = "속성06", example = "")
  private String attribute06;
  
  @Schema(description = "속성07", example = "")
  private String attribute07;
  
  @Schema(description = "속성08", example = "")
  private String attribute08;
  
  @Schema(description = "속성09", example = "")
  private String attribute09;
  
  @Schema(description = "속성10", example = "")
  private String attribute10;
  
  @Schema(description = "송장번호", example = "INV-001")
  private String invoiceNumber;
  
  @Schema(description = "매출번호", example = "SALES-001")
  private String salesNo;
  
  @Schema(description = "송장ID", example = "12345")
  private String invoiceId;
  
  @Schema(description = "매출마스터ID", example = "12345")
  private String slsMstId;
  
  @Schema(description = "귀속부서", example = "DEPT001")
  private String pssnDept;
  
  @Schema(description = "사업장ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "사업부", example = "DVS001")
  private String dvs;
  
  @Schema(description = "통화정밀도", example = "2")
  private String eCurrPre;
  
  @Schema(description = "통화환산율", example = "1")
  private String eCurrConv;
  
  @Schema(description = "통화포맷", example = "###,###,###.##")
  private String eCurrFormat;
  
  @Schema(description = "통화포맷", example = "###,###,###.##")
  private String currFormat;
}

