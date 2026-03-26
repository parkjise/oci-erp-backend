/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessListResponse.java
 * 설명        : 지급처리 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.20 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리 목록 응답")
public class PaymentProcessListResponse {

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
    private String bankName;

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

    @Schema(description = "처리 부서 명")
    private String pssnDeptName;

    @Schema(description = "작성자 ID")
    private String userId;

    @Schema(description = "작성자 명")
    private String mkUserName;

    @Schema(description = "전표 번호")
    private String glSlipNo;

    @Schema(description = "원장 전기 여부")
    private String glPostedYn;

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

    // 어음 관련
    @Schema(description = "어음 번호 확인 여부")
    private String noteNoConfirm;

    @Schema(description = "어음 ID")
    private String notePayableId;

    @Schema(description = "어음 만기일")
    private String noteMatureDate;

    @Schema(description = "어음 전표 ID")
    private String noteAccSlpId;

    @Schema(description = "어음 원장 전표번호")
    private String noteGlSlipNo;

    @Schema(description = "어음 전기 여부")
    private String noteGlSlipPosted;

    // 거래처 추가 정보
    @Schema(description = "사업자등록번호")
    private String regtNo;

    // 구분/조직
    @Schema(description = "구분 코드")
    private String dvs;

    @Schema(description = "구분명")
    private String dvsNme;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "조직명")
    private String orgNme;

    @Schema(description = "부서명")
    private String deptNme;

    // 처리 일자 / 전표 정보
    @Schema(description = "처리일")
    private String wrkDate;

    @Schema(description = "전표 ID")
    private String accSlpId;

    @Schema(description = "전표 부서 (BLT_DEPT_ACK_SLP)")
    private String bltDeptAckSlp;

    @Schema(description = "전표 일자 (BLT_DATE_ACK_SLP)")
    private String bltDateAckSlp;

    @Schema(description = "전표 일련번호 (SER_ACK_SLP)")
    private String serAckSlp;

    // ATTRIBUTE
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

    // 지급 목적
    @Schema(description = "지급 목적")
    private String payPurpose;

    // 통화 포맷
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

    // 생성일
    @Schema(description = "생성일")
    private String creationDate;

    // 문서 ID (결재)
    @Schema(description = "문서 ID")
    private String docId;

    @Schema(description = "문서 ID2 (전자결재)")
    private String docId2;

    @Schema(description = "전자결재 승인 상태 명2")
    private String appStatusName2;
}
