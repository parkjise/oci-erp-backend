/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptAtmcApplyDetailResponse.java (fcm-service)
 * 설명        : 수금 자동Apply 상세 응답 DTO
 * 변경이력    :
 * - 2026.01.20 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "수금 자동Apply 상세 응답 DTO")
public class ReceiptAtmcApplyDetailResponse {

    @Schema(description = "수금ID", example = "10001")
    private String receiptId;

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

    @Schema(description = "조직ID", example = "ORG001")
    private String orgId;

    @Schema(description = "수금번호", example = "RC202501200001")
    private String receiptNo;

    @Schema(description = "영업사원", example = "SALES_MAN")
    private String salesMan;

    @Schema(description = "작성부서", example = "DEPT001")
    private String receiptDept;

    @Schema(description = "작성부서명", example = "회계팀")
    private String receiptDeptNme;

    @Schema(description = "수금일자", example = "20250120")
    private String receiptDate;

    @Schema(description = "회계일자", example = "20250120")
    private String glDate;

    @Schema(description = "거래처코드", example = "CUST001")
    private String custNo;

    @Schema(description = "거래처명", example = "테스트거래처")
    private String custName;

    @Schema(description = "수금타입", example = "CASH")
    private String receiptType;

    @Schema(description = "은행코드", example = "004")
    private String bankCode;

    @Schema(description = "은행명", example = "국민은행")
    private String bankName;

    @Schema(description = "계좌번호", example = "123-456-7890")
    private String acctNbr;

    @Schema(description = "어음번호", example = "NOTE1234")
    private String noteNbr;

    @Schema(description = "통화", example = "KRW")
    private String curr;

    @Schema(description = "환율구분", example = "USD")
    private String exType;

    @Schema(description = "환율", example = "1300.50")
    private BigDecimal exRate;

    @Schema(description = "수금액(발생)", example = "100000")
    private BigDecimal receiptAmt;

    @Schema(description = "수금액(원화)", example = "130050000")
    private BigDecimal receiptAmtKr;

    @Schema(description = "선수금액", example = "0")
    private BigDecimal onAcctAmt;

    @Schema(description = "선수금액(원화)", example = "0")
    private BigDecimal onAcctKr;

    @Schema(description = "비고", example = "비고내용")
    private String remark;

    @Schema(description = "전표헤더ID", example = "SLIP001")
    private String accSlpId;

    @Schema(description = "전표번호", example = "GL-20250120-0001")
    private String glSlipNo;

    @Schema(description = "예외대상", example = "N")
    private String exptnTgt;

    @Schema(description = "사용자ID", example = "admin")
    private String userId;

    @Schema(description = "작업일자", example = "20250120")
    private String wrkDate;

    @Schema(description = "기타유형", example = "M")
    private String miscType;

    @Schema(description = "차변계정코드", example = "111001")
    private String accCodeDr;

    @Schema(description = "차변계정명", example = "현금")
    private String accNmeDr;

    @Schema(description = "대변계정코드", example = "211001")
    private String accCodeCr;

    @Schema(description = "대변계정명", example = "외상매출금")
    private String accNmeCr;

    @Schema(description = "사업부", example = "DVS001")
    private String dvs;

    @Schema(description = "속성1", example = "")
    private String attribute1;

    @Schema(description = "속성2", example = "")
    private String attribute2;

    @Schema(description = "속성3", example = "")
    private String attribute3;

    @Schema(description = "속성4", example = "")
    private String attribute4;

    @Schema(description = "속성5", example = "")
    private String attribute5;

    @Schema(description = "속성6", example = "")
    private String attribute6;

    @Schema(description = "속성7", example = "")
    private String attribute7;

    @Schema(description = "속성8", example = "")
    private String attribute8;

    @Schema(description = "속성9", example = "")
    private String attribute9;

    @Schema(description = "속성10", example = "")
    private String attribute10;

    @Schema(description = "받을어음ID", example = "NOTE_RCV_001")
    private String noteReceivableId;

    @Schema(description = "작성자", example = "홍길동")
    private String maker;

    @Schema(description = "전체미정산여부", example = "N")
    private String allUnapplyYn;

    @Schema(description = "선수금미정산여부", example = "N")
    private String onAcctUnapplyYn;

    @Schema(description = "전표미생성여부", example = "N")
    private String uncreatedSlipYn;

    @Schema(description = "받을어음번호", example = "NOTE1234")
    private String noteReceivableNumber;

    @Schema(description = "어음종류", example = "KIND1")
    private String noteKind;

    @Schema(description = "자타구분", example = "OWN")
    private String noteDrawType;

    @Schema(description = "지역구분", example = "LOCAL")
    private String noteRegionType;

    @Schema(description = "발행일", example = "20250101")
    private String issueDate;

    @Schema(description = "만기일", example = "20250301")
    private String matureDate;

    @Schema(description = "금액(외화)", example = "1000")
    private BigDecimal amountF;

    @Schema(description = "신용도", example = "A")
    private String noteCredit;

    @Schema(description = "발행은행", example = "BANK001")
    private String drawingBank;

    @Schema(description = "발행은행명", example = "신한은행")
    private String drawingBankName;

    @Schema(description = "발행인", example = "ISSUER")
    private String drawer;

    @Schema(description = "배서인", example = "ENDORSER")
    private String endorser;

    @Schema(description = "확정여부", example = "Y")
    private String confirmFlag;

    @Schema(description = "어음상태", example = "ACTIVE")
    private String noteReceivableStatus;

    @Schema(description = "요청상태", example = "REQ")
    private String reqStatus;

    @Schema(description = "수신상태", example = "REC")
    private String recStatus;

    @Schema(description = "외화포맷", example = "")
    private String eCurrFormat;

    @Schema(description = "외화소수점", example = "2")
    private String eCurrDeci;

    @Schema(description = "기준통화", example = "KRW")
    private String gCurr;

    @Schema(description = "기준통화소수점", example = "0")
    private String gCurrDeci;

    @Schema(description = "기준통화포맷", example = "")
    private String gCurrFormat;
}
