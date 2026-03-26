/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceListResponse.java (fcm-service)
 * 설명        : 법인카드 연동 상세 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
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
@Schema(description = "법인카드 연동 상세 목록 응답 DTO")
public class CorpCardInterfaceListResponse {

  private static final DateTimeFormatter BASIC_ISO_TIME_FORMATTER = DateTimeFormatter.ofPattern("HHmmss");
  private static final DateTimeFormatter BASIC_ISO_DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");

  @Schema(description = "ID", example = "1111")
  private BigDecimal accrdApvId;

  @Schema(description = "카드사", example = "")
  private String cardComName;

  @JsonIgnore
  private String cardNbr;
  @Schema(description = "카드번호", example = "")
  public String getCardNbrMask() {
    if (this.cardNbr == null) {
      return null;
    }
    String firstSegment = (this.cardNbr.length() <= 10) ? this.cardNbr : this.cardNbr.substring(0, 10);
    if (this.cardNbr.length() > 14) {
      return String.format(
          "%s****%s",
          firstSegment,
          this.cardNbr.substring(14)
      );
    } else {
      return String.format("%s****", firstSegment);
    }
  }

  @JsonIgnore
  private String basicIsoDateStringApproveDate;
  @Schema(description = "사용일자", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getApproveDate() {
    if (this.basicIsoDateStringApproveDate == null) {
      return null;
    }
    return LocalDate.parse(this.basicIsoDateStringApproveDate, DateTimeFormatter.BASIC_ISO_DATE);
  }

  @JsonIgnore
  private String basicIsoTimeStringApproveTime;
  @Schema(description = "사용시각", example = "15:32:41")
  @JsonFormat(pattern = "HH:mm:ss")
  public LocalTime getApproveTime() {
    if (this.basicIsoTimeStringApproveTime == null) {
      return null;
    }
    return LocalTime.parse(this.basicIsoTimeStringApproveTime, BASIC_ISO_TIME_FORMATTER);
  }

  @Schema(description = "사용일시", example = "2025-12-01 15:32")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
  public LocalDateTime getApproveDateTime() {
    LocalDate date = this.getApproveDate();
    LocalTime time = this.getApproveTime();
    if (date == null || time == null) {
      return null;
    }
    return LocalDateTime.of(date, time);
  }

  @Schema(description = "사용처", example = "")
  private String merchantStoreName;

  @Schema(description = "승인금액", example = "10000")
  private BigDecimal approveAmount;

  @Schema(description = "적요", example = "")
  private String remark;

  @Schema(description = "사용자사번", example = "ADMIN")
  private String useEmployeeId;

  @Schema(description = "사용자", example = "관리자")
  private String useEmployeeName;

  @Schema(description = "전자결재 상태", example = "")
  private String appStatusName;

  @Schema(description = "지결번호", example = "")
  private String payNo;

  @Schema(description = "카드별칭", example = "")
  private String mbrName;

  @Schema(description = "영수증공유자", example = "")
  private String shareUser;

  @Schema(description = "카드소지자", example = "")
  private String depositerId;

  @Schema(description = "카드소지자명", example = "")
  private String depositer;

  @Schema(description = "사업자유형", example = "")
  private String closedInformation;

  @Schema(description = "매출종류", example = "")
  private String saleKind;

  @Schema(description = "국내외구분", example = "")
  private String dmstExcpCode;

  @JsonIgnore
  private String basicIsoDateStringCancelDate;
  @Schema(description = "취소일자", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getCancelDate() {
    if (this.basicIsoDateStringCancelDate == null) {
      return null;
    }
    return LocalDate.parse(this.basicIsoDateStringCancelDate, DateTimeFormatter.BASIC_ISO_DATE);
  }

  @JsonIgnore
  private String basicIsoDateStringRegisterDate;
  @Schema(description = "접수일자", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getRegisterDate() {
    if (this.basicIsoDateStringRegisterDate == null) {
      return null;
    }
    return LocalDate.parse(this.basicIsoDateStringRegisterDate, DateTimeFormatter.BASIC_ISO_DATE);
  }

  // 10글자??
  @Schema(description = "결제예정일", example = "")
  private String settleScheduleDate;

  @Schema(description = "통화코드", example = "KRW")
  private String currCode;

  @Schema(description = "원화환산금액", example = "0")
  private BigDecimal accountedAmount;

  @Schema(description = "공급가액", example = "90910")
  private BigDecimal spplyAmount;

  @Schema(description = "봉사료", example = "0")
  private BigDecimal serviceFee;

  @Schema(description = "부가세", example = "9090")
  private BigDecimal vatAmount;

  @Schema(description = "외화거래국가명", example = "")
  private String foreignCountryName;

  @Schema(description = "외화거래환율", example = "")
  private BigDecimal foreignExchangeRate;

  @Schema(description = "외화승인금액", example = "")
  private BigDecimal foreignApproveAmount;

  @Schema(description = "DOC_ID", example = "11111")
  private BigDecimal docId;

  // ------------------------------

  @Schema(description = "가맹점업종", example = "일반음식점")
  private String merchantStoreIndustry;

  @Schema(description = "가맹점전화번호", example = "")
  private String merchantStoreTelNo;

  @Schema(description = "가맹점사업자번호", example = "")
  private String merchantStoreBizNo;

  @Schema(description = "가맹점주소1", example = "")
  private String merchantStoreAddr1;

  @Schema(description = "승인번호", example = "11111111")
  private String approveNo;

  @Schema(description = "용도", example = "제조_복리후생비(노무관리비)")
  private String accName;

  @Schema(description = "불공제여부", example = "N")
  private String nonDeducYn;

  @Schema(description = "불공제사유", example = "")
  private String nonDeducReason;

  // ------------------------------

  @Schema(description = "보관함구분 (Y: 법인카드영수증, C: 취소사용분, P: 개인사용분)", example = "Y")
  private String receiptMoveGu;

  @Schema(description = "전자결재 상태코드", example = "3")
  private String cdStatus;

  @Schema(description = "결재문서 제목", example = "")
  private String description;

  @Schema(description = "계정", example = "11111111")
  private String accCode;

  @Schema(description = "귀속부서", example = "111")
  private String pssnDept;

  @Schema(description = "귀속부서명", example = "")
  private String pssnDeptName;

  @Schema(description = "프로젝트", example = "111111")
  private String projectCode;

  @Schema(description = "프로젝트명", example = "")
  private String projectName;

  @Schema(description = "접대비 증빙", example = "")
  private String entertainEvidence;

  @Schema(description = "공정코드", example = "")
  private String costCode;

  @Schema(description = "공정코드명", example = "")
  private String costCodeName;

  @Schema(description = "사업장", example = "HO")
  private String orgId;

  @Schema(description = "참여자", example = "")
  private String participant;

  @Schema(description = "사유", example = "")
  private String reason;

  @Schema(description = "차량번호", example = "")
  private String carNo;

  @Schema(description = "차량명", example = "")
  private String carNm;

  private String itemGroup;

  private String itemGroupNme;

  private BigDecimal accrdApvLineId;

  // 103000 고정 (법인카드)
  private String evidence;

  // 법인카드 고정
  private String evidenceName;

  // 사용금액
  private BigDecimal useAmount;

  private BigDecimal seq;

  private String officeId;

  private String businessType;

  private String mkDatePayCertf;

  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getDateMkDatePayCertf() {
    if (this.mkDatePayCertf == null) {
      return null;
    }
    return LocalDate.parse(this.mkDatePayCertf, DateTimeFormatter.BASIC_ISO_DATE);
  }

  private String status;

  private String receiptDivYn;

  // ------------------------------
  // 증빙 계정 속성
  // ------------------------------

  private String remarkYn;

  private String reasonYn;

  private String payEvidenceYn;

  private String epssnDeptYn;

  private String projectYn;

  private String orgYn;

  private String costCodeYn;

  private String itemGroupYn;

  private String userYn;

  private String attendeeYn;

  private String treatYn;

  private String nonDeductionYn;

  private String carnoYn;

  private String enabledFlag;

  // ------------------------------

  @JsonIgnore
  private String bankCode;
  @JsonIgnore
  private String cardNo;
  @JsonIgnore
  private String cardKindName;
  @JsonIgnore
  private String memberCorpName;
  @JsonIgnore
  private String installmentTerm;
  @JsonIgnore
  private String buyYn;
  @JsonIgnore
  private String deptName;
  @JsonIgnore
  private String bankName;
  @JsonIgnore
  private String cardNoFormat;
  @JsonIgnore
  private String merchantStoreNo;
  @JsonIgnore
  private String merchantStoreBusiness;
  @JsonIgnore
  private String merchantStoreIndustryCode;
  @JsonIgnore
  private String merchantStoreRepName;
  @JsonIgnore
  private String merchantStoreZipcode;
  @JsonIgnore
  private String merchantStoreAddr2;
  @JsonIgnore
  private String useUsageCode;
  @JsonIgnore
  private String userMemo;
  @JsonIgnore
  private String registerId;
  @JsonIgnore
  private String basicIsoDateTimeStringRegisterDatetime;
  @JsonIgnore
//  @JsonFormat(pattern = "yyyy-MM-dd HH:mm")
  public LocalTime getRegisterDatetime() {
    if (this.basicIsoDateTimeStringRegisterDatetime == null) {
      return null;
    }
    return LocalTime.parse(this.basicIsoDateTimeStringRegisterDatetime, BASIC_ISO_DATE_TIME_FORMATTER);
  }
  @JsonIgnore
  private String corrId;
  @JsonIgnore
  private String corcDttm;
  @JsonIgnore
  private String basicIsoDateStringClosedInformationUpdatedDate;
  @JsonIgnore
//  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalTime getClosedInformationUpdatedDate() {
    if (this.basicIsoDateStringClosedInformationUpdatedDate == null) {
      return null;
    }
    return LocalTime.parse(this.basicIsoDateStringClosedInformationUpdatedDate, DateTimeFormatter.BASIC_ISO_DATE);
  }
  @JsonIgnore
  private String foreignCountryEngCode;
  @JsonIgnore
  private String foreignCountryCode;
  @JsonIgnore
  private BigDecimal eatKey;
  @JsonIgnore
  private String createdBy;
  @JsonIgnore
  private LocalDate creationDate;
  @JsonIgnore
  private String lastUpdatedBy;
  @JsonIgnore
  private LocalDate lastUpdateDate;
  @JsonIgnore
  private String programId;
  @JsonIgnore
  private String terminalId;
  @JsonIgnore
  private String custNo;
  @JsonIgnore
  private String custNm;
  @JsonIgnore
  private String receiptKind;
  @JsonIgnore
  private String receiptKindNm;
  @JsonIgnore
  private BigDecimal oriSpplyAmount;
  @JsonIgnore
  private BigDecimal oriVatAmount;
  @JsonIgnore
  private String reqPer;
  @JsonIgnore
  private String cardCo;
  @JsonIgnore
  private String cardCoNm;
  @JsonIgnore
  private String useYn;
  @JsonIgnore
  private String empCd;
  @JsonIgnore
  private String userNm;
  @JsonIgnore
  private String deptCd;
  @JsonIgnore
  private String deptNm;
  @JsonIgnore
  private String entertainYn;

}
