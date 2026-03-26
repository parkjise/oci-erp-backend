/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistListResponse.java (fcm-service)
 * 설명        : 수금 등록 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.07 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "수금 등록 목록 응답 DTO")
public class ReceiptRegistListResponse {

    @Schema(description = "수금 ID")
    private Long receiptId;

    @Schema(description = "사무소 ID")
    private String officeId;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "수금번호")
    private String receiptNo;

    @Schema(description = "영업사원")
    private String salesMan;

    @Schema(description = "영업사원명")
    private String salesManName;

    @Schema(description = "수금부서")
    private String receiptDept;

    @Schema(description = "수금부서명")
    private String receiptDeptNme;

    @Schema(description = "수금일자")
    private String receiptDate;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "거래처번호")
    private String custNo;

    @Schema(description = "거래처명")
    private String custName;

    @Schema(description = "수금타입")
    private String receiptType;

    @Schema(description = "은행코드")
    private String bnkCde;

    @Schema(description = "은행명")
    private String bnkNme;

    @Schema(description = "계좌번호")
    private String acctNbr;

    @Schema(description = "화폐")
    private String curr;

    @Schema(description = "환율타입")
    private String exType;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "수금액(발생)")
    private BigDecimal receiptAmt;

    @Schema(description = "수금액(원화)")
    private BigDecimal receiptAmtKr;

    @Schema(description = "선수금액")
    private BigDecimal onacctAmt;

    @Schema(description = "선수금액(원화)")
    private BigDecimal onacctKr;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "회계전표 ID")
    private Long accSlpId;

    @Schema(description = "회계전표번호")
    private String glSlipNo;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "작성자")
    private String userId;

    @Schema(description = "작성자명")
    private String maker;

    @Schema(description = "어음번호")
    private String noteNbr;

    @Schema(description = "전표부서")
    private String bltDeptAckSlp;

    @Schema(description = "전표일자")
    private String bltDateAckSlp;

    @Schema(description = "전표순번")
    private Integer serAckSlp;

    @Schema(description = "전표예외대상")
    private String exptnTgt;

    @Schema(description = "작업일자")
    private String wrkDate;

    @Schema(description = "기타유형")
    private String miscType;

    @Schema(description = "차변계정코드")
    private String accCodeDr;

    @Schema(description = "차변계정명")
    private String accNmeDr;

    @Schema(description = "대변계정코드")
    private String accCodeCr;

    @Schema(description = "대변계정명")
    private String accNmeCr;

    @Schema(description = "구분")
    private String dvs;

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

    @Schema(description = "통화포맷")
    private String eCurrFormat;

    @Schema(description = "통화소수점")
    private Integer eCurrDeci;

    @Schema(description = "전체미정산여부")
    private String allUnapplyYn;

    @Schema(description = "선수미정산여부")
    private String onacctUnapplyYn;

    @Schema(description = "전표미생성여부")
    private String uncreatedSlipYn;

    @Schema(description = "받을어음번호")
    private String noteReceivableNumber;

    @Schema(description = "확정여부")
    private String confirmFlag;

    @Schema(description = "어음상태")
    private String noteStatus;

    @Schema(description = "결재 ID")
    private String docId;

    @Schema(description = "결재상태")
    private String edimStatus;

    @Schema(description = "결재상태명")
    private String edimStatusName;

    @Schema(description = "어음종류")
    private String noteKind;

    @Schema(description = "자타구분")
    private String noteDrawType;

    @Schema(description = "지역구분")
    private String noteRegionType;

    @Schema(description = "발행일")
    private String issueDate;

    @Schema(description = "만기일")
    private String matureDate;

    @Schema(description = "액면가")
    private BigDecimal amountF;

    @Schema(description = "어음신용도")
    private String noteCredit;

    @Schema(description = "발행은행명")
    private String drawingBankName;

    @Schema(description = "발행인")
    private String drawer;

    @Schema(description = "배서인")
    private String endorser;

    @Schema(description = "수신상태")
    private String recStatus;

    @Schema(description = "영업사원부서명")
    private String salesManDeptName;

    @Schema(description = "사용자명")
    private String userName;

    @Schema(description = "사용자부서명")
    private String userDeptName;
}
