/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferListResponse.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;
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
@Schema(description = "고정자산 대체자료 이관 목록 응답 DTO")
public class FAReplcDtaTrnsferListResponse implements Comparable<FAReplcDtaTrnsferListResponse> {

  @Schema(description = "이관여부", example = "N")
  private String faInterface;

  @Schema(description = "Type", example = "INV")
  private String type;

  @Schema(description = "고정자산 No.", example = "")
  private String fixNumber;

  @Schema(description = "지결/출고번호", example = "111-20251201-111")
  private String invoiceNo;

  @Schema(description = "구매결의번호", example = "1111111")
  private String kpono;

  @Schema(description = "거래처", example = "111111")
  private String cusCde;

  @Schema(description = "거래처명", example = "(주)개발용예시회사명")
  private String custname;

  @Schema(description = "지결/출고계정", example = "1111111")
  private String invoiceAccount;

  @Schema(description = "계정명", example = "건가_용역비")
  private String accNme;

  @Schema(description = "수량", example = "4")
  private BigDecimal invoiceQty;

  @Schema(description = "단가", example = "3458000")
  private BigDecimal invoicePrice;

  @Schema(description = "금액", example = "13832000")
  private BigDecimal occurAmt;

  @Schema(description = "비고", example = "개발용 비고 예시")
  private String remarks;

  @Schema(description = "단위", example = "EA")
  private String uom;

  @Schema(description = "Interface Id", example = "1111")
  private BigDecimal faInterfaceId;

  // 화면에는 사업장명 매핑하여 보여줌.
  @Schema(description = "사업장코드", example = "HO")
  private String orgId;

  @Schema(description = "SRC ID", example = "11111")
  private BigDecimal id;

  @Schema(description = "Project Code", example = "11111")
  private String projectCode;

  @Schema(description = "Project Name", example = "개발용 예시 지반 공사 프로젝트명")
  private String projectName;

  // 원천키(srcKey)는 아래에 getter로 존재.

  @Schema(description = "Mass Id", example = "1111")
  private BigDecimal massId;

  @Schema(description = "분할여부", example = "")
  private String splitCode;

  @Schema(description = "Asset", example = "Y")
  private String assetYn;

  @Schema(description = "귀속부서코드", example = "111")
  private String assetDeptCd;

  @Schema(description = "고정자산화 진행여부", example = "N")
  private String ioChk;

  // ------------------------------

  @Schema(description = "", example = "OSE")
  private String mkOfficeId;

  @Schema(description = "", example = "111")
  private String mkDeptPayCertf;

  @Schema(description = "", example = "20251201")
  private String mkDatePayCertf;

  @Schema(description = "", example = "")
  private BigDecimal serPayCertf;

  @Schema(description = "", example = "")
  private BigDecimal seqPayCertf;

  @Schema(description = "", example = "")
  private BigDecimal kpoOseq;

  @Schema(description = "", example = "")
  private String tTypeId;

  @Schema(description = "", example = "")
  private String tActionId;

  @Schema(description = "", example = "")
  private String tSourceTypeId;

  @Schema(description = "", example = "")
  private String tSourceId;

  @Schema(description = "", example = "")
  private String tCode;

  @Schema(description = "", example = "")
  private String tSlip;

  @Schema(description = "", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate tDate;

  @Schema(description = "", example = "0000011111")
  private String tNo;

  @Schema(description = "", example = "1")
  private BigDecimal tSeq;

  @Schema(description = "", example = "2025-12-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate glDate;

  @Schema(description = "", example = "111111")
  private String cstCde;

  // ------------------------------
  // ANSI SQL을 만족하기 위해 DB별로 다를 수 있는 문자 조합식 대신 Java에서 조합
  // ------------------------------

  @JsonIgnore
  private String srcKey01;

  @JsonIgnore
  private String srcKey03;

  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate kpoDate;

  public String getInvoiceNo() {
    // AP, CIP
    if (this.invoiceNo != null) {
      return this.invoiceNo;
    }
    // INV
    return this.getSrcKey();
  }

  public String getMkDatePayCertf() {
    // AP, CIP
    if (this.mkDatePayCertf != null) {
      return this.mkDatePayCertf;
    }
    // INV
    if (this.tDate != null) {
      // yyyyMMDD
      return this.tDate.format(DateTimeFormatter.BASIC_ISO_DATE);
    }
    return null;
  }

  @Schema(description = "원천키", example = "111-20251201-111")
  public String getSrcKey() {
    switch (this.type) {
      case "AP", "CIP": {
        String srcFrag01 = "";
        if (this.mkDeptPayCertf != null) {
          srcFrag01 = this.mkDeptPayCertf;
        }
        String srcFrag02 = "";
        if (this.mkDatePayCertf != null) {
          srcFrag02 = this.mkDatePayCertf;
        }
        String srcFrag03 = "";
        if (this.serPayCertf != null) {
          srcFrag03 = String.valueOf(this.serPayCertf);
        }
        return String.format("%s-%s-%s", srcFrag01, srcFrag02, srcFrag03);
      }
      case "INV": {
        String srcFrag01 = "";
        if (this.srcKey01 != null) {
          srcFrag01 = this.srcKey01;
        }
        String srcFrag02 = "";
        if (this.tDate != null) {
          srcFrag02 = this.tDate.format(DateTimeFormatter.BASIC_ISO_DATE);
        }
        String srcFrag03 = "";
        if (this.srcKey03 != null) {
          srcFrag03 = this.srcKey03;
        }
        return String.format("%s-%s-%s", srcFrag01, srcFrag02, srcFrag03);
      }
      default: return null;
    }
  }

  public String getIoChk() {
    if (this.ioChk == null) {
      return "N";
    }
    String result = this.ioChk.trim();
    if (result.isBlank()) {
      result = "N";
    }
    return result;
  }

  @Override
  public int compareTo(FAReplcDtaTrnsferListResponse other) {
    int compareType = this.type.compareTo(other.type);
    if (compareType != 0) {
      return compareType;
    }

    String thisFaInterface = this.getFaInterface();
    if (thisFaInterface == null) {
      thisFaInterface = "N";
    }
    String otherFaInterface = other.getFaInterface();
    if (otherFaInterface == null) {
      otherFaInterface = "N";
    }
    int compareFaInterface = otherFaInterface.compareTo(thisFaInterface);
    if (compareFaInterface != 0) {
      return compareFaInterface;
    }

    BigDecimal thisId = this.getId();
    if (thisId == null) {
      thisId = BigDecimal.ZERO;
    }
    BigDecimal otherId = other.getId();
    if (otherId == null) {
      otherId = BigDecimal.ZERO;
    }
    return thisId.compareTo(otherId);
  }

}
