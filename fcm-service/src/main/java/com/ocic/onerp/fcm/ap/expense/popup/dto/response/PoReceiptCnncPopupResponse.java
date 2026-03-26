/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PoReceiptCnncPopupResponse.java (fcm-service)
 * 설명        : PO/입고 연결 팝업 조회 결과 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "PO/입고 연결 팝업 조회 결과 DTO")
public class PoReceiptCnncPopupResponse {
    @Schema(description = "선택")
    private String chk;

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "입고 구분")
    private String inCode;

    @Schema(description = "입고 일자")
    private String inputDate;

    @Schema(description = "입고 번호")
    private String inputNo;

    @Schema(description = "순번")
    private BigDecimal seq;

    @Schema(description = "자재 코드")
    private String matCode;

    @Schema(description = "원본 수량")
    private BigDecimal oriQty;

    @Schema(description = "수량")
    private BigDecimal qty;

    @Schema(description = "단가")
    private BigDecimal price;

    @Schema(description = "금액")
    private BigDecimal amt;

    @Schema(description = "부가세")
    private BigDecimal vat;

    @Schema(description = "총액")
    private BigDecimal amount;

    @Schema(description = "세액")
    private BigDecimal taxAmt;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "거래처 번호")
    private String custNo;

    @Schema(description = "자재 구분")
    private String matGb;

    @Schema(description = "PO 번호")
    private String kpoNo;

    @Schema(description = "PO 순번")
    private BigDecimal kpoSeq;

    @Schema(description = "PO 원순번")
    private String kpoOseq;

    @Schema(description = "비용 코드")
    private String cstCde;

    @Schema(description = "코스트 센터")
    private String costCode;

    @Schema(description = "USD 금액")
    private BigDecimal usdAmt;

    // private String poNo; // Duplicate name with kpoNo loosely? Keeping as is.
    @Schema(description = "PO 번호 (Alias)")
    private String poNo;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "작업일자")
    private String wrkDate;

    @Schema(description = "요청 부서")
    private String rapDept;

    @Schema(description = "계정 코드")
    private String accCode;

    @Schema(description = "계정 명")
    private String accName;

    @Schema(description = "자재 명")
    private String matName;

    @Schema(description = "규격")
    private String matSpec1;

    @Schema(description = "단위")
    private String matUnit;

    @Schema(description = "거래처 명")
    private String custName;

    @Schema(description = "사업자 번호")
    private String regtNo;

    @Schema(description = "프로젝트 명")
    private String pname;

    @Schema(description = "Lot 번호")
    private String lotNo;

    @Schema(description = "지출 부서")
    private String mkDeptPayCertf;

    @Schema(description = "지출 일자")
    private String mkDatePayCertf;

    @Schema(description = "지출 일련번호")
    private String serPayCertf;

    @Schema(description = "원화 단가")
    private BigDecimal origPrice;

    @Schema(description = "원화 금액")
    private BigDecimal origAmt;

    @Schema(description = "자재 명 (Alias)")
    private String matNme;

    @Schema(description = "부서")
    private String dept;

    @Schema(description = "부서명")
    private String deptName;

    @Schema(description = "입고 헤더 ID")
    private String inputSheetHId;

    @Schema(description = "발주 헤더 ID")
    private String purkpoHId;

    @Schema(description = "구분 (DVS)")
    private String dvs;

    @Schema(description = "프로젝트 코드")
    private String projectCode;

    @Schema(description = "B/L 번호")
    private String blNo;

    @Schema(description = "입고 상세 ID")
    private String inputSheetDId;

    @Schema(description = "발주 상세 ID")
    private String purkpoDId;

    @Schema(description = "부가세 유형")
    private String vatType;

    @Schema(description = "증빙 유형")
    private String expEvidence;

    @Schema(description = "발주 명")
    private String kpoName;

    @Schema(description = "지급 조건")
    private String payTerms;

    @Schema(description = "선적 번호")
    private String loadShipNo;

    @Schema(description = "출고 번호")
    private String releaseNo;

    @Schema(description = "입고 조직 ID")
    private String inOrgId;

    @Schema(description = "입고 조직 명")
    private String inOrgName;

    @Schema(description = "환율")
    private BigDecimal exchgRate;

    @Schema(description = "선적 상세 ID")
    private String loadShipDId;

    @Schema(description = "실수량")
    private BigDecimal realQty;

    @Schema(description = "가용 금액")
    private BigDecimal ableAmt;

    @Schema(description = "매칭 옵션")
    private String matchOption;
}
