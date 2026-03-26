/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptProcessSaveRequest.java (fcm-service)
 * 설명        : 수금처리 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.request;

import java.util.List;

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
@Schema(description = "수금처리 저장 요청 DTO")
public class ReceiptProcessSaveRequest {

    @Schema(description = "수금처리 저장 데이터 목록")
    private List<ReceiptProcessSaveItem> data;

    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "수금처리 저장 항목")
    public static class ReceiptProcessSaveItem {
        @Schema(description = "사무소ID")
        private String officeId;
        @Schema(description = "영업사원")
        private String salesMan;
        @Schema(description = "수금부서")
        private String receiptDept;
        @Schema(description = "수금일자")
        private String receiptDate;
        @Schema(description = "은행코드")
        private String bankCode;
        @Schema(description = "계좌번호")
        private String acctNbr;
        @Schema(description = "통화")
        private String curr;
        @Schema(description = "수금금액")
        private String receiptAmt;
        @Schema(description = "적요")
        private String remark;
        @Schema(description = "차변계정코드")
        private String accCodeDr;
        @Schema(description = "대변계정코드")
        private String accCodeCr;
        @Schema(description = "조직ID")
        private String orgId;
        @Schema(description = "시산사업장")
        private String dvs;
        @Schema(description = "속성10")
        private String attribute10;
        @Schema(description = "거래처코드")
        private String custno;
        @Schema(description = "환율유형")
        private String exType;
        @Schema(description = "환율")
        private String exRate;
        @Schema(description = "수금금액(원화)")
        private String receiptAmtKr;
        @Schema(description = "내용")
        private String naeyong;
        @Schema(description = "은행계좌")
        private String bankAcct;
        @Schema(description = "입금일자")
        private String transDate;
        @Schema(description = "거래시간")
        private String trscTm;
        @Schema(description = "거래일자순번")
        private String trDateSeq;
        @Schema(description = "입금금액")
        private String inAmt;
        @Schema(description = "통화")
        private String acctTonghwa;
        @Schema(description = "예외구분")
        private String exgu;
        @Schema(description = "생성자")
        private String createdBy;
        @Schema(description = "생성일자")
        private String creationDate;
        @Schema(description = "최종수정자")
        private String lastUpdatedBy;
        @Schema(description = "최종수정일자")
        private String lastUpdateDate;
        @Schema(description = "프로그램ID")
        private String programId;
        @Schema(description = "터미널ID")
        private String terminalId;
    }
}
