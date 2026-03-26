/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistHeaderRequest.java (fcm-service)
 * 설명        : 수금 등록 헤더 요청 DTO
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.request;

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
@Schema(description = "수금 등록 저장(헤더) 요청 DTO")
public class ReceiptRegistHeaderRequest {

    @Schema(description = "수금 ID")
    private Long receiptId;

    @Schema(description = "사무소 ID")
    private String officeId;

    @Schema(description = "수금번호")
    private String receiptNo;

    @Schema(description = "영업사원")
    private String salesMan;

    @Schema(description = "수금부서")
    private String receiptDept;

    @Schema(description = "수금일자")
    private String receiptDate;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "거래처번호")
    private String custNo;

    @Schema(description = "수금타입")
    private String receiptType;

    @Schema(description = "기타타입")
    private String miscType;

    @Schema(description = "은행코드")
    private String bnkCde;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "화폐")
    private String curr;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "환율타입")
    private String exType;

    @Schema(description = "수금액(발생)")
    private BigDecimal receiptAmt;

    @Schema(description = "수금액(원화)")
    private BigDecimal receiptAmtKr;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "행상태 (C, U, D)")
    private String rowStatus;

    @Schema(description = "회계전표 ID")
    private Long accSlpId;

    @Schema(description = "어음번호")
    private String noteNbr;

    @Schema(description = "차변계정코드")
    private String accCodeDr;

    @Schema(description = "대변계정코드")
    private String accCodeCr;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "구분")
    private String dvs;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "속성1")
    private String attribute1;
    @Schema(description = "속성2")
    private String attribute2;
    @Schema(description = "속성3")
    private String attribute3;
    @Schema(description = "속성4")
    private String attribute4;
    @Schema(description = "속성5")
    private String attribute5;
    @Schema(description = "속성6")
    private String attribute6;
    @Schema(description = "속성7")
    private String attribute7;
    @Schema(description = "속성8")
    private String attribute8;
    @Schema(description = "속성9")
    private String attribute9;
    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "받을어음 ID")
    private Long noteReceivableId;

    @Schema(description = "자동여부")
    private String autoYn;

    @Schema(description = "EAT KEY")
    private String eatKey;

    @Schema(description = "문서 ID (결재)")
    private String docId;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "터미널ID")
    private String terminalId;
}
