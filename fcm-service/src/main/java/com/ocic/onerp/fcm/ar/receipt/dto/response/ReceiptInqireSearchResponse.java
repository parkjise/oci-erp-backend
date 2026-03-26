package com.ocic.onerp.fcm.ar.receipt.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "수금내역 조회 응답 DTO")

public class ReceiptInqireSearchResponse {
    @Schema(description = "수금ID")
    private BigDecimal receiptId;

    @Schema(description = "회사코드")
    private String officeId;

    @Schema(description = "사업장ID")
    private String orgId;

    @Schema(description = "수금번호")
    private String receiptNo;

    @Schema(description = "영업사원")
    private String salesman;

    @Schema(description = "수금부서")
    private String receiptDept;

    @Schema(description = "수금부서명")
    private String receiptDeptNme;

    @Schema(description = "수금일자")
    private String receiptDate;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "거래처코드")
    private String custno;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "수금타입")
    private String receiptType;

    @Schema(description = "은행코드")
    private String bnkCde;

    @Schema(description = "은행명")
    private String bnkNme;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "어음번호")
    private String noteNbr;

    @Schema(description = "화폐")
    private String curr;

    @Schema(description = "환율타입")
    private String exType;

    @Schema(description = "환율")
    private String exRate;

    @Schema(description = "수금금액")
    private BigDecimal receiptAmt;

    @Schema(description = "수금금액(환산)")
    private BigDecimal receiptAmtKr;

    @Schema(description = "선수금액")
    private BigDecimal onacctAmt;

    @Schema(description = "선수금액(환산)")
    private BigDecimal onacctAmtKr;

    @Schema(description = "적요")
    private String remark;

    @Schema(description = "회계전표ID")
    private String accSlpId;

    @Schema(description = "회계전표번호")
    private String glSlipNo;

    @Schema(description = "전기여부")
    private String exptnTgt;

    @Schema(description = "작성일자")
    private String wrkDate;

    @Schema(description = "MISC Type머임")
    private String miscType;

    @Schema(description = "차변계정코드")
    private String acctCodeDr;

    @Schema(description = "차변계정명")
    private String acctNmeDr;

    @Schema(description = "대변계정코드")
    private String acctCodeCr;

    @Schema(description = "대변계정명")
    private String acctNmeCr;

    @Schema(description = "사업부")
    private String dvs;

    @Schema(description = "Attribute1")
    private String attribute1;

    @Schema(description = "Attribute2")
    private String attribute2;

    @Schema(description = "Attribute3")
    private String attribute3;

    @Schema(description = "Attribute4")
    private String attribute4;

    @Schema(description = "Attribute5")
    private String attribute5;

    @Schema(description = "Attribute6")
    private String attribute6;

    @Schema(description = "Attribute7")
    private String attribute7;

    @Schema(description = "Attribute8")
    private String attribute8;

    @Schema(description = "Attribute9")
    private String attribute9;

    @Schema(description = "Attribute10")
    private String attribute10;

    @Schema(description = "받을어음ID")
    private String noteReceivableId;

    @Schema(description = "사용자ID")
    private String userId;

    @Schema(description = "작성자")
    private String maker;

    @Schema(description = "정산여부")
    private String unapplyYn;

    @Schema(description = "선수금정산여부")
    private String onacctUnapplyYn;

    @Schema(description = "전표생성여부")
    private String uncreateSlipYn;

    @Schema(description = "받을어음번호")
    private String noteReceivableNumber;

    @Schema(description = "받을어음종류")
    private String noteKind;

    @Schema(description = "자타구분")
    private String noteDrawType;

    @Schema(description = "추심여부")
    private String noteRegionType;

    @Schema(description = "어음발행일자")
    private String issueDate;

    @Schema(description = "어음만기일자")
    private String matureDate;

    @Schema(description = "어음금액")
    private String amountF;

    @Schema(description = "신용도")
    private String noteCredit;

    @Schema(description = "발행은행")
    private String drawingBank;

    @Schema(description = "발행은행명")
    private String drawingBankName;

    @Schema(description = "발행인")
    private String drawer;

    @Schema(description = "배서인")
    private String endorser;

    @Schema(description = "어음확정여부")
    private String confirmFlag;

    @Schema(description = "받을어음상태")
    private String noteReceivableStatus;

    @Schema(description = "REQ_Status")
    private String reqStatus;

    @Schema(description = "REC_Status")
    private String recStatus;

    @Schema(description = "화폐포맷")
    private String eCurrFormat;

    @Schema(description = "화폐DECI")
    private String eCurrDeci;

    @Schema(description = "sel_chk?")
    private String selChk;

    @Schema(description = "전자결재 상태")
    private String appStatusName;

    @Schema(description = "전자결재 문서ID")
    private String docId;

    @Schema(description = "첨부파일Key")
    private String eatKey;

    @Schema(description = "품목군명")
    private String grpName;
}
