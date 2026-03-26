/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCnncPopupUnapplyRequest.java (fcm-service)
 * 설명        : 부가세 연결 해제 요청 DTO
 * 변경이력    :
 * - 2026.01.27 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "부가세 연결 해제 요청")
public class VatCnncPopupUnapplyRequest {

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

    @Schema(description = "사용자 ID")
    private String userId;
}
