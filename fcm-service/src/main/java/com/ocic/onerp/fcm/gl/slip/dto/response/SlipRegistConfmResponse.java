/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipRegistConfmResponse.java (fcm-service)
 * 설명        : 전표 등록 승인 응답 DTO
 * 변경이력    :
 * - 2025.11.24 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.response;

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
@Schema(description = "전표 등록 승인 응답 DTO")
public class SlipRegistConfmResponse {
  
  @Schema(description = "승인 순번", example = "1")
  private Long appSeq;
  
  @Schema(description = "승인자", example = "USER001")
  private String ackPer;
  
  @Schema(description = "승인자명", example = "홍길동")
  private String ackPerName;
  
  @Schema(description = "승인일", example = "2025-11-24")
  private String ackDate;
  
  @Schema(description = "상태", example = "APPROVED")
  private String status;
  
  @Schema(description = "건설사무소ID", example = "")
  private String bltOfficeId;
  
  @Schema(description = "건설부서회계전표", example = "")
  private String bltDeptAckSlp;
  
  @Schema(description = "건설일자회계전표", example = "")
  private String bltDateAckSlp;
  
  @Schema(description = "일련회계전표", example = "")
  private String serAckSlp;
  
  @Schema(description = "순서회계전표", example = "")
  private String seqAckSlp;
  
  @Schema(description = "차대유형", example = "")
  private String drCrType;
  
  @Schema(description = "생성일시", example = "")
  private String creationDate;
  
  @Schema(description = "부서명", example = "")
  private String deptName;
  
  @Schema(description = "생성사용자", example = "")
  private String crtUser;
  
  @Schema(description = "GL일자", example = "")
  private String glDate;
  
  @Schema(description = "바우처번호", example = "")
  private String voucherNum;
  
  @Schema(description = "고객명", example = "")
  private String custname;
  
  @Schema(description = "지급방법", example = "")
  private String payMthd;
  
  @Schema(description = "전표번호", example = "")
  private String slpNumber;
  
  @Schema(description = "헤더비고", example = "")
  private String remH;
  
  @Schema(description = "총금액외화", example = "")
  private String totalAmtFr;
  
  @Schema(description = "총금액", example = "")
  private String totalAmt;
  
  @Schema(description = "COA", example = "")
  private String coa;
  
  @Schema(description = "환율", example = "")
  private String exchgRate;
  
  @Schema(description = "차변금액", example = "")
  private String drAmt;
  
  @Schema(description = "대변금액", example = "")
  private String crAmt;
  
  @Schema(description = "차변금액외화", example = "")
  private String drAmtFr;
  
  @Schema(description = "대변금액외화", example = "")
  private String crAmtFr;
  
  @Schema(description = "고객명2", example = "")
  private String custName;
  
  @Schema(description = "GL일자1", example = "")
  private String glDate1;
  
  @Schema(description = "상세비고", example = "")
  private String remD;
  
  @Schema(description = "품목코드", example = "")
  private String itemCode;
  
  @Schema(description = "품목명", example = "")
  private String itemName;
  
  @Schema(description = "품목스펙1", example = "")
  private String itemSpec1;
  
  @Schema(description = "계정관리번호1명", example = "")
  private String accMgmtNbr1Nme;
  
  @Schema(description = "계정관리번호2명", example = "")
  private String accMgmtNbr2Nme;
  
  @Schema(description = "은행명", example = "")
  private String bankName;
  
  @Schema(description = "은행계좌번호", example = "")
  private String bankAcctNbr;
  
  @Schema(description = "재무상품그룹코드", example = "")
  private String finGdsGrpCde;
  
  @Schema(description = "재무상품그룹명", example = "")
  private String finGdsGrpName;
  
  @Schema(description = "품목배분유형", example = "")
  private String itemDistType;
  
  @Schema(description = "이자율", example = "")
  private String intRate;
  
  @Schema(description = "전표이체원천명", example = "")
  private String slipExptnSrcName;
  
  @Schema(description = "원천키", example = "")
  private String sourceKey;
  
  @Schema(description = "화폐", example = "")
  private String curr;
  
  @Schema(description = "공백", example = "")
  private String blank;
}




