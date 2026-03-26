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
@Schema(description = "지출결의 요약 조회 요청 DTO")
public class ExpenseSummaryRequest {
    
    /** 사업장 ID */
    @Schema(description = "사업장 ID")
    @JsonProperty("OFFICE_ID")
    private String OFFICE_ID;
    
    /** 작성부서 */
    @Schema(description = "작성부서")
    @JsonProperty("MK_DEPT")
    private String MK_DEPT;
    
    /** 귀속부서 여부 */
    @Schema(description = "귀속부서 여부")
    @JsonProperty("PSSN_YN")
    private String PSSN_YN;
    
    /** 회계일자 시작 */
    @Schema(description = "회계일자 시작")
    @JsonProperty("MK_DATE_FR")
    private String MK_DATE_FR;
    
    /** 회계일자 종료 */
    @Schema(description = "회계일자 종료")
    @JsonProperty("MK_DATE_TO")
    private String MK_DATE_TO;
    
    /** 지급방법 */
    @Schema(description = "지급방법")
    @JsonProperty("CST_PAY_MTHD")
    private String CST_PAY_MTHD;
    
    /** 통화 */
    @Schema(description = "통화")
    @JsonProperty("CURR_UNIT")
    private String CURR_UNIT;
    
    /** 사업장 구분 */
    @Schema(description = "사업장 구분")
    @JsonProperty("DVS")
    private String DVS;
    
    /** 지결구분 */
    @Schema(description = "지결구분")
    @JsonProperty("INVOICE_TYPE")
    private String INVOICE_TYPE;
    
    /** 거래처 코드 */
    @Schema(description = "거래처 코드")
    @JsonProperty("CUSTNO")
    private String CUSTNO;
    
    /** 신용카드 번호 */
    @Schema(description = "신용카드 번호")
    @JsonProperty("MGMT_NBR")
    private String MGMT_NBR;
    
    /** 작성자 ID */
    @Schema(description = "작성자 ID")
    @JsonProperty("MAKE_USER_ID")
    private String MAKE_USER_ID;
    
    /** 적요 */
    @Schema(description = "적요")
    @JsonProperty("DESC")
    private String DESC;
    
    /** 지결번호 */
    @Schema(description = "지결번호")
    @JsonProperty("INVOICE_NO")
    private String INVOICE_NO;
    
    /** 미지급 여부 */
    @Schema(description = "미지급 여부")
    @JsonProperty("NO_PAID")
    private String NO_PAID;
    
    /** 정산미완료 여부 */
    @Schema(description = "정산미완료 여부")
    @JsonProperty("NO_APPLIED")
    private String NO_APPLIED;
    
    /** 지결상태 */
    @Schema(description = "지결상태")
    @JsonProperty("STATUS")
    private String STATUS;
    
    /** 이체원천 */
    @Schema(description = "이체원천")
    @JsonProperty("PAY_ORG")
    private String PAY_ORG;
    
    /** 기준통화 */
    @Schema(description = "기준통화")
    @JsonProperty("G_CURR")
    private String G_CURR;
    
    /** 기준통화 소수점 자리수 */
    @Schema(description = "기준통화 소수점 자리수")
    @JsonProperty("G_CURR_DECI")
    private String G_CURR_DECI;
    
    /** 기준통화 포맷 */
    @Schema(description = "기준통화 포맷")
    @JsonProperty("G_CURR_FORMAT")
    private String G_CURR_FORMAT;
}

