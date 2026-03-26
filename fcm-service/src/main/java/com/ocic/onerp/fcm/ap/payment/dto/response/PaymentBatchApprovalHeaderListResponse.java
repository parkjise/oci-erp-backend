/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchApprovalHeaderListResponse.java (fcm-service)
 * 설명        : 지급처리일괄결재 헤더 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "지급처리일괄결재 헤더 목록 응답 DTO")
public class PaymentBatchApprovalHeaderListResponse {

  @Schema(description = "법인ID", example = "OSE")
  private String officeId;

  @Schema(description = "지급일", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate payDate;

  @Schema(description = "전자결재", example = "완료")
  private String appStatusName;

  @Schema(description = "지급처코드", example = "")
  private String custno;

  @Schema(description = "지급처명", example = "")
  private String custname;

  @Schema(description = "화폐", example = "KRW")
  private String curr;

  @Schema(description = "환율", example = "1.124")
  private BigDecimal exRate;

  @Schema(description = "지급금액(발생)", example = "2700500")
  private BigDecimal enteredAmt;

  @Schema(description = "지급금액(원화)", example = "2700500")
  private BigDecimal accountedAmt;

  @Schema(description = "적요", example = "")
  private String description;

  @Schema(description = "지급번호", example = "12345")
  private BigDecimal paymentId;

  @Schema(description = "전표번호", example = "MSD-20250101-1")
  private String glSlipNo;

  @Schema(description = "지급방법코드", example = "01")
  private String cstPayMthd;

  @Schema(description = "지급방법", example = "계좌이체")
  private String cstPayMthdName;

  @Schema(description = "환율타입", example = "User")
  private String exType;

  @Schema(description = "지급은행코드", example = "")
  private String bnkCde;

  @Schema(description = "지급은행", example = "기업")
  private String bnkNme;

  @Schema(description = "지급계좌", example = "101-111111-11111")
  private String acctNbr;

  @Schema(description = "지급어음", example = "")
  private String payNoteNo;

  @Schema(description = "확정", example = "")
  private String noteNoConfirm;

  @Schema(description = "계정코드", example = "11111")
  private String accCde;

  @Schema(description = "계정코드명", example = "")
  private String accNme;

  @Schema(description = "귀속부서", example = "102")
  private String payPssnDept;

  @Schema(description = "귀속부서명", example = "")
  private String payPssnDeptNme;

  @Schema(description = "작성자", example = "ADMIN")
  private String paEmpyNme;

  @Schema(description = "작성부서명", example = "")
  private String deptNme;

  @Schema(description = "지급처은행코드", example = "000")
  private String custBnkCde;

  @Schema(description = "지급처은행명", example = "사내")
  private String custBnkNme;

  @Schema(description = "SWIFT CODE", example = "")
  private String attribute3;

  @Schema(description = "지급처 계좌번호", example = "111-11-1111")
  private String custAcctNbr;

  @Schema(description = "지급처 예금주", example = "")
  private String attribute1;

  @Schema(description = "어음결제전표", example = "")
  private String noteGlSlipNo;

  @Schema(description = "회계전표ID", example = "11111")
  private BigDecimal accSlpId;

  @Schema(description = "TR전표ID", example = "")
  private BigDecimal noteAccSlpId;

  @Schema(description = "어음ID", example = "")
  private BigDecimal notePayableId;

  @Schema(description = "시산사업장코드", example = "")
  private String dvs;

  @Schema(description = "시산사업장", example = "")
  private String dvsNme;

  @Schema(description = "사업장코드", example = "")
  private String orgId;

  @Schema(description = "사업장", example = "")
  private String orgNme;

  @Schema(description = "Doc Id", example = "")
  private String docId;

  @Schema(description = "Eat Key", example = "")
  private String eatKey;

  @Schema(description = "App Status", example = "3")
  private String appStatus;

  @Schema(description = "지급승인일", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate ackDate;

  @Schema(description = "지급조건", example = "")
  private String paymentTerms;

  // ------------------------------

  @JsonIgnore
  private LocalDate noteMatureDate;
  @JsonIgnore
  private String noteGlSlipPosted;
  @JsonIgnore
  private String regtno;
  @JsonIgnore
  private String userId;
  @JsonIgnore
  private LocalDate wrkDate;
  @JsonIgnore
  private String bltDeptAckSlp;
  @JsonIgnore
  private String bltDateAckSlp;
  @JsonIgnore
  private BigDecimal serAckSlp;
  @JsonIgnore
  private String glPostedYn;
  @JsonIgnore
  private String attribute2;
  @JsonIgnore
  private String attribute4;
  @JsonIgnore
  private String attribute5;
  @JsonIgnore
  private String payPurpose;
  @JsonIgnore
  private LocalDate creationDate;

}
