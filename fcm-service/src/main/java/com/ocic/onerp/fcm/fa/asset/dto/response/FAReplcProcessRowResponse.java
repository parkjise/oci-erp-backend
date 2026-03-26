/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessRowResponse.java (fcm-service)
 * 설명        : 고정자산 대체처리 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.14 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@EqualsAndHashCode(of = {"interfaceId"}, callSuper = false)
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "고정자산 대체처리 목록 응답 DTO")
public class FAReplcProcessRowResponse implements Comparable<FAReplcProcessRowResponse> {

  @Schema(description = "법인ID", example = "OSE")
  private String officeId;

  @Schema(description = "취득구분", example = "new_asset")
  private String fixCategory;   // 취득(new_asset), 증감(add_to_asset), 병합(merged_asset),

  @Schema(description = "등재", example = "Y")
  private String ioChk;

  @Schema(description = "병합", example = "1111")
  private String mergedCode;

  @Schema(description = "분할", example = "1111")
  private String splitCode;

  @Schema(description = "전표번호", example = "MSD-20250121-11")
  private String journalNo;

  @Schema(description = "분류코드", example = "005")
  private String scode;

  @Schema(description = "분류코드명", example = "건물 005 제조20")
  private String scodeName;

  @Schema(description = "자산코드", example = "B1005001111")
  private String fixCode;

  @Schema(description = "자산명", example = "개발 예시용 자산명")
  private String description;

  @Schema(description = "취득일자", example = "2025-01-03")
  private String acquisitionDate;

  @Schema(description = "상각여부", example = "Y")
  private String deprnFlag;

  @Schema(description = "원시취득금액", example = "251139895")
  private BigDecimal assetsCost;

  @Schema(description = "원 발생금액", example = "576000000")
  private BigDecimal payablesCost;

  @Schema(description = "단위", example = "EA")
  private String assetsUnits;

  @Schema(description = "수량", example = "1")
  private BigDecimal invoiceQty;

  @Schema(description = "귀속부서코드", example = "122")
  private String assetDeptCd;

  @Schema(description = "귀속부서명", example = "발전기술팀")
  private String pssnDeptTxt;

  @Schema(description = "공정여부", example = "Y")
  private String costCodeChk;

  @Schema(description = "공정코드", example = "1111111")
  private String cstCde;

  @Schema(description = "공정명", example = "제조공통공정")
  private String costCodeName;

  @Schema(description = "Project Code", example = "11111")
  private String projectCode;

  @Schema(description = "Project Name", example = "개발용 예시 프로젝트명")
  private String projectName;

  @Schema(description = "Po No", example = "1111111")
  private String poNumber;

  @Schema(description = "차량번호", example = "")
  private String modelNumber;

  @Schema(description = "Invoice 계정", example = "1111111")
  private String invoiceAccount;

  @Schema(description = "Invoice 계정명", example = "건가_외주공사비")
  private String invoiceAccountNme;

  @Schema(description = "자산코드 ID", example = "B1005001111")
  private String fixNumber;

  @Schema(description = "자산이력 ID", example = "111111")
  private BigDecimal assetHistId;

  @Schema(description = "이력Seq", example = "3")
  private BigDecimal histSeq;

  @Schema(description = "Interface Id", example = "1111")
  private BigDecimal interfaceId;

  @Schema(description = "전표 ID.", example = "111111")
  private BigDecimal ackSlipId;

  @Schema(description = "Post Yn", example = "Y")
  private String postYn;

  @Schema(description = "발생일자", example = "2025-01-03")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate tDate;

  @Schema(description = "작업일자", example = "2025-01-03")
  private String workDate;

  @Schema(description = "내용년수", example = "20")
  private BigDecimal lifeTerm;

  @Schema(description = "거래처명", example = "개발용 예시 회사명")
  private String custName;

  @Schema(description = "거래처", example = "111")
  private String custNo;

  @Schema(description = "대체계정", example = "1111111")
  private String expenseAccount;

  @Schema(description = "대체계정명", example = "개발용 예시 대체계정명")
  private String expenseAccountNme;

  @Schema(description = "원천 ID", example = "111111")
  private BigDecimal id;

