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
@Schema(description = "전표 상세(모듈별) 조회 요청 DTO")
public class SlipDetailsModuleRequest {

    /** 사업부 */
    @Schema(description = "사업부")
    @JsonProperty("AS_OFFICE_ID")
    private String AS_OFFICE_ID;

    /** DVS */
    @Schema(description = "DVS")
    @JsonProperty("AS_DVS")
    private String AS_DVS;

    /** 회계일자 시작일 */
    @Schema(description = "회계일자 시작일")
    @JsonProperty("AS_DATE_FR")
    private String AS_DATE_FR;

    /** 회계일자 종료일 */
    @Schema(description = "회계일자 종료일")
    @JsonProperty("AS_DATE_TO")
    private String AS_DATE_TO;

    /** 이체모듈 */
    @Schema(description = "이체모듈")
    @JsonProperty("AS_SLIP_TYPE")
    private String AS_SLIP_TYPE;

    /** 이체원천 */
    @Schema(description = "이체원천")
    @JsonProperty("AS_SLIP_EXPTN_SRC")
    private String AS_SLIP_EXPTN_SRC;

    /** 통화 */
    @Schema(description = "통화")
    @JsonProperty("AS_CURRENCY")
    private String AS_CURRENCY;

    /** 귀속부서 FROM */
    @Schema(description = "귀속부서 FROM")
    @JsonProperty("AS_DEPT_FR")
    private String AS_DEPT_FR;

    /** 귀속부서 TO */
    @Schema(description = "귀속부서 TO")
    @JsonProperty("AS_DEPT_TO")
    private String AS_DEPT_TO;

    /** 작성부서 */
    @Schema(description = "작성부서")
    @JsonProperty("AS_MAKE_DEPT")
    private String AS_MAKE_DEPT;

    /** 전기여부 */
    @Schema(description = "전기여부")
    @JsonProperty("AS_POSTED")
    private String AS_POSTED;

    /** 관리항목(거래처) FROM */
    @Schema(description = "관리항목(거래처) FROM")
    @JsonProperty("AS_ACC_MGMT3_FR")
    private String AS_ACC_MGMT3_FR;

    /** 관리항목(거래처) TO */
    @Schema(description = "관리항목(거래처) TO")
    @JsonProperty("AS_ACC_MGMT3_TO")
    private String AS_ACC_MGMT3_TO;

    /** 계정코드 FROM */
    @Schema(description = "계정코드 FROM")
    @JsonProperty("AS_ACC_CDE_FR")
    private String AS_ACC_CDE_FR;

    /** 계정코드 TO */
    @Schema(description = "계정코드 TO")
    @JsonProperty("AS_ACC_CDE_TO")
    private String AS_ACC_CDE_TO;

    /** 적요 */
    @Schema(description = "적요")
    @JsonProperty("AS_DESCRIPTION")
    private String AS_DESCRIPTION;

    /** Icons 여부 */
    @Schema(description = "Icons 여부")
    @JsonProperty("AS_ICONS")
    private String AS_ICONS;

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

