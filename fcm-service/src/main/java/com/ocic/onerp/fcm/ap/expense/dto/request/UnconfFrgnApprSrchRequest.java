/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnconfFrgnApprSrchRequest.java (fcm-service)
 * 설명        : 미확정외화채무 승인 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "미확정외화채무 승인 검색 요청 DTO")
public class UnconfFrgnApprSrchRequest {
    @Schema(description = "사업장ID")
    private String officeId;

    @Schema(description = "사업부")
    private String dvs;

    @Schema(description = "시작일자")
    private String dateFr;

    @Schema(description = "종료일자")
    private String dateTo;

    @Schema(description = "작성부서")
    private String mkDept;

    @Schema(description = "작성자")
    private String mkUser;

    @Schema(description = "거래처번호")
    private String custNo;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "지결번호")
    private String invoiceNo;

    @Schema(description = "승인여부 (N:미승인, Y:승인)")
    private String rbYn;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "기준통화")
    private String gCurr;
}