  @Schema(description = "원천 지결번호", example = "111-20250103-112")
  private String srcKey;

  @Schema(description = "비고", example = "")
  private String remarks;

  @Schema(description = "상태구분", example = "")
  private String postingStatus;

  @Schema(description = "보험여부", example = "")
  private String insuranceChk;

  @Schema(description = "Serial Number", example = "")
  private String serialNumber;

  @Schema(description = "자본적지출", example = "0")
  private BigDecimal capitalExpend;

  @Schema(description = "규격", example = "")
  private String fixSpec;

  @Schema(description = "보험금액", example = "0")
  private BigDecimal insuranceAmt;

  @Schema(description = "정산금액", example = "502279790")
  private BigDecimal applyAmt;

  @Schema(description = "작업구분", example = "")
  private String splitMergedCode;

  @Schema(description = "자산관리자", example = "")
  private String assignedTo;

  @Schema(description = "Added Asset", example = "")
  private String addToFixCode;

  @Schema(description = "Post Date", example = "2025-06-09")
  private String postedDate;

  @Schema(description = "Post By", example = "ADMIN")
  private String postUser;

  @Schema(description = "Cost Center", example = "111111")
  private String costCenter;

  @Schema(description = "문서번호", example = "")
  private String docNo;

  @Schema(description = "모자산코드", example = "")
  private String parentFixCode;

  @Schema(description = "잔존가액", example = "0")
  private BigDecimal netBookValue;

  @Schema(description = "비망가액", example = "1000")
  private BigDecimal salvageValue;

  @Schema(description = "Parent Chk", example = "")
  private String parentChk;

  @Schema(description = "자산종류", example = "MANUAL")
  private String assetType;

  @Schema(description = "자산대분류코드", example = "B1")
  private String lcode;

  @Schema(description = "국고보조금여부", example = "N")
  private String governmentSubsidiesYn;

  @Schema(description = "설비구분", example = "")
  private String location;

  // 화면에는 사업장명 보여줌
  @Schema(description = "사업장", example = "HO")
  private String orgCode;

  @Schema(description = "상각누계액", example = "0")
  private BigDecimal ytdDeprn;

  @Schema(description = "년상각액", example = "0")
  private BigDecimal deprnReserve;

  // ------------------------------

  // 세부분류의 계정 코드
  private String fixAccCode;

  // 해당 자산으로 작업이 있었다면 그 중 가장 높은 이력번호(횟수)
  private BigDecimal assetHistSeq;

  // 필터 조건에 부합하는 항목인지(Y), 병합 코드가 동일해서 함께 제공되는 항목인지(N) 여부
  private String targetYn;

  // fixCode 항목으로 ASSET_MASTER 가 존재한다면 해당 id 가 들어오고, 존재하지 않으면 null.
  private BigDecimal masterId;

  // ------------------------------

  @JsonIgnore
  private BigDecimal massId;

  @JsonIgnore
  private String manufacturerName;

  @JsonIgnore
  private String bookCode;

  @JsonIgnore
  private String assetYymm;

  @JsonIgnore
  private String mkDeptPayCertf;

  @JsonIgnore
  private String mkDatePayCertf;

  @JsonIgnore
  private BigDecimal serPayCertf;

  @JsonIgnore
  private BigDecimal seqPayCertf;

  @JsonIgnore
  private String unitOfMeasure;

  @JsonIgnore
  private String groupAssetCode;

  @JsonIgnore
  private String inUseFlag;

  @JsonIgnore
  private String newUsed;

  @JsonIgnore
  private String userId;

  @JsonIgnore
  private LocalDate glDate;

  @JsonIgnore
  private String tTypeId;

  @JsonIgnore
  private String tActionId;

  @JsonIgnore
  private String tSourceTypeId;

  @JsonIgnore
  private String tSourceId;

  @JsonIgnore
  private String tCode;

  @JsonIgnore
  private String tSlip;

  @JsonIgnore
  private String tNo;

  @JsonIgnore
  private BigDecimal tSeq;

  // ------------------------------

  public String getAcquisitionDate() {
    return this.getIsoDateStringFromBasicIsoDateString(this.acquisitionDate);
  }

  public String getPostedDate() {
    return this.getIsoDateStringFromBasicIsoDateString(this.postedDate);
  }

