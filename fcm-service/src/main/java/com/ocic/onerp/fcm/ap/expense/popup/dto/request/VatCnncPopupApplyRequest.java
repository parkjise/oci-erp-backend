/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCnncPopupApplyRequest.java (fcm-service)
 * 설명        : 부가세 연결 요청 DTO
 * 변경이력    :
 * - 2026.01.27 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "부가세 연결 요청")
public class VatCnncPopupApplyRequest {

    // Expense Detail Info
    @Schema(description = "송장 ID")
    private String invoiceId;

    @Schema(description = "송장 라인 ID")
    private String invoiceLineId;

    @Schema(description = "사업장 ID")
    private String mkOfficeId;

    @Schema(description = "부가세 부서")
    private String mkDeptPayCertf;

    @Schema(description = "발행 일자")
    private String mkDatePayCertf;

    @Schema(description = "권번호")
    private String serPayCertf;

    @Schema(description = "순번")
    private Integer seqPayCertf;

    // Selected VAT Master Info
    @Schema(description = "전자세금계산서 순번")
    private String invSeq;

    @Schema(description = "발행 일자")
    private String issueDate;

    @Schema(description = "거래처 번호")
    private String custNo;

    @Schema(description = "사업자 번호")
    private String suId;

    @Schema(description = "종사업자 번호")
    private String suMin;

    @Schema(description = "거래처 명")
    private String suName;

    @Schema(description = "승인 번호")
    private String issueId;

    @Schema(description = "공급가액")
    private BigDecimal chargeTotal;

    @Schema(description = "사용자 ID")
    private String userId;
}
