/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCnncPopupListResponse.java (fcm-service)
 * 설명        : 부가세 연결 팝업 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.27 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "부가세 연결 팝업 조회 응답")
public class VatCnncPopupListResponse {

    @Schema(description = "발행 일자", example = "20240101")
    private String issueDate;

    @Schema(description = "사업자 번호")
    private String suId;

    @Schema(description = "거래처 명")
    private String suName;

    @Schema(description = "세액 합계")
    private BigDecimal taxtotal;

    @Schema(description = "세무 유형 명")
    private String taxTypeName;

    @Schema(description = "세무 유형 코드")
    private String taxType;

    @Schema(description = "종사업자 번호")
    private String suMin;

    @Schema(description = "승인 번호")
    private String issueId;

    @Schema(description = "전자세금계산서 순번")
    private String invSeq;

    @Schema(description = "공급가액 합계")
    private BigDecimal chargeTotal;

    @Schema(description = "합계 금액")
    private BigDecimal grandTotal;

    @Schema(description = "공급자 주소")
    private String suAddr;

    @Schema(description = "송장 ID")
    private String invoiceId;

    @Schema(description = "송장 라인 ID")
    private String invoiceLineId;
}
