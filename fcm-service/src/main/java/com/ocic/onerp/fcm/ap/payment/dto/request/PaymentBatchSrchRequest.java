/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchSrchRequest.java
 * 설명        : 지급처리(일괄) 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.26 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리(일괄) 조회 요청")
public class PaymentBatchSrchRequest {

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "기준 통화")
    private String asGCurr;

    @Schema(description = "기준 통화 소수점 자리수")
    private Integer asGCurrDeci;

    @Schema(description = "기준 통화 포맷")
    private String asGCurrFormat;

    @Schema(description = "지급 결재 유형")
    private String asApPayApproType;

    @Schema(description = "사용자 ID")
    private String asUserId;

    @Schema(description = "임시 사용자 ID")
    private String asUserTempId;

    @Schema(description = "지급 부서")
    private String asDeptPayCertf;

    @Schema(description = "지급 부서명")
    private String asDeptPayCertfName;

    @Schema(description = "지급 일자 From")
    private String asDatePayFr;

    @Schema(description = "지급 일자 To")
    private String asDatePayTo;

    @Schema(description = "조직 코드")
    private String asOrgId;

    @Schema(description = "작성자")
    private String asMkUser;

    @Schema(description = "작성자 명")
    private String asMkUserName;

    @Schema(description = "거래처 번호")
    private String asCustNo;

    @Schema(description = "지급 방법 코드")
    private String asCstPayMthd;

    @Schema(description = "지급 방법 명")
    private String asCstPayMthdName;

    @Schema(description = "은행 코드")
    private String asBankCode;

    @Schema(description = "계좌 번호")
    private String asAcctNbr;

    @Schema(description = "은행 명")
    private String asBankName;

    @Schema(description = "통화")
    private String asCurr;

    @Schema(description = "환율 구분")
    private String asExRateType;

    @Schema(description = "환율")
    private Double asExRate;

    @Schema(description = "지급 일자")
    private String asPayDate;

    @Schema(description = "거래처 명")
    private String asCustNm;

    @Schema(description = "계정 코드")
    private String asAccCode;

    @Schema(description = "계정 명")
    private String asAccName;

    @Schema(description = "은행 정보 여부")
    private String asBnkInfo;

    @Schema(description = "각 개별 처리 여부")
    private String asRbEach;

    @Schema(description = "여부")
    private String asRbYn;

    @Schema(description = "지급 그룹")
    private String asPayGroup;

    @Schema(description = "어음 여부")
    private String asNoteYn;

    @Schema(description = "회계 일자 From")
    private String asGlDateFr;

    @Schema(description = "회계 일자 To")
    private String asGlDateTo;

    @Schema(description = "대변 계정")
    private String asCrAcct;

    @Schema(description = "언어 코드")
    private String asLang;

    @Schema(description = "지급 임시 ID")
    private Long asPayTempId;

    @Schema(description = "지급 ID")
    private Long asPaymentId;
}
