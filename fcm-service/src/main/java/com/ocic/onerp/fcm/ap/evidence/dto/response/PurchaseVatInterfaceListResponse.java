/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceListResponse.java (fcm-service)
 * 설명        : 매입부가세 연동 상세 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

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
@Schema(description = "매입부가세 연동 상세 목록 응답 DTO")
public class PurchaseVatInterfaceListResponse {

  private String orgId;
  private String custno;
  private String suName;
  private String custName;
  private String regtno;
  private String taxCode;
  private String taxType;
  private BigDecimal amt;
  private BigDecimal vat;
  private BigDecimal apInvId;
  private String apKey;
  private String glSlipNo;
  private String relAccCode;
  private String relAccName;
  private String relAccSubCode;
  private String relAccSubName;
  private String pssnDept;
  private String pssnDeptName;

  private String billIssueDate;
  public String getBillIssueDate() {
    if (this.billIssueDate == null) {
      return null;
    }
    return String.format(
        "%s-%s-%s",
        this.billIssueDate.substring(0, 4),
        this.billIssueDate.substring(4, 6),
        this.billIssueDate.substring(6, 8)
    );
  }

  private String elecYn;
  private String exDeductReason;
  private String assetYn;
  private String assetReason;
  private String dtletcReason;
  private String taxOrgId;
  private String taxOrgName;
  private String nonDeduct;
  private String relCusYn;
  private String defAccCode;
  private String defAccName;

  private String defBillDate;
  public String getDefBillDate() {
    if (this.defBillDate == null) {
      return null;
    }
    return String.format(
        "%s-%s-%s",
        this.defBillDate.substring(0, 4),
        this.defBillDate.substring(4, 6),
        this.defBillDate.substring(6, 8)
    );
  }

  private String defTaxOrg;
  private String vatTaxCate2;
  private String poMatchYn;
  private String vatNumber;
  private String bpEmail;
  private String empCode;
  private String empName;
  private String bukrs;
  private String bupla;
  private String invSeq;
  private String status;
  private String minOrg;
  private String maxOrg;
  private String invSts;
  private String enabledFlag;

  public String getDescH() {
    String custName = this.custName;
    if (custName == null) {
      custName = "";
    }
    return String.format("매입부가세 자동생성(%s)", custName);
  }

  private BigDecimal invoiceLineId;

  private String payCertExptnSrc;
  private BigDecimal accSlpId;

}


