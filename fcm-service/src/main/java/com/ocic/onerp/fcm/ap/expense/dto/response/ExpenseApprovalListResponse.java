/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseApprovalListResponse.java (fcm-service)
 * 설명        : 지출결의 승인 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지출결의 승인 목록 응답 DTO")
public class ExpenseApprovalListResponse {
    @Schema(description = "체크플래그")
    private String checkFlag;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "지출결의번호")
    private String invoiceNo;

    @Schema(description = "지출결의유형")
    private String invoiceType;

    @Schema(description = "지급방법")
    private String cstPayMthd;

    @Schema(description = "지급예정일")
    private String payHopeDate;

    @Schema(description = "통화단위")
    private String currUnit;

    @Schema(description = "요청금액")
    private BigDecimal reqAmt;

    @Schema(description = "환율")
    private BigDecimal exchangeRate;

    @Schema(description = "거래처코드")
    private String cusCde;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "작성자명")
    private String empName;

    @Schema(description = "회계전표번호")
    private String glSlipNo;

    @Schema(description = "승인여부")
    private String invApproveYn;

    @Schema(description = "전기대상")
    private String exptnTgt;

    @Schema(description = "사업부")
    private String dvs;

    @Schema(description = "지급금액")
    private BigDecimal paidAmount;

    @Schema(description = "정산금액")
    private BigDecimal appliedAmount;

    @Schema(description = "사업장ID")
    private String mkOfficeId;

    @Schema(description = "작성부서")
    private String mkDeptPayCertf;

    @Schema(description = "작성일자")
    private String mkDatePayCertf;

    @Schema(description = "일련번호")
    private String serPayCertf;

    @Schema(description = "승인일자")
    private String payCertfAckDate;

    @Schema(description = "전표사업장")
    private String bltOfficeId;

    @Schema(description = "전표부서")
    private String bltDeptAckSlp;

    @Schema(description = "전표일자")
    private String bltDateAckSlp;

    @Schema(description = "전표번호")
    private String serAckSlp;

    @Schema(description = "비고")
    private String taxRemark;

    @Schema(description = "통화포맷")
    private String currFormat;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "결재상태")
    private String gwStatus;

    @Schema(description = "결재상태명")
    private String appStatusName;

    @Schema(description = "문서ID")
    private String docId;

    @Schema(description = "전자결재상태")
    private String edStatus;

    @Schema(description = "전표헤더ID")
    private Long slpHeaderId;
}
