/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessSlipHderData.java (fcm-service)
 * 설명        : 고정자산 대체자료 전표 헤더 생성 데이터 DTO
 * 변경이력    :
 * - 2026.01.26 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.Getter;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
public class FAReplcProcessSlipHderData {

  private final BigDecimal slpHeaderId;

  private final String bltOfficeId;

  private final String bltDeptAckSlp;

  private final String bltDateAckSlp;

  private final BigDecimal serAckSlp;

  private final String makeDept;

  private final String slipType;

  private final BigDecimal sumTotAmt;

  private final BigDecimal crDbCnt;

  private final String exptnTgt;

  private final String slipExptnSrc;

  private final String orgId;

  private final String userId;

  private final String sourceTable;

  private final String keyFieldNames;

  private final String keyDataType;

  private final String keyValue;

  private final String reference1;

  private final String curUnit;

  private final String description;

  private final String dvs;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  public String getBasicIsoDateStringLastUpdateDate() {
    return this.getLastUpdateDate().format(DateTimeFormatter.BASIC_ISO_DATE);
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    return "FCM-SERVICE";
  }

  // ------------------------------

  public FAReplcProcessSlipHderData(
      FAReplcProcessSlipInterfaceData slipInterface,
      BigDecimal slpHeaderId,
      String basicIsoDateStringBltDateAckSlp,
      BigDecimal serAckSlp,
      BigDecimal sumTotAmt,
      BigDecimal crDdCnt,
      String exptnTgt,
      String lastUpdatedBy,
      String terminalId) {
    this.slpHeaderId = slpHeaderId;
    this.bltOfficeId = slipInterface.getHBltOfficeId();
    this.bltDeptAckSlp = slipInterface.getHBltDeptAckSlp();
    this.bltDateAckSlp = basicIsoDateStringBltDateAckSlp;
    this.serAckSlp = serAckSlp;
    this.userId = slipInterface.getUserId();
    this.sumTotAmt = sumTotAmt;
    this.crDbCnt = crDdCnt;
    this.makeDept = slipInterface.getHMakeDept();
    this.slipType = slipInterface.getHSlipType();
    this.exptnTgt = exptnTgt;
    this.slipExptnSrc = slipInterface.getHSlipSrc();
    this.orgId = slipInterface.getHOrgId();
    this.sourceTable = slipInterface.getHSourceTable();
    this.keyFieldNames = slipInterface.getHKeyFieldNames();
    this.keyDataType = slipInterface.getHKeyDataType();
    this.keyValue = slipInterface.getHKeyValue();
    this.reference1 = slipInterface.getHReference1();
    this.curUnit = slipInterface.getHCurrUnit();
    this.dvs = this.orgId;
    this.description = slipInterface.getHDescription();
    this.lastUpdatedBy = lastUpdatedBy;
    this.terminalId = terminalId;
  }

}
