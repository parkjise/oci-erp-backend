/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateListResponse.java (fcm-service)
 * 설명        : 선급비용자료생성 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto.response;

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
@Schema(description = "선급비용자료생성 목록 응답 DTO")
public class PrepaidExpenseCreateListResponse {
  
  @Schema(description = "체크", example = "Y")
  private String chk;
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "사업장ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "작성부서", example = "DEPT001")
  private String mkDeptPayCertf;
  
  @Schema(description = "작성일자", example = "20251201")
  private String mkDatePayCertf;
  
  @Schema(description = "작성일자(표시용)", example = "20251201")
  private String mkDate;
  
  @Schema(description = "일련번호", example = "1")
  private String serPayCertf;
  
  @Schema(description = "라인번호", example = "1")
  private String seqPayCertf;
  
  @Schema(description = "발생금액", example = "1000000")
  private BigDecimal occurAmt;
  
  @Schema(description = "외화금액", example = "1000.00")
  private BigDecimal frgnCurrAmt;
  
  @Schema(description = "발생일자", example = "20251201")
  private String occurDate;
  
  @Schema(description = "발생일자(표시용)", example = "20251201")
  private String oDate;
  
  @Schema(description = "만기일자", example = "20251231")
  private String maturDate;
  
  @Schema(description = "만기일자(표시용)", example = "20251231")
  private String mDate;
  
  @Schema(description = "생성여부", example = "Y")
  private String creationYn;
  
  @Schema(description = "정산금액", example = "1000000")
  private BigDecimal applyAmount;
  
  @Schema(description = "선급비용계정", example = "ACC001")
  private String fromAccount;
  
  @Schema(description = "선급비용계정명", example = "선급비용")
  private String fromAcctNme;
  
  @Schema(description = "비용계정", example = "ACC002")
  private String toAccount;
  
  @Schema(description = "비용계정명", example = "비용")
  private String toAcctNme;
  
  @Schema(description = "FROM귀속부서", example = "DEPT001")
  private String fromDept;
  
  @Schema(description = "FROM귀속부서명", example = "영업부")
  private String fromDeptName;
  
  @Schema(description = "TO귀속부서", example = "DEPT002")
  private String toDept;
  
  @Schema(description = "TO귀속부서명", example = "관리부")
  private String toDeptName;
  
  @Schema(description = "TO사업장", example = "ORG001")
  private String toDeptOrg;
  
  @Schema(description = "횟수", example = "12")
  private String numberTimes;
  
  @Schema(description = "거래처코드", example = "CUST001")
  private String supplier;
  
  @Schema(description = "거래처명", example = "거래처명")
  private String custname;
  
  @Schema(description = "비고", example = "비고")
  private String attribute1;
  
  @Schema(description = "이관여부", example = "Y")
  private String modified;
  
  @Schema(description = "공정코드", example = "COST001")
  private String costCenter;
  
  @Schema(description = "공정코드명", example = "공정명")
  private String costCenterName;
  
  @Schema(description = "화폐", example = "USD")
  private String currency;
  
  @Schema(description = "인보이스ID", example = "12345")
  private String invoiceId;
  
  @Schema(description = "인보이스라인ID", example = "123456")
  private String invoiceLineId;
  
  @Schema(description = "지출결의번호", example = "DEPT001-20251201-1")
  private String invoiceNo;
  
  @Schema(description = "차량번호", example = "12가3456")
  private String carNum;
  
  @Schema(description = "월할여부", example = "Y")
  private String attribute3;
  
  @Schema(description = "사업부", example = "DVS001")
  private String dvs;
  
  @Schema(description = "신규자료여부", example = "Y")
  private String newData;
  
  @Schema(description = "기준통화", example = "KRW")
  private String gCurr;
  
  @Schema(description = "기준통화소수점", example = "0")
  private String gCurrDeci;
  
  @Schema(description = "기준통화포맷", example = "###,###,###")
  private String gCurrFormat;
  
  @Schema(description = "외화포맷", example = "###,###,###.##")
  private String eCurrFormat;
  
  @Schema(description = "외화소수점", example = "2")
  private String eCurrDeci;
  
  @Schema(description = "계정코드옵션", example = "Y")
  private String cstCdeOpt;
}









