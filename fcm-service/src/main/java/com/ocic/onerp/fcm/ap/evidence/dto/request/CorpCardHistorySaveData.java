/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardHistorySaveData.java (fcm-service)
 * 설명        : 법인카드 연동 사용내역 저장 데이터 DTO
 * 변경이력    :
 * - 2026.02.23 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
@Schema(description = "법인카드 연동 사용내역 저장 데이터 DTO")
public class CorpCardHistorySaveData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "헤더 ID", example = "11111", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "accrdApvId: 필수 입력 항목입니다.")
  private BigDecimal accrdApvId;

  @Schema(description = "라인 ID", example = "11111")
  private BigDecimal accrdApvLineId;

  @Schema(description = "증빙계정", example = "11111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCode;

  @Schema(description = "적요", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String remark;

  @Schema(description = "귀속부서", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String pssnDept;

  @Schema(description = "사용자", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String useEmployeeId;

  @Schema(description = "프로젝트", example = "111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String projectCode;

  @Schema(description = "접대비 증빙", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String entertainEvidence;

  @Schema(description = "공정구분", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String costCode;

  @Schema(description = "사업장", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String orgId;

  @Schema(description = "참여자", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String participant;

  @Schema(description = "품목구분", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String itemGroup;

  @Schema(description = "사유", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String reason;

  @Schema(description = "차량번호", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String carNo;

  @Schema(description = "불공제여부", example = "N")
  @Pattern(regexp = "^([NY])$", message = "nonDeducYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String nonDeducYn;

  public String getNonDeducYn() {
    if (this.nonDeducYn == null) {
      return "N";
    }
    return this.nonDeducYn;
  }

  @Schema(description = "불공제사유", example = "")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String nonDeducReason;

  @Schema(description = "공급금액", example = "1000", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "spplyAmount: 필수 입력 항목입니다.")
  private BigDecimal spplyAmount;

  @Schema(description = "부가세", example = "100", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "vatAmount: 필수 입력 항목입니다.")
  private BigDecimal vatAmount;

  @JsonIgnore
  private BigDecimal oriApproveAmt;
  @JsonIgnore
  private BigDecimal oriSpplyAmt;
  @JsonIgnore
  private BigDecimal oriVatAmt;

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
  @JsonIgnore
  private String attribute6;
  @JsonIgnore
  private String attribute7;
  @JsonIgnore
  private String attribute8;
  @JsonIgnore
  private String attribute9;
  @JsonIgnore
  private String attribute10;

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

}
