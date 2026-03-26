/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PoReceiptCnncPopupSearchRequest.java (fcm-service)
 * 설명        : PO/입고 연결 팝업 검색 요청 DTO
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
@Schema(description = "PO/입고 연결 팝업 검색 요청 DTO")
public class PoReceiptCnncPopupSearchRequest {

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "시작일자")
    private String dateFr;

    @Schema(description = "종료일자")
    private String dateTo;

    @Schema(description = "구분")
    private String category;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "계정명")
    private String accName;

    @Schema(description = "계정코드")
    private String accCode;

    @Schema(description = "거래처 번호")
    private String custNo;

    @Schema(description = "사용자명")
    private String userName;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "환율")
    private String exRate;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "PO 번호")
    private String poNo;

    @Schema(description = "체크박스 여부")
    private String cbx1;
}
