/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentHistoryInqireSrchRequest.java (fcm-service)
 * 설명        : 지급내역조회 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.11 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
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
@Schema(description = "지급내역조회 검색 요청 DTO")
public class PaymentHistoryInqireRequest {

    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("AS_OFFICE_ID")
    private String AS_OFFICE_ID;

    /** 기준통화 */
    @Schema(description = "기준통화")
    @JsonProperty("AS_G_CURR")
    private String AS_G_CURR;

    /** 기준일자 */
    @Schema(description = "기준일자")
    @JsonProperty("AS_STD_DATE")
    private String AS_STD_DATE;

    /** 승인여부 */
    @Schema(description = "승인여부")
    @JsonProperty("AS_INV_APPROVE_YN")
    private String AS_INV_APPROVE_YN;

    /** 작성부서 */
    @Schema(description = "작성부서")
    @JsonProperty("AS_MK_DEPT")
    private String AS_MK_DEPT;

    /** 적요 */
    @Schema(description = "적요")
    @JsonProperty("AS_DESC")
    private String AS_DESC;

    /** 종사업장 */
    @Schema(description = "종사업장")
    @JsonProperty("AS_DVS")
    private String AS_DVS;

    /** 거래처코드 */
    @Schema(description = "거래처코드")
    @JsonProperty("AS_CUSTNO")
    private String AS_CUSTNO;

    /** 화폐단위 */
    @Schema(description = "화폐단위")
    @JsonProperty("AS_CURR_UNIT")
    private String AS_CURR_UNIT;

    /** 지출결의번호 */
    @Schema(description = "지출결의번호")
    @JsonProperty("AS_INVOICE_NO")
    private String AS_INVOICE_NO;

    /** 미지급건 여부 */
    @Schema(description = "미지급건 여부")
    @JsonProperty("AS_NO_PAID")
    private String AS_NO_PAID;

    /** 미정산건 여부 */
    @Schema(description = "미정산건 여부")
    @JsonProperty("AS_NO_APPLIED")
    private String AS_NO_APPLIED;

    // Detail 조회용 필드
    /** 작성사무소 (상세조회용) */
    @Schema(description = "작성사무소 (상세조회용)")
    @JsonProperty("AS_MK_OFFICE")
    private String AS_MK_OFFICE;

    /** 작성부서 (상세조회용) */
    @Schema(description = "작성부서 (상세조회용)")
    @JsonProperty("AS_MK_DEPT_DETAIL")
    private String AS_MK_DEPT_DETAIL;

    /** 작성일자 (상세조회용) */
    @Schema(description = "작성일자 (상세조회용)")
    @JsonProperty("AS_MK_DATE")
    private String AS_MK_DATE;

    /** 일련번호 (상세조회용) */
    @Schema(description = "일련번호 (상세조회용)")
    @JsonProperty("AS_MK_SER")
    private String AS_MK_SER;

    /** 순번 (상세조회용) */
    @Schema(description = "순번 (상세조회용)")
    @JsonProperty("AS_MK_SEQ")
    private String AS_MK_SEQ;

    /** 기준일자 (상세조회용) */
    @Schema(description = "기준일자 (상세조회용)")
    @JsonProperty("AS_STND_DATE")
    private String AS_STND_DATE;

    /** 지급일자 From */
    @Schema(description = "지급일자 From")
    @JsonProperty("AS_DATE_FR")
    private String AS_DATE_FR;

    /** 지급일자 To */
    @Schema(description = "지급일자 To")
    @JsonProperty("AS_DATE_TO")
    private String AS_DATE_TO;

    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("AS_ORG_ID")
    private String AS_ORG_ID;

    /** 거래처코드 */
    @Schema(description = "거래처코드")
    @JsonProperty("AS_CUST_NO")
    private String AS_CUST_NO;

    /** 미지급금/매입채무 */
    @Schema(description = "미지급금/매입채무")
    @JsonProperty("AS_CR_ACCT")
    private String AS_CR_ACCT;

    /** 지급번호 */
    @Schema(description = "지급번호")
    @JsonProperty("AS_PAYMENT_ID")
    private String AS_PAYMENT_ID;

    /** 작성자 */
    @Schema(description = "작성자")
    @JsonProperty("AS_MK_USER")
    private String AS_MK_USER;

    /** 기준통화 소수점 */
    @Schema(description = "기준통화 소수점")
    @JsonProperty("AS_G_CURR_DECI")
    private String AS_G_CURR_DECI;

    /** 기준통화 포맷 */
    @Schema(description = "기준통화 포맷")
    @JsonProperty("AS_G_CURR_FORMAT")
    private String AS_G_CURR_FORMAT;
}

