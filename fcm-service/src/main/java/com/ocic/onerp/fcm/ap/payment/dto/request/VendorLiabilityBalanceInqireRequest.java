/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLiabilityBalanceInqireRequest.java (fcm-service)
 * 설명        : 거래처별 채무잔액 조회 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.26 : 최초 작성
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
@Schema(description = "거래처별 채무잔액 조회 검색 요청 DTO")
public class VendorLiabilityBalanceInqireRequest {

    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("AS_OFFICE_ID")
    private String AS_OFFICE_ID;

    /** 구분 (all: 전체) */
    @Schema(description = "구분 (all: 전체)")
    @JsonProperty("AS_DVS")
    private String AS_DVS;

    /** 승인여부 */
    @Schema(description = "승인여부")
    @JsonProperty("AS_APPROVED_YN")
    private String AS_APPROVED_YN;

    /** 기준일자 */
    @Schema(description = "기준일자")
    @JsonProperty("AS_DATE")
    private String AS_DATE;

    /** 거래처번호 */
    @Schema(description = "거래처번호")
    @JsonProperty("AS_CUST_NO")
    private String AS_CUST_NO;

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

    /** 결과 (OUT 파라미터) */
    @Schema(description = "결과 (OUT 파라미터)", hidden = true)
    private Object AS_RESULT;
}
