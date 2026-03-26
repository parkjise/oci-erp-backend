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
@Schema(description = "지출결의 등록 상세 조회 요청 DTO")
public class ExpenseRegistDetailsRequest {

    /** 품목구분 */
    @Schema(description = "품목구분")
    @JsonProperty("MAT_CLASS")
    private String MAT_CLASS;

    /** 품목코드 */
    @Schema(description = "품목코드")
    @JsonProperty("MAT_CODE")
    private String MAT_CODE;

    /** 회사코드 */
    @Schema(description = "회사코드")
    @JsonProperty("OFFICE_ID")
    private String OFFICE_ID;

    /** 작성부서 */
    @Schema(description = "작성부서")
    @JsonProperty("MK_DEPT")
    private String MK_DEPT;

    /** 작성일자_FR */
    @Schema(description = "작성일자_FR")
    @JsonProperty("MK_DATE_FR")
    private String MK_DATE_FR;

    /** 작성일자_TO */
    @Schema(description = "작성일자_TO")
    @JsonProperty("MK_DATE_TO")
    private String MK_DATE_TO;

    /** 지결타입 */
    @Schema(description = "지결타입")
    @JsonProperty("INVOICE_TYPE")
    private String INVOICE_TYPE;

    /** 작성자ID */
    @Schema(description = "작성자ID")
    @JsonProperty("MAKE_USER_ID")
    private String MAKE_USER_ID;

    /** 적요 */
    @Schema(description = "적요")
    @JsonProperty("DESC")
    private String DESC;

    /** 사업부 */
    @Schema(description = "사업부")
    @JsonProperty("DVS")
    private String DVS;

    /** 거래처 */
    @Schema(description = "거래처")
    @JsonProperty("CUSTNO")
    private String CUSTNO;

    /** 통화 */
    @Schema(description = "통화")
    @JsonProperty("CURR_UNIT")
    private String CURR_UNIT;

    /** 지결번호 */
    @Schema(description = "지결번호")
    @JsonProperty("INVOICE_NO")
    private String INVOICE_NO;

    /** 지급방법 */
    @Schema(description = "지급방법")
    @JsonProperty("CST_PAY_MTHD")
    private String CST_PAY_MTHD;

    /** 지결상태 */
    @Schema(description = "지결상태")
    @JsonProperty("STATUS")
    private String STATUS;

    /** PO번호 */
    @Schema(description = "PO번호")
    @JsonProperty("PO_NO")
    private String PO_NO;

    /** 계정코드_FR */
    @Schema(description = "계정코드_FR")
    @JsonProperty("ACC_CDE_FR")
    private String ACC_CDE_FR;

    /** 계정코드_TO */
    @Schema(description = "계정코드_TO")
    @JsonProperty("ACC_CDE_TO")
    private String ACC_CDE_TO;

    /** 이체원천 */
    @Schema(description = "이체원천")
    @JsonProperty("PAY_ORG")
    private String PAY_ORG;

    /** 미지급 */
    @Schema(description = "미지급")
    @JsonProperty("NO_PAID")
    private String NO_PAID;

    /** 미정산 */
    @Schema(description = "미정산")
    @JsonProperty("NO_APPLIED")
    private String NO_APPLIED;

    /** name1 */
    @Schema(description = "name1")
    @JsonProperty("G_CURR")
    private String G_CURR;

    /** name2 */
    @Schema(description = "name2")
    @JsonProperty("G_CURR_DECI")
    private String G_CURR_DECI;

    /** name3 */
    @Schema(description = "name3")
    @JsonProperty("G_CURR_FORMAT")
    private String G_CURR_FORMAT;

    /** 부서 조회 기준(Y:귀속부서 N:작성부서) */
    @Schema(description = "부서 조회 기준(Y:귀속부서 N:작성부서)")
    @JsonProperty("PSSN_YN")
    private String PSSN_YN;

}
