package com.ocic.onerp.fcm.ap.expense.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "비용내역 조회 요청 DTO")
public class ExpenseReportRequest {

    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("P_OFFICE_ID")
    private String officeId;

    /** 종사업장 */
    @Schema(description = "종사업장")
    @JsonProperty("P_DVS")
    private String dvs;

    /** 귀속부서 */
    @Schema(description = "귀속부서")
    @JsonProperty("P_PSSN_DEPT")
    private String pssnDept;

    /** 일자 From */
    @Schema(description = "일자 From")
    @JsonProperty("P_DATE_F")
    private String dateFrom;

    /** 일자 To */
    @Schema(description = "일자 To")
    @JsonProperty("P_DATE_T")
    private String dateTo;

    /** 신청인 */
    @Schema(description = "신청인")
    @JsonProperty("P_REQ_PER")
    private String reqPer;

    /** 계정코드 From */
    @Schema(description = "계정코드 From")
    @JsonProperty("P_ACC_CDE_F")
    private String accCdeFrom;

    /** 계정코드 To */
    @Schema(description = "계정코드 To")
    @JsonProperty("P_ACC_CDE_T")
    private String accCdeTo;

    /** 비용기준 */
    @Schema(description = "비용기준")
    @JsonProperty("P_PUR_BASIS")
    private String purBasis;

    /** 비용구분 */
    @Schema(description = "비용구분")
    @JsonProperty("P_PUR_TYPE")
    private String purType;

    /** 유형 */
    @Schema(description = "유형")
    @JsonProperty("P_TYPE")
    private String type;

    /** 승인여부 */
    @Schema(description = "승인여부")
    @JsonProperty("P_APPROVED")
    private String approved;

    /** 사용자 (타임스탬프 포함) */
    @Schema(description = "사용자")
    @JsonProperty("P_USER")
    private String user;

    /** 기준통화 */
    @Schema(description = "기준통화")
    @JsonProperty("P_G_CURR")
    private String gCurr;

    /** 통화 소수점 */
    @Schema(description = "통화 소수점")
    @JsonProperty("P_G_CURR_DECI")
    private String gCurrDeci;

    /** 통화 포맷 */
    @Schema(description = "통화 포맷")
    @JsonProperty("P_G_CURR_FORMAT")
    private String gCurrFormat;

    /** Level 1 (상세조회용) */
    @Schema(description = "Level 1")
    @JsonProperty("P_LVL_1")
    private String lvl1;

    /** Oracle 프로시저 OUT CURSOR 결과 (MyBatis용) */
    @JsonIgnore
    @Schema(hidden = true)
    private List<Map<String, Object>> result;
}
