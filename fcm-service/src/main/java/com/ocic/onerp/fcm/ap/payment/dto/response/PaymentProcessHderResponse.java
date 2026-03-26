/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessHderResponse.java
 * 설명        : 지급처리 헤더 응답 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리 헤더 응답")
public class PaymentProcessHderResponse {

    @Schema(description = "지급 ID")
    private String paymentId;

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "지급 일자")
    private String payDate;

    @Schema(description = "작성 날짜")
    private String ackDate;

    @Schema(description = "지급 방법 코드")
    private String cstPayMthd;

    @Schema(description = "지급 방법 명")
    private String cstPayMthdName;

    @Schema(description = "은행 코드")
    private String bankCode;

    @Schema(description = "은행 명")
    private String bankName; // B.CDE_NME AS BANK_NAME

    @Schema(description = "계좌 번호")
    private String acctNbr;

    @Schema(description = "계정 코드")
    private String accCode;

    @Schema(description = "계정 명")
    private String accName;

    @Schema(description = "어음 번호")
    private String payNoteNo;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "환율 유형")
    private String exType;

    @Schema(description = "환율")
    private Double exRate;

    @Schema(description = "입력 금액")
    private Double enteredAmt;

    @Schema(description = "원화 금액")
    private Double accountedAmt;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "거래처 번호")
    private String custNo;

    @Schema(description = "거래처 명")
    private String custNm;

    @Schema(description = "거래처 은행 코드")
    private String custBankCode;

    @Schema(description = "거래처 은행 명")
    private String custBankName;

    @Schema(description = "거래처 계좌 번호")
    private String custAcctNbr;

    @Schema(description = "작성 부서")
    private String mkDept;

    @Schema(description = "구분 코드")
    private String dvs;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "작성자 ID")
    private String userId;

    @Schema(description = "작업 일자")
    private String wrkDate;

    @Schema(description = "회계 전표 ID")
    private Long accSlpId;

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

    @Schema(description = "결제 조건")
    private String paymentTerms;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성 일자")
    private String creationDate;

    @Schema(description = "최종 수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종 수정 일자")
    private String lastUpdateDate;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "터미널 ID")
    private String terminalId;

    @Schema(description = "문서 ID")
    private Long docId;

    @Schema(description = "EAT 키")
    private String eatKey;

    @Schema(description = "취소 일자")
    private String voidDate;

    @Schema(description = "취소 환율 일자")
    private String voidExDate;

    @Schema(description = "취소 환율 유형")
    private String voidExType;

    @Schema(description = "취소 환율")
    private Double voidExRate;

    @Schema(description = "취소 지급 ID")
    private Long voidPaymentId;

    @Schema(description = "처리 부서 명")
    private String pssnDeptName;

    @Schema(description = "작성자 명")
    private String mkUserName;

    @Schema(description = "전표 부서")
    private String bltDeptAckSlp;

    @Schema(description = "전표 일자")
    private String bltDateAckSlp;

    @Schema(description = "전표 일련번호")
    private Long serAckSlp;

    @Schema(description = "전표 번호")
    private String glSlipNo;

    @Schema(description = "전기 여부")
    private String exptnTgt;

    @Schema(description = "통화 포맷")
    private String eCurrFormat;

    @Schema(description = "통화 소수점 자리수")
    private Integer eCurrDeci;

    @Schema(description = "기준 통화")
    private String gCurr;

    @Schema(description = "기준 통화 소수점 자리수")
    private Integer gCurrDeci;

    @Schema(description = "기준 통화 포맷")
    private String gCurrFormat;

    @Schema(description = "은행 정보 YN")
    private String bnkInfo;

    @Schema(description = "적용된 인보이스 수")
    private String appliedCnt;

    @Schema(description = "지급 목적")
    private String payPurpose;

    @Schema(description = "지급 그룹")
    private String payGroup;

    @Schema(description = "어음 여부")
    private String noteYn;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "승인 상태")
    private String appStatus;

    @Schema(description = "승인 상태 명")
    private String appStatusName;

    @Schema(description = "전자결재 상태 코드")
    private String edimStatus;

    @Schema(description = "전자결재 상태 명")
    private String edimStatusName;

    @Schema(description = "어음 확정 플래그")
    private String noteConfirmFlag;

    @Schema(description = "처리 부서 명 (ATTRIBUTE8 기반)")
    private String pssnDeptNameAttr;

    @Schema(description = "적용 건수")
    private Integer applyCnt;

    // RowStatus (I/U/D/E)
    @Schema(description = "행 상태")
    private String rowStatus;
}
