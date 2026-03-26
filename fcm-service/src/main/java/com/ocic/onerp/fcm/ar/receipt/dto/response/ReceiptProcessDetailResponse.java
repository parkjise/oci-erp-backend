/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptProcessDetailResponse.java (fcm-service)
 * 설명        : 수금처리 상세 응답 DTO
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.response;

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
@Schema(description = "수금처리 상세 응답 DTO")
public class ReceiptProcessDetailResponse {

    @Schema(description = "체크", example = "0")
    private String chk;

    @Schema(description = "은행코드", example = "004")
    private String bankCd;

    @Schema(description = "은행명", example = "국민은행")
    private String bankNm;

    @Schema(description = "입금계좌번호", example = "123-45-67890")
    private String bankAcct;

    @Schema(description = "입금일자", example = "20250119")
    private String transDate;

    @Schema(description = "입금금액", example = "100000")
    private String inAmt;

    @Schema(description = "지점명", example = "강남지점")
    private String brNm;

    @Schema(description = "적요", example = "입금")
    private String jukyo;

    @Schema(description = "내용", example = "물품대금")
    private String naeyong;

    @Schema(description = "통화", example = "KRW")
    private String acctTonghwa;

    @Schema(description = "계좌명", example = "보통예금")
    private String acctNm;

    @Schema(description = "계좌닉네임", example = "주계좌")
    private String acctNick;

    @Schema(description = "계좌잔액", example = "1000000")
    private String balance;

    @Schema(description = "거래처코드", example = "CUST001")
    private String custno;

    @Schema(description = "거래처명", example = "테스트거래처")
    private String custname;

    @Schema(description = "수금번호", example = "RCPT001")
    private String receiptId;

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

    @Schema(description = "거래번호", example = "")
    private String trNb;

    @Schema(description = "행번호", example = "1")
    private String rowSeq;

    @Schema(description = "수금일자", example = "20250119")
    private String receiptDate;

    @Schema(description = "수금번호", example = "")
    private String receiptNo;

    @Schema(description = "계정코드", example = "")
    private String accCode;

    @Schema(description = "계좌번호", example = "")
    private String accNbr;

    @Schema(description = "거래시간", example = "120000")
    private String trscTm;

    @Schema(description = "거래일자순번", example = "1")
    private String trDateSeq;

    @Schema(description = "제외구분", example = "Y")
    private String exgu;
}