  public String getWorkDate() {
    return this.getIsoDateStringFromBasicIsoDateString(this.workDate);
  }

  @Schema(description = "전표구분", example = "AP")
  public String getInvoiceGb() {
    if (this.serPayCertf == null || this.serPayCertf.compareTo(BigDecimal.ZERO) == 0) {
      return "Inventory";
    } else {
      return "AP";
    }
  }

  @Schema(description = "입출고일자", example = "2025-01-03")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getIssueDate() {
    if (this.serPayCertf == null || this.serPayCertf.compareTo(BigDecimal.ZERO) == 0) {
      return this.tDate;
    } else {
      return this.glDate;
    }
  }

  @Schema(description = "원천타입", example = "지결(CIP)")
  public String getAssetTypeName() {
    if (this.assetType == null) {
      return "Manual";
    }
    return switch (this.assetType) {
      case "AP" -> "지결(FA)";
      case "CIP" -> "지결(CIP)";
      case "INV" -> "재고자산";
      default -> "Manual";
    };
  }

  @JsonIgnore
  public String getApInvNo() {
    String fragment01 = "";
    if (this.mkDeptPayCertf != null) {
      fragment01 = this.mkDeptPayCertf;
    }
    String fragment02 = "";
    if (this.mkDatePayCertf != null) {
      fragment02 = this.mkDatePayCertf;
    }
    String fragment03 = "";
    if (this.serPayCertf != null) {
      fragment03 = this.serPayCertf.toPlainString();
    }
    return String.format("%s-%s-%s", fragment01, fragment02, fragment03);
  }

  // ------------------------------

  private String getIsoDateStringFromBasicIsoDateString(String basicIsoDateString) {
    if (basicIsoDateString == null) {
      return null;
    }
    if (basicIsoDateString.length() != 8) {
      return basicIsoDateString;
    }
    return String.format(
        "%s-%s-%s",
        basicIsoDateString.substring(0, 4),
        basicIsoDateString.substring(4, 6),
        basicIsoDateString.substring(6, 8)
    );
  }

  @Override
  public int compareTo(FAReplcProcessRowResponse other) {
    {
      if (this.mergedCode == null && other.mergedCode == null) {
        // 다음 정렬 기준으로 넘어감.
      } else if (this.mergedCode != null && other.mergedCode != null) {
        int compareResult = this.mergedCode.compareTo(other.mergedCode);
        if (compareResult != 0) {
          return compareResult;
        }
      } else if (this.mergedCode != null) {
        return -1;
      } else {
        return 1;
      }
    }
    {
      if (this.projectCode == null && other.projectCode == null) {
        // 다음 정렬 기준으로 넘어감.
      } else if (this.projectCode != null && other.projectCode != null) {
        int compareResult = this.projectCode.compareTo(other.projectCode);
        if (compareResult != 0) {
          return compareResult;
        }
      } else if (this.projectCode != null) {
        return -1;
      } else {
        return 1;
      }
    }
    {
      if (this.splitCode == null && other.splitCode == null) {
        // 다음 정렬 기준으로 넘어감.
      } else if (this.splitCode != null && other.splitCode != null) {
        int compareResult = this.splitCode.compareTo(other.splitCode);
        if (compareResult != 0) {
          return compareResult;
        }
      } else if (this.splitCode != null) {
        return -1;
      } else {
        return 1;
      }
    }
    {
      if (this.scode == null && other.scode == null) {
        // 다음 정렬 기준으로 넘어감.
      } else if (this.scode != null && other.scode != null) {
        int compareResult = this.scode.compareTo(other.scode);
        if (compareResult != 0) {
          return compareResult;
        }
      } else if (this.scode != null) {
        return -1;
      } else {
        return 1;
      }
    }
    {
      if (this.fixCode == null && other.fixCode == null) {
        // 다음 정렬 기준으로 넘어감.
      } else if (this.fixCode != null && other.fixCode != null) {
        int compareResult = this.fixCode.compareTo(other.fixCode);
        if (compareResult != 0) {
          return compareResult;
        }
      } else if (this.fixCode != null) {
        return -1;
      } else {
        return 1;
      }
    }
    return 0;
  }
}
