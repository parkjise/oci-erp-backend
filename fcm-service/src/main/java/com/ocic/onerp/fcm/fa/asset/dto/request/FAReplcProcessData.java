/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessData.java (fcm-service)
 * 설명        : 고정자산 대체자료 신청 데이터 DTO
 * 변경이력    :
 * - 2026.01.13 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.fcm.validator.ISODate;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@Schema(description = "고정자산 대체처리 신청 데이터 DTO")
public class FAReplcProcessData {

  @Schema(description = "InterfaceId", example = "1111")
  @NotNull(message = "interfaceId: 필수 입력 항목입니다.")
  private BigDecimal interfaceId;

  private BigDecimal massId;

  @Schema(description = "자산코드", example = "B1005001111")
  private String fixCode;

  @Schema(description = "자산명", example = "개발 예시용 자산명")
  private String description;

  @Schema(description = "규격", example = "")
  private String fixSpec;

  @Schema(description = "사업장", example = "HO")
  private String orgCode;

  @Schema(description = "내용년수", example = "20")
  private BigDecimal lifeTerm;

  @Schema(description = "취득구분", example = "new_asset")
  private String fixCategory;   // 취득(new_asset), 증감(add_to_asset), 병합(merged_asset)

  private String manufacturerName;

  @Schema(description = "Serial Number", example = "")
  private String serialNumber;

  @Schema(description = "차량번호", example = "")
  private String modelNumber;

  private String bookCode;

  @Schema(description = "등재", example = "Y")
  private String ioChk;

  @Schema(description = "보험여부", example = "")
  private String insuranceChk;

  @Schema(description = "보험금액", example = "0")
  private BigDecimal insuranceAmt;

  private String assetYymm;

  @Schema(description = "취득일자", example = "2025-01-03")
  @ISODate(message = "acquisitionDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  private String acquisitionDate;

  @Schema(description = "원시취득금액", example = "251139895")
  private BigDecimal assetsCost;

  @Schema(description = "자본적지출", example = "0")
  private BigDecimal capitalExpend;

  @Schema(description = "수량", example = "1")
  private BigDecimal invoiceQty;

  @Schema(description = "단위", example = "EA")
  private String assetsUnits;

  @Schema(description = "비고", example = "")
  private String remarks;

  @Schema(description = "자산코드 ID", example = "B1005001111")
  private String fixNumber;

  @Schema(description = "Invoice 계정", example = "1111111")
  private String invoiceAccount;

  @Schema(description = "대체계정", example = "1111111")
  private String expenseAccount;

  @Schema(description = "설비구분", example = "")
  private String location;

  @Schema(description = "자산관리자", example = "")
  private String assignedTo;

  private String mkDeptPayCertf;

  private String mkDatePayCertf;

  private BigDecimal serPayCertf;

  private BigDecimal seqPayCertf;

  @Schema(description = "거래처", example = "111")
  private String custNo;

  @Schema(description = "Po No", example = "1111111")
  private String poNumber;

  @Schema(description = "상태구분", example = "")
  private String postingStatus;

  @Schema(description = "원 발생금액", example = "576000000")
  private BigDecimal payablesCost;

  @Schema(description = "모자산코드", example = "")
  private String parentFixCode;

  @Schema(description = "작업구분", example = "")
  private String splitMergedCode;

  @Schema(description = "Added Asset", example = "")
  private String addToFixCode;

  @Schema(description = "자산종류", example = "MANUAL")
  private String assetType;

  @Schema(description = "년상각액", example = "0")
  private BigDecimal deprnReserve;

  @Schema(description = "상각누계액", example = "0")
  private BigDecimal ytdDeprn;

  @Schema(description = "잔존가액", example = "0")
  private BigDecimal netBookValue;

  @Schema(description = "비망가액", example = "1000")
  private BigDecimal salvageValue;

  private String unitOfMeasure;

  @Schema(description = "병합", example = "1111")
  private String mergedCode;

  @Schema(description = "분할", example = "1111")
  private String splitCode;

  private String groupAssetCode;

  private String inUseFlag;

  private String newUsed;

  private String userId;

  @Schema(description = "상각여부", example = "Y")
  private String deprnFlag;

  @Schema(description = "Parent Chk", example = "")
  private String parentChk;

  @Schema(description = "공정코드", example = "1111111")
  private String cstCde;

  @Schema(description = "작업일자", example = "2025-01-03")
  private String workDate;

  @Schema(description = "Cost Center", example = "111111")
  private String costCenter;

  @Schema(description = "문서번호", example = "")
  private String docNo;

  @Schema(description = "전표 ID.", example = "111111")
  private BigDecimal ackSlipId;

  @Schema(description = "귀속부서코드", example = "122")
  private String assetDeptCd;

  private String tTypeId;

  private String tActionId;

  private String tSourceTypeId;

  private String tSourceId;

  private String tCode;

  private String tSlip;

  @Schema(description = "발생일자", example = "2025-01-03")
  @ISODate(message = "tDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
  private String tDate;

  private String tNo;

  private BigDecimal tSeq;

  @Schema(description = "원천 ID", example = "111111")
  private BigDecimal id;

  @Schema(description = "정산금액", example = "502279790")
  private BigDecimal applyAmt;

  @Schema(description = "원천 지결번호", example = "111-20250103-112")
  private String srcKey;

  private String attribute1;

  private String attribute2;

  private String attribute3;

  private String attribute4;

  private String attribute5;

  private String attribute6;

  private String attribute7;

  private String attribute8;

  private String attribute9;

  private String attribute10;

  @Schema(description = "Project Code", example = "11111")
  private String projectCode;

  @Schema(description = "분류코드", example = "005")
  private String scode;

  private BigDecimal masterId;

  @Schema(description = "자산이력 ID", example = "111111")
  private BigDecimal assetHistId;

  @Schema(description = "공정여부", example = "Y")
  private String costCodeChk;

  @Schema(description = "자산대분류코드", example = "B1")
  private String lcode;

  @Schema(description = "국고보조금여부", example = "N")
  private String governmentSubsidiesYn;

  @Schema(description = "이력Seq", example = "3")
  private BigDecimal histSeq;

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

  @JsonIgnore
  public String getBasicIsoDateStringAcquisitionDate() {
    if (this.acquisitionDate == null) {
      return null;
    }
    return this.acquisitionDate.replaceAll("-", "");
  }

  @JsonIgnore
  public LocalDate getDateTDate() {
    if (this.tDate == null) {
      return null;
    }
    return LocalDate.parse(this.tDate, DateTimeFormatter.ISO_LOCAL_DATE);
  }

  // ------------------------------

}
