/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidSettlementPopupSearchRequest.java (fcm-service)
 * 설명        : 선급금정산 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "선급금정산 팝업 검색 요청")
public class PrepaidSettlementPopupSearchRequest {

    @Schema(description = "조회 시작일")
    private String dateFr;

    @Schema(description = "조회 종료일")
    private String dateTo;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "거래처 번호")
    private String custNo;

    @Schema(description = "거래처 명")
    private String custName;

    @Schema(description = "기본 통화 (KRW)")
    private String gCurr = "KRW";

    @Schema(description = "사업장 ID")
    private String officeId;

    @Schema(description = "사용자 ID")
    private String userId;
}
