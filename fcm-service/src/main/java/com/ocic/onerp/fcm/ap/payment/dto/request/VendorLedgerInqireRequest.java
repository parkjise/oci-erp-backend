/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLedgerInqireRequest.java (fcm-service)
 * 설명        : 매입처원장 조회 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.24 : 최초 작성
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
@Schema(description = "매입처원장 조회 검색 요청 DTO")
public class VendorLedgerInqireRequest {

    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("AS_OFFICE_ID")
    private String AS_OFFICE_ID;

    /** 거래처번호 */
    @Schema(description = "거래처번호")
    @JsonProperty("AS_CUST_NO")
    private String AS_CUST_NO;

    /** 조회시작일자 */
    @Schema(description = "조회시작일자")
    @JsonProperty("AS_DATE_FR")
    private String AS_DATE_FR;

    /** 조회종료일자 */
    @Schema(description = "조회종료일자")
    @JsonProperty("AS_DATE_TO")
    private String AS_DATE_TO;

    /** 유형 */
    @Schema(description = "유형")
    @JsonProperty("AS_TYPE")
    private String AS_TYPE;

    /** 계정코드 */
    @Schema(description = "계정코드")
    @JsonProperty("AS_ACC_CDE")
    private String AS_ACC_CDE;

    /** 사용자 ID */
    @Schema(description = "사용자 ID")
    @JsonProperty("AS_USER_ID")
    private String AS_USER_ID;

    /** 요약여부 (Y/N) */
    @Schema(description = "요약여부 (Y/N)")
    @JsonProperty("AS_SUMMARY")
    private String AS_SUMMARY;

    /** 통화 */
    @Schema(description = "통화")
    @JsonProperty("AS_G_CURR")
    private String AS_G_CURR;

    /** 통화 소수점 자릿수 */
    @Schema(description = "통화 소수점 자릿수")
    @JsonProperty("AS_G_CURR_DECI")
    private Integer AS_G_CURR_DECI;

    /** 통화 형식 */
    @Schema(description = "통화 형식")
    @JsonProperty("AS_G_CURR_FORMAT")
    private String AS_G_CURR_FORMAT;
}
