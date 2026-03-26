package com.ocic.onerp.fcm.ap.expense.dto.request;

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
@Schema(description = "지출결의 등록 요약 조회 요청 DTO")
public class ExpenseRegistSummaryRequest {

    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("officeId")
    private String officeId;

    /** 작성부서 */
    @Schema(description = "작성부서")
    @JsonProperty("makeDept")
    private String makeDept;

    /** 귀속부서 여부 */
    @Schema(description = "귀속부서 여부")
    @JsonProperty("pssnYn")
    private String pssnYn;

    /** 회계일자 시작 */
    @Schema(description = "회계일자 시작")
    @JsonProperty("dateFr")
    private String dateFr;

    /** 회계일자 종료 */
    @Schema(description = "회계일자 종료")
    @JsonProperty("dateTo")
    private String dateTo;

    /** 지급방법 */
    @Schema(description = "지급방법")
    @JsonProperty("cstPayMthd")
    private String cstPayMthd;

    /** 통화 */
    @Schema(description = "통화")
    @JsonProperty("currUnit")
    private String currUnit;

    /** 사업장 구분 */
    @Schema(description = "사업장 구분")
    @JsonProperty("dvs")
    private String dvs;

    /** 지결구분 */
    @Schema(description = "지결구분")
    @JsonProperty("invoiceType")
    private String invoiceType;

    /** 거래처 코드 */
    @Schema(description = "거래처 코드")
    @JsonProperty("custno")
    private String custno;

    /** 신용카드 번호 */
    @Schema(description = "신용카드 번호")
    @JsonProperty("mgmtNbr")
    private String mgmtNbr;

    /** 작성자 ID */
    @Schema(description = "작성자 ID")
    @JsonProperty("makeUserId")
    private String makeUserId;

    /** 적요 */
    @Schema(description = "적요")
    @JsonProperty("desc")
    private String desc;

    /** 지결번호 */
    @Schema(description = "지결번호")
    @JsonProperty("invoiceNo")
    private String invoiceNo;

    /** 미지급 여부 */
    @Schema(description = "미지급 여부")
    @JsonProperty("noPaid")
    private String noPaid;

    /** 정산미완료 여부 */
    @Schema(description = "정산미완료 여부")
    @JsonProperty("noApplied")
    private String noApplied;

    /** 지결상태 */
    @Schema(description = "지결상태")
    @JsonProperty("status")
    private String status;

    /** 지결부서 */
    @Schema(description = "지결부서")
    @JsonProperty("deptPayCertf")
    private String deptPayCertf;

    /** 지결일자 */
    @Schema(description = "지결일자")
    @JsonProperty("datePayCertf")
    private String datePayCertf;

    /** 지결순번 */
    @Schema(description = "지결순번")
    @JsonProperty("serPayCertf")
    private String serPayCertf;

    /** 이체원천 */
    @Schema(description = "이체원천")
    @JsonProperty("payOrg")
    private String payOrg;

    /** 기준통화 */
    @Schema(description = "기준통화")
    @JsonProperty("gCurr")
    private String gCurr;

    /** 기준통화 소수점 자리수 */
    @Schema(description = "기준통화 소수점 자리수")
    @JsonProperty("gCurrDeci")
    private String gCurrDeci;

    /** 기준통화 포맷 */
    @Schema(description = "기준통화 포맷")
    @JsonProperty("gCurrFormat")
    private String gCurrFormat;
}
