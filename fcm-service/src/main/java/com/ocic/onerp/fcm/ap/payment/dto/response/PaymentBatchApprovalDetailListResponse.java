/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchApprovalDetailListResponse.java (fcm-service)
 * 설명        : 지급처리일괄결재 상세 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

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
@Schema(description = "지급처리일괄결재 상세 목록 응답 DTO")
public class PaymentBatchApprovalDetailListResponse {

  @Schema(description = "지급번호", example = "11111")
  private BigDecimal paymentId;

  @Schema(description = "지결번호", example = "102-20250101-1")
  private String invoiceNo;

  @Schema(description = "거래처코드", example = "11111")
  private String invCustno;

  @Schema(description = "거래처", example = "")
  private String invCusNme;

  @Schema(description = "화폐", example = "KRW")
  private String invCurr;

  @Schema(description = "환율타입", example = "User")
  private String invExType;

  @Schema(description = "환율", example = "1.124")
  private BigDecimal invExRate;

  @Schema(description = "지결금액(발생)", example = "2700500")
  private BigDecimal invEntAmt;

  @Schema(description = "지결금액(원화)", example = "2700500")
  private BigDecimal invAcctAmt;

  @Schema(description = "환산손익", example = "0")
  private BigDecimal gainLossAmt;

  @Schema(description = "지결대변계정", example = "11111")
  private String invAccCode;

  @Schema(description = "지결대변계정명", example = "")
  private String invAccNme;

  @Schema(description = "적요", example = "")
  private String invDesc;

  @Schema(description = "귀속부서", example = "102")
  private String invPssnDept;

  @Schema(description = "귀속부서명", example = "")
  private String mkDeptNme;

  // ------------------------------

  @JsonIgnore
  private String mkOfficeId;
  @JsonIgnore
  private String mkDept;
  @JsonIgnore
  private String mkDate;
  @JsonIgnore
  private BigDecimal mkSer;
  @JsonIgnore
  private String userId;
  @JsonIgnore
  private LocalDate wrkDate;
  @JsonIgnore
  private String attribute1;
  @JsonIgnore
  private String attribute2;
  @JsonIgnore
  private String attribute3;
  @JsonIgnore
  private String attribute4;
  @JsonIgnore
  private String attribute5;

}
