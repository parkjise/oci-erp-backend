/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentApproveInqireListResponse.java (fcm-service)
 * 설명        : 지급예정자료수정 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.09 : 윤동수 (최초 작성)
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
@Schema(description = "지급예정자료수정 목록 응답 DTO")
public class ModifyPaymentScheduleListResponse {

  @Schema(description = "회계일자", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate glDate;

  @Schema(description = "지결번호", example = "111-20250101-1")
  private String invoiceNo;

  @JsonIgnore
  private String payHopeMthd;

  @Schema(description = "Type (Invoice/Prepayment)", example = "Invoice")
  public String getInvoiceType() {
    if (this.payHopeMthd == null) {
      return null;
    }
    return switch (this.payHopeMthd) {
      case "1" -> "Invoice";
      case "2" -> "Prepayment";
      default -> null;
    };
  }

  @Schema(description = "지급방법", example = "01")
  private String cstPayMthd;

  @Schema(description = "지급방법명", example = "")
  private String cstMthdName;

  @Schema(description = "지급희망일", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate payHopeDate;

  @Schema(description = "통화", example = "KRW")
  private String currUnit;

  @JsonIgnore
  private BigDecimal krwReqAmt;
  @JsonIgnore
  private BigDecimal frgnCurrAmt;
  @Schema(description = "신청금액", example = "1")
  public BigDecimal getReqAmt() {
    if ("KRW".equals(this.currUnit)) {
      return (this.krwReqAmt != null) ? this.krwReqAmt : BigDecimal.ZERO;
    }
    return (this.frgnCurrAmt != null) ? this.frgnCurrAmt : BigDecimal.ZERO;
  }

  @Schema(description = "환율", example = "1427.4")
  private BigDecimal exchangeRate;
  public BigDecimal getExchangeRate() {
    if (this.exchangeRate == null) {
      return BigDecimal.ONE;
    }
    if (this.exchangeRate.compareTo(BigDecimal.ZERO) == 0) {
      return BigDecimal.ONE;
    }
    return this.exchangeRate;
  }

  @Schema(description = "거래처", example = "11111")
  private String cusCde;

  @Schema(description = "거래처명", example = "거래처명")
  private String custname;

  @Schema(description = "적요", example = "")
  private String description;

  @Schema(description = "작성자", example = "ADMIN")
  private String empName;

  @Schema(description = "전표번호", example = "MSD-20250101-1")
  public String getGlSlipNo() {
    if (this.shBltOfficeId == null) {
      return null;
    }
    if (!"MSD".equals(this.bltDeptAckSlp)) {
      return null;
    }
    String seg02 = (this.bltDateAckSlp != null) ? this.bltDateAckSlp : "";
    String seg03 = (this.serAckSlp != null) ? this.serAckSlp.toPlainString() : "";
    return String.format(
        "MSD-%s-%s",
        seg02,
        seg03
    );
  }

  @Schema(description = "전표승인여부", example = "N")
  public String getInvApproveYn() {
    if (this.shBltOfficeId == null) {
      return "N";
    }
    if (!"MSD".equals(this.bltDeptAckSlp)) {
      return "N";
    }
    return "Y";
  }

  @Schema(description = "전표전기여부", example = "N")
  private String exptnTgt;

  @Schema(description = "사업장", example = "HO")
  private String dvs;

  @Schema(description = "사업장명", example = "본사")
  private String orgName;

  @JsonIgnore
  private BigDecimal krwPaidAmount;
  @JsonIgnore
  private BigDecimal paidFrgnAmount;
  @Schema(description = "기지금액", example = "1")
  public BigDecimal getPaidAmount() {
    if ("KRW".equals(this.currUnit)) {
      return (this.krwPaidAmount != null) ? this.krwPaidAmount : BigDecimal.ZERO;
    }
    return (this.paidFrgnAmount != null) ? this.paidFrgnAmount : BigDecimal.ZERO;
  }

  @JsonIgnore
  private BigDecimal krwAppliedAmount;
  @JsonIgnore
  private BigDecimal appliedFrgnAmount;
  @Schema(description = "선급정산", example = "1")
  public BigDecimal getAppliedAmount() {
    if ("KRW".equals(this.currUnit)) {
      return (this.krwAppliedAmount != null) ? this.krwAppliedAmount : BigDecimal.ZERO;
    }
    return (this.appliedFrgnAmount != null) ? this.appliedFrgnAmount : BigDecimal.ZERO;
  }

  @Schema(description = "지결회사", example = "OSE")
  private String mkOfficeId;

  @Schema(description = "지결부서", example = "111")
  private String mkDeptPayCertf;

  @Schema(description = "지결년월", example = "20250101")
  private String mkDatePayCertf;

  @Schema(description = "지결번호", example = "1")
  private BigDecimal serPayCertf;

  @Schema(description = "PK", example = "OSE-111-20250101-1")
  public String getUniqueId() {
    return String.format(
        "%s-%s-%s-%s",
        this.mkOfficeId,
        this.mkDeptPayCertf,
        this.mkDatePayCertf,
        this.serPayCertf.toPlainString()
    );
  }

  @Schema(description = "지결승인일자", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate payCertfAckDate;

  @Schema(description = "GL전표회사", example = "OSE")
  private String bltOfficeId;

  @Schema(description = "GL전표부서", example = "MSD")
  private String bltDeptAckSlp;

  @Schema(description = "GL전표일자", example = "20250101")
  private String bltDateAckSlp;

  @Schema(description = "GL전표번호", example = "1")
  private BigDecimal serAckSlp;

  // shBltOfficeId: LEFT JOIN 에 성공했으면 null이 아니고, 대상을 찾지 못하면 null.
  @JsonIgnore
  private String shBltOfficeId;

  @Schema(description = "메모", example = "")
  private String taxRemark;

  @Schema(description = "CURR_FORMAT", example = "#,##0")
  private String currFormat;

  @Schema(description = "상태", example = "미승인")
  private String status;

  @Schema(description = "G/W 상태", example = "")
  private String gwStatus;

  @Schema(description = "지급조건", example = "당사조건_익월20일")
  private String paymentTerms;

  @Schema(description = "구분", example = "중소기업")
  private String smallBusinessFlag;

  @Schema(description = "전방대", example = "Y")
  private String jeonYn;

  @Schema(description = "신고서", example = "Y")
  private String nbrYn;

  // 신청금액 - 기지금액 - 선급정산
  @Schema(description = "jan", example = "1")
  public BigDecimal getJan() {
    return this.getReqAmt().subtract(this.getPaidAmount()).subtract(this.getAppliedAmount());
  }

  private BigDecimal slpHeaderId;

}
