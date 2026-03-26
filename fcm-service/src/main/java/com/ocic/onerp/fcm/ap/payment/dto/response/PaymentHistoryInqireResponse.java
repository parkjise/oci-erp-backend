/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentHistoryInqireResponse.java (fcm-service)
 * 설명        : 지급내역조회 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.09 : 최초 작성
 * - 2026.02.11 : 카멜케이스로 변경
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

/**
 * 지급내역조회 조회 응답 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "지급내역조회 응답 DTO")
public class PaymentHistoryInqireResponse {

    /** 지급번호 */
    @Schema(description = "지급번호")
    private String paymentId;

    /** 사무소ID */
    @Schema(description = "사무소ID")
    private String officeId;

    /** 지급일 */
    @Schema(description = "지급일")
    private String payDate;

    /** 지급승인일 */
    @Schema(description = "지급승인일")
    private String ackDate;

    /** 지급방법 */
    @Schema(description = "지급방법")
    private String cstPayMthd;

    /** 은행코드 */
    @Schema(description = "은행코드")
    private String bnkCde;

    /** 은행명 */
    @Schema(description = "은행명")
    private String bnkNme;

    /** 계좌번호 */
    @Schema(description = "계좌번호")
    private String acctNbr;

    /** 계정코드 */
    @Schema(description = "계정코드")
    private String accCde;

    /** 계정명 */
    @Schema(description = "계정명")
    private String accNme;

    /** 지급어음 */
    @Schema(description = "지급어음")
    private String payNoteNo;

    /** 확정 */
    @Schema(description = "확정")
    private String noteNoConfirm;

    /** 어음ID */
    @Schema(description = "어음ID")
    private Long notePayableId;

    /** 만기일 */
    @Schema(description = "만기일")
    private String noteMatureDate;

    /** TR전표ID */
    @Schema(description = "TR전표ID")
    private Long noteAccSlpId;

    /** 어음결제전표 */
    @Schema(description = "어음결제전표")
    private String noteGlSlipNo;

    /** 어음전표전기여부 */
    @Schema(description = "어음전표전기여부")
    private String noteGlSlipPosted;

    /** 화폐 */
    @Schema(description = "화폐")
    private String curr;

    /** 환율타입 */
    @Schema(description = "환율타입")
    private String exType;

    /** 환율 */
    @Schema(description = "환율")
    private BigDecimal exRate;

    /** 지급금액(발생) */
    @Schema(description = "지급금액(발생)")
    private BigDecimal enteredAmt;

    /** 지급금액(원화) */
    @Schema(description = "지급금액(원화)")
    private BigDecimal accountedAmt;

    /** 거래처코드 */
    @Schema(description = "거래처코드")
    private String custno;

    /** 거래처명 */
    @Schema(description = "거래처명")
    private String custname;

    /** 사업자번호 */
    @Schema(description = "사업자번호")
    private String regtno;

    /** 지급처은행코드 */
    @Schema(description = "지급처은행코드")
    private String custBnkCde;

    /** 지급처은행명 */
    @Schema(description = "지급처은행명")
    private String custBnkNme;

    /** 지급처 계좌번호 */
    @Schema(description = "지급처 계좌번호")
    private String custAcctNbr;

    /** 적요 */
    @Schema(description = "적요")
    private String description;

    /** 귀속부서 */
    @Schema(description = "귀속부서")
    private String payPssnDept;

    /** 귀속부서명 */
    @Schema(description = "귀속부서명")
    private String payPssnDeptNme;

    /** 종사업장 */
    @Schema(description = "종사업장")
    private String dvs;

    /** 시산사업장 */
    @Schema(description = "시산사업장")
    private String dvsNme;

    /** 조직ID */
    @Schema(description = "조직ID")
    private String orgId;

    /** 사업장 */
    @Schema(description = "사업장")
    private String orgNme;

    /** 사용자ID */
    @Schema(description = "사용자ID")
    private String userId;

    /** 작성자 */
    @Schema(description = "작성자")
    private String paEmpyNme;

    /** 작성부서명 */
    @Schema(description = "작성부서명")
    private String deptNme;

    /** 작업일자 */
    @Schema(description = "작업일자")
    private String wrkDate;

    /** 회계전표ID */
    @Schema(description = "회계전표ID")
    private Long slpHeaderId;

    /** 전표작성부서 */
    @Schema(description = "전표작성부서")
    private String bltDeptAckSlp;

    /** 전표작성일자 */
    @Schema(description = "전표작성일자")
    private String bltDateAckSlp;

    /** 전표일련번호 */
    @Schema(description = "전표일련번호")
    private Integer serAckSlp;

    /** GL전표번호 */
    @Schema(description = "GL전표번호")
    private String glSlipNo;

    /** 전기여부 */
    @Schema(description = "전기여부")
    private String glPostedYn;

    /** 속성1 */
    @Schema(description = "속성1")
    private String attribute1;

    /** 속성2 */
    @Schema(description = "속성2")
    private String attribute2;

    /** 속성3 */
    @Schema(description = "속성3")
    private String attribute3;

    /** 속성4 */
    @Schema(description = "속성4")
    private String attribute4;

    /** 속성5 */
    @Schema(description = "속성5")
    private String attribute5;

    /** 지급목적 */
    @Schema(description = "지급목적")
    private String payPurpose;

    /** 통화포맷 */
    @Schema(description = "통화포맷")
    private String eCurrFormat;

    /** 통화정밀도 */
    @Schema(description = "통화정밀도")
    private Integer eCurrDeci;

    /** 기준통화 */
    @Schema(description = "기준통화")
    private String gCurr;

    /** 기준통화 소수점 */
    @Schema(description = "기준통화 소수점")
    private Integer gCurrDeci;

    /** 기준통화 포맷 */
    @Schema(description = "기준통화 포맷")
    private String gCurrFormat;

    /** 작성일자 */
    @Schema(description = "작성일자")
    private String creationDate;

    /** 전자결재 */
    @Schema(description = "전자결재")
    private String appStatusName;

    /** 문서번호 */
    @Schema(description = "문서번호")
    private Long docId;

    /** 문서번호2 */
    @Schema(description = "문서번호2")
    private Long docId2;

    /** 집행내역전자결재 */
    @Schema(description = "집행내역전자결재")
    private String appStatusName2;

    // Detail 조회용 필드
    /** 작성사무소ID */
    @Schema(description = "작성사무소ID")
    private String mkOfficeId;

    /** 작성부서 */
    @Schema(description = "작성부서")
    private String mkDept;

    /** 작성일자 */
    @Schema(description = "작성일자")
    private String mkDate;

    /** 일련번호 */
    @Schema(description = "일련번호")
    private Integer mkSer;

    /** 지결번호 */
    @Schema(description = "지결번호")
    private String invoiceNo;

    /** 작성부서명 */
    @Schema(description = "작성부서명")
    private String mkDeptNme;

    /** 거래처코드 */
    @Schema(description = "거래처코드")
    private String invCustno;

    /** 거래처명 */
    @Schema(description = "거래처명")
    private String invCusNme;

    /** 화폐 */
    @Schema(description = "화폐")
    private String invCurr;

    /** 환율타입 */
    @Schema(description = "환율타입")
    private String invExType;

    /** 환율 */
    @Schema(description = "환율")
    private BigDecimal invExRate;

    /** 지결금액(발생) */
    @Schema(description = "지결금액(발생)")
    private BigDecimal invEntAmt;

    /** 지결금액(원화) */
    @Schema(description = "지결금액(원화)")
    private BigDecimal invAcctAmt;

    /** 환산손익 */
    @Schema(description = "환산손익")
    private BigDecimal gainLossAmt;

    /** 지결대변계정 */
    @Schema(description = "지결대변계정")
    private String invAccCode;

    /** 지결대변계정명 */
    @Schema(description = "지결대변계정명")
    private String invAccNme;

    /** 적요 */
    @Schema(description = "적요")
    private String invDesc;

    /** 귀속부서 */
    @Schema(description = "귀속부서")
    private String invPssnDept;
}
