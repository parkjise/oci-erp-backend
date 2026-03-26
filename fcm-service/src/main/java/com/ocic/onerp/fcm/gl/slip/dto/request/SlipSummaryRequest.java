package com.ocic.onerp.fcm.gl.slip.dto.request;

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
@Schema(description = "전표 요약 조회 요청 DTO")
public class SlipSummaryRequest {

    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("OFFICE_ID")
    private String OFFICE_ID;

    /** 사업장 구분 */
    @Schema(description = "사업장 구분")
    @JsonProperty("DVS")
    private String DVS;

    /** 회계일자 시작 */
    @Schema(description = "회계일자 시작")
    @JsonProperty("DATE_FR")
    private String DATE_FR;

    /** 회계일자 종료 */
    @Schema(description = "회계일자 종료")
    @JsonProperty("DATE_TR")
    private String DATE_TR;

    /** 전표구분 */
    @Schema(description = "전표구분")
    @JsonProperty("SLIP_TYPE")
    private String SLIP_TYPE;

    /** 이체원천 */
    @Schema(description = "이체원천")
    @JsonProperty("SLIP_EXPTN_SRC")
    private String SLIP_EXPTN_SRC;

    /** 적요 */
    @Schema(description = "적요")
    @JsonProperty("DESCRIPTION")
    private String DESCRIPTION;

    /** 통화 */
    @Schema(description = "통화")
    @JsonProperty("CURRENCY")
    private String CURRENCY;

    /** 작성부서 */
    @Schema(description = "작성부서")
    @JsonProperty("MAKE_DEPT")
    private String MAKE_DEPT;

    /** 작성자 */
    @Schema(description = "작성자")
    @JsonProperty("MAKE_USER")
    private String MAKE_USER;

    /** 전기여부 */
    @Schema(description = "전기여부")
    @JsonProperty("POSTED")
    private String POSTED;

    /** 기준통화 */
    @Schema(description = "기준통화")
    @JsonProperty("AS_G_CURR")
    private String AS_G_CURR;

    /** 기준통화 소수점 자리수 */
    @Schema(description = "기준통화 소수점 자리수")
    @JsonProperty("AS_G_CURR_DECI")
    private String AS_G_CURR_DECI;

    /** 기준통화 포맷 */
    @Schema(description = "기준통화 포맷")
    @JsonProperty("AS_G_CURR_FORMAT")
    private String AS_G_CURR_FORMAT;

}
