/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferProceedData.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관 신청 응답 DTO
 * 변경이력    :
 * - 2026.01.13 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcDtaTrnsferListResponse;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.Getter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@ToString
@Schema(description = "고정자산 대체자료 이관 신청 DTO")
public class FAReplcDtaTrnsferProceedData {

  @Schema(description = "Mass Id", example = "1111")
  private Long massId;

  @Schema(description = "비고", example = "개발용 비고 예시")
  private final String remarks;

  @Schema(description = "사업장코드", example = "HO")
  private final String orgId;

  @Schema(description = "", example = "20251201")
  private final String mkDatePayCertf;

  @Schema(description = "금액", example = "13832000")
  private final BigDecimal occurAmt;

  @Schema(description = "수량", example = "4")
  private final BigDecimal invoiceQty;

  @Schema(description = "지결/출고계정", example = "1111111")
  private final String invoiceAccount;

  @Schema(description = "", example = "111")
  private final String mkDeptPayCertf;

  @Schema(description = "", example = "")
  private final BigDecimal serPayCertf;

  @Schema(description = "", example = "")
  private final BigDecimal seqPayCertf;

  @Schema(description = "거래처", example = "111111")
  private final String cusCde;

  @Schema(description = "구매결의번호", example = "1111111")
  private final String kpono;

  @Schema(description = "Type", example = "INV")
  private final String type;

  @Schema(description = "", example = "OSE")
  private final String mkOfficeId;

  @Schema(description = "Interface Id", example = "1111")
  private Long faInterfaceId;

  @Schema(description = "", example = "111111")
  private final String cstCde;

  @Schema(description = "", example = "")
  private final String tTypeId;

  @Schema(description = "", example = "")
  private final String tActionId;

  @Schema(description = "", example = "")
  private final String tSourceTypeId;

  @Schema(description = "", example = "")
  private final String tSourceId;

  @Schema(description = "", example = "")
  private final String tCode;

  @Schema(description = "", example = "")
  private final String tSlip;

  @Schema(description = "", example = "0000011111")
  private final String tNo;

  @Schema(description = "", example = "1")
  private final BigDecimal tSeq;

  @Schema(description = "SRC ID", example = "11111")
  private final BigDecimal id;

  @Schema(description = "원천키", example = "111-20251201-111")
  private final String srcKey;

  @Schema(description = "Project Code", example = "11111")
  private final String projectCode;

  @Schema(description = "귀속부서코드", example = "111")
  private final String assetDeptCd;

  // ------------------------------

  @Schema(description = "", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private final LocalDate glDate;

  public String getBasicIsoDateStringGlDate() {
    if (this.glDate == null) {
      return null;
    }
    return this.glDate.format(DateTimeFormatter.BASIC_ISO_DATE);
  }

  public String getGlYymm() {
    String result = this.getBasicIsoDateStringGlDate();
    if (result == null) {
      return null;
    }
    return result.substring(0, 6);
  }

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
//  @Builder.Default
  private String programId = "FCM-SERVICE";

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    if (this.programId == null) {
      return "FCM-SERVICE";
    }
    return this.programId;
  }

  // ------------------------------

  public String getBasicIsoDateStringLastUpdateDate() {
    return this.getLastUpdateDate().format(DateTimeFormatter.BASIC_ISO_DATE);
  }

  // ------------------------------

  public FAReplcDtaTrnsferProceedData(
      FAReplcDtaTrnsferListResponse data,
      String lastUpdatedBy,
      String terminalId) {
    super();
    this.remarks = data.getRemarks();
    this.orgId = data.getOrgId();
    this.mkDatePayCertf = data.getMkDatePayCertf();
    this.occurAmt = data.getOccurAmt();
    if (data.getInvoiceQty() == null) {
      this.invoiceQty = new BigDecimal(0);
    } else {
      this.invoiceQty = data.getInvoiceQty();
    }
    this.invoiceAccount = data.getInvoiceAccount();
    this.mkDeptPayCertf = data.getMkDeptPayCertf();
    this.serPayCertf = data.getSerPayCertf();
    this.seqPayCertf = data.getSeqPayCertf();
    this.cusCde = data.getCusCde();
    this.kpono = data.getKpono();
    this.type = data.getType();
    this.mkOfficeId = data.getMkOfficeId();
    this.cstCde = data.getCstCde();
    this.tTypeId = data.getTTypeId();
    this.tActionId = data.getTActionId();
    this.tSourceTypeId = data.getTSourceTypeId();
    this.tSourceId = data.getTSourceId();
    this.tCode = data.getTCode();
    this.tSlip = data.getTSlip();
    this.tNo = data.getTNo();
    if (data.getTSeq() == null) {
      this.tSeq = new BigDecimal(0);
    } else {
      this.tSeq = data.getTSeq();
    }
    this.id = data.getId();
    this.srcKey = data.getSrcKey();
    this.projectCode = data.getProjectCode();
    this.assetDeptCd = data.getAssetDeptCd();
    this.glDate = data.getGlDate();
    this.lastUpdatedBy = lastUpdatedBy;
    this.terminalId = terminalId;
  }

  public FAReplcDtaTrnsferProceedData(
      FAReplcDtaTrnsferListResponse data,
      long massId,
      long faInterfaceId,
      String lastUpdatedBy,
      String terminalId) {
    this(data, lastUpdatedBy, terminalId);
    this.massId = massId;
    this.faInterfaceId = faInterfaceId;
  }

}
