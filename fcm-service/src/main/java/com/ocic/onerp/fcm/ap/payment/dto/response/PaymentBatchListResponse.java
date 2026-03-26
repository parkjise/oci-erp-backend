/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchListResponse.java
 * 설명        : 지급처리(일괄) 목록 조회 응답 DTO
 * 변경이력    :
 * - 2026.02.26 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리(일괄) 목록 조회 응답")
public class PaymentBatchListResponse {

    @Schema(description = "체크")
    private String chk;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "지급 ID")
    private Long paymentId;

    @Schema(description = "지급 일자")
    private String payDate;

    @Schema(description = "지급 방법")
    private String cstPayMthd;

    @Schema(description = "은행 코드")
    private String bnkCde;

    @Schema(description = "은행 명")
    private String bnkNme;

    @Schema(description = "계좌 번호")
    private String acctNbr;

    @Schema(description = "지급 어음 번호")
    private String payNoteNo;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "환율 구분")
    private String exType;

    @Schema(description = "환율")
    private Double exRate;

    @Schema(description = "외화 금액")
    private Double enteredAmt;

    @Schema(description = "원화 금액")
    private Double accountedAmt;

    @Schema(description = "거래처 번호")
    private String custNo;

    @Schema(description = "거래처 명")
    private String custNm;

    @Schema(description = "거래처 은행 코드")
    private String custBnkCde;

    @Schema(description = "거래처 은행 명")
    private String custBnkNme;

    @Schema(description = "거래처 계좌 번호")
    private String custAcctNbr;

    @Schema(description = "예금주")
    private String attribute1;

    @Schema(description = "확정 여부")
    private String attribute2;

    @Schema(description = "SWIFT CODE")
    private String attribute3;

    @Schema(description = "지급 목적")
    private String attribute4;

    @Schema(description = "지급 목적 명")
    private String payPurpose;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "회계 전표 ID")
    private Long accSlpId;

    @Schema(description = "회계 전표 번호")
    private String glSlipNo;

    @Schema(description = "전기 여부")
    private String exptnTgt;

    @Schema(description = "지급 임시 ID")
    private Long payTempId;

    @Schema(description = "전표 부서")
    private String bltDeptAckSlp;

    @Schema(description = "전표 일자")
    private String bltDateAckSlp;

    @Schema(description = "전표 순번")
    private Integer serAckSlp;

    @Schema(description = "거래처 이메일")
    private String custEmail;

    @Schema(description = "어음 확정 여부")
    private String noteConfirm;

    @Schema(description = "외화 포맷")
    private String eCurrFormat;

    @Schema(description = "외화 소수점")
    private Integer eCurrDeci;

    @Schema(description = "기준 통화")
    private String gCurr;

    @Schema(description = "기준 통화 소수점")
    private Integer gCurrDeci;

    @Schema(description = "기준 통화 포맷")
    private String gCurrFormat;

    @Schema(description = "은행 정보 여부")
    private String bnkInfo;

    @Schema(description = "어음 여부")
    private String noteYn;

    @Schema(description = "정산 수")
    private Integer appliedCnt;

    @Schema(description = "지급 유형")
    private String paymentType;

    @Schema(description = "결재 상태")
    private String status;

    @Schema(description = "결재 상태 명")
    private String statusName;

    @Schema(description = "문서 ID")
    private Long docId;

    @Schema(description = "문서 ID2")
    private Long docId2;

    @Schema(description = "사업장 코드")
    private String orgId;

    @Schema(description = "사업장 명")
    private String orgName;

    @Schema(description = "행 상태")
    private String rowStatus;
}
