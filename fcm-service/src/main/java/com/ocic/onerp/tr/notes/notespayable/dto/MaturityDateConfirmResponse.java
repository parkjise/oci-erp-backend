/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MaturityDateConfirmResponse.java (fcm-service)
 * 설명        : 만기일자확정 입력 조회 응답 DTO
 * 변경이력    :
 * - 2026.03.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.dto;

import lombok.Getter;
import lombok.Setter;

/**
 * 만기일자확정 입력 - 조회 응답 DTO
 *
 * <pre>
 * 대상 테이블: CTR_NOTE_PAYABLE (A), CD_CUSTOMER (B), CMETC (C)
 * 주요 컬럼:
 *   - notePayableId          : 지급어음 ID (기본키)
 *   - notePayableNumber      : 어음번호
 *   - issuDe                 : 발행일자
 *   - notePayableStatus      : 현재상태
 *   - confirmFlag            : 확정 여부
 *   - noteKind               : 어음종류
 *   - matureDate             : 수정후 만기일자 (변경 가능)
 *   - apMatureDate           : 수정전 만기일자 (참고용)
 *   - matureDateConfirm      : 만기일자확정 여부 (변경 가능)
 *   - issueAmount            : 발행금액
 *   - custname               : 거래처명
 *   - clearingBankNm         : 결제은행명
 *   - acctNbr                : 결제계좌
 *   - payTerms               : Payment Terms
 *   - payMth                 : 지급방법
 *   - attribute8             : 매입/미지급 구분
 *   - attribute7             : 비고
 *   - remark                 : 적요
 *   - paymentId              : 지급번호
 *   - dvs                    : 사업부
 *   - smallBusinessFlag      : 기업구분
 * </pre>
 */
@Getter
@Setter
public class MaturityDateConfirmResponse {

    /** 지급어음 ID (기본키) */
    private Long notePayableId;

    /** 어음번호 */
    private String notePayableNumber;

    /** 발행일자 */
    private String issuDe;

    /** 현재상태 */
    private String notePayableStatus;

    /** 확정 여부 (Y/N) */
    private String confirmFlag;

    /** 어음종류 */
    private String noteKind;

    /**
     * 수정후 만기일자
     * - null 일 경우 그리드에서 노란색 배경으로 표시
     * - 저장 대상 컬럼
     */
    private String matureDate;

    /**
     * 수정전 만기일자 (참고용)
     * DECODE(A.MATURE_DATE, NULL, f_get_pay_hope_date(office_id, payment_id),
     * A.MATURE_DATE)
     */
    private String apMatureDate;

    /**
     * 만기일자확정 여부
     * Y: 확정 / N: 미확정
     * - 저장 대상 컬럼 (CTR_NOTE_PAYABLE.MATURE_DATE_CONFIRM)
     */
    private String matureDateConfirm;

    /** 발행금액 */
    private Long issueAmount;

    /** 결제은행명 */
    private String clearingBankNm;

    /** 결제계좌 */
    private String acctNbr;

    /** 거래처명 */
    private String custname;

    /** Payment Terms */
    private String payTerms;

    /** 지급방법 */
    private String payMth;

    /** 매입/미지급 구분 (ATTRIBUTE8) */
    private String attribute8;

    /** 비고 (ATTRIBUTE7) */
    private String attribute7;

    /** 적요 */
    private String remark;

    /** 지급번호 */
    private Long paymentId;

    /** 사업부 (org_id) */
    private String dvs;

    /** 기업구분 */
    private String smallBusinessFlag;
}
