/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementDetailResponse.java (fcm-service)
 * 설명        : 선급비용 정산 처리 상세 목록 응답 DTO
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
@Schema(description = "선급비용 정산 처리 상세 목록 응답 DTO")
public class PrepaidExpenseSettlementDetailResponse {
  
  @Schema(description = "체크", example = "N")
  private String chk;
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "조직ID", example = "ORG001")
  private String orgId;
  
  @Schema(description = "조직명", example = "본사")
  private String orgNme;
  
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
  private String monthAmt;
  
  @Schema(description = "월비용(외화)", example = "900")
  private String monthForeAmt;
  
  @Schema(description = "발생금액(원화)", example = "5000000")
  private String occurAmt;
  
  @Schema(description = "발생금액(외화)", example = "4500")
  private String frgnCurrAmt;
  
  @Schema(description = "잔액(원화)", example = "4000000")
  private String janAmt;
  
  @Schema(description = "잔액(외화)", example = "3600")
  private String janAmtFr;
  
  @Schema(description = "전표생성여부", example = "N")
  private String creationYn;
  
  @Schema(description = "선급비용계정", example = "1210101")
  private String fromAccount;
  
  @Schema(description = "선급비용계정명", example = "선급비용")
  private String fromAcctName;
  
  @Schema(description = "비용계정", example = "8210101")
  private String toAccount;
  
  @Schema(description = "비용계정명", example = "비용계정명")
  private String toAcctName;
  
  @Schema(description = "발생부서", example = "DEPT100")
  private String fromDept;
  
  @Schema(description = "발생부서명", example = "생산1팀")
  private String fromDeptName;
  
  @Schema(description = "귀속부서", example = "DEPT200")
  private String toDept;
  
  @Schema(description = "귀속부서명", example = "경영지원팀")
  private String toDeptName;
  
  @Schema(description = "회차", example = "1")
  private String numberTimes;
  
  @Schema(description = "거래처", example = "CUST001")
  private String supplier;
  
  @Schema(description = "거래처명", example = "공급업체A")
  private String custname;
  
  @Schema(description = "발생일", example = "20241201")
  private String occurDate;
  
  @Schema(description = "만기일", example = "20251201")
  private String maturDate;
  
  @Schema(description = "일수", example = "365")
  private String days;
  
  @Schema(description = "적요", example = "정산 처리")
  private String attribute1;
  
  @Schema(description = "비고2", example = "")
  private String attribute2;
  
  @Schema(description = "비고3", example = "")
  private String attribute3;
  
  @Schema(description = "GL수기처리여부", example = "N")
  private String attribute8;
  
  @Schema(description = "작성일시", example = "2025-01-01 10:00:00")
  private String creationDate;
  
  @Schema(description = "작성자", example = "user1")
  private String createdBy;
  
  @Schema(description = "비용코드", example = "COST001")
  private String costCenter;
  
  @Schema(description = "비용코드명", example = "공정코드명")
  private String costCenterName;
  
  @Schema(description = "전표번호", example = "20250101-0001-1")
  private String glNumber;
  
  @Schema(description = "기준통화", example = "KRW")
  private String gCurr;
  
  @Schema(description = "기준통화자릿수", example = "2")
  private String gCurrDeci;
  
  @Schema(description = "기준통화포맷", example = "###,###,###,##0")
  private String gCurrFormat;
  
  @Schema(description = "인보이스ID", example = "123456")
  private String invoiceId;
  
  @Schema(description = "인보이스라인ID", example = "123456-1")
  private String invoiceLineId;
  
  @Schema(description = "통화", example = "KRW")
  private String currency;
  
  @Schema(description = "원가옵션", example = "OPT")
  private String cstCdeOpt;
  
  @Schema(description = "전기여부", example = "N")
  private String exptnTgt;
}



