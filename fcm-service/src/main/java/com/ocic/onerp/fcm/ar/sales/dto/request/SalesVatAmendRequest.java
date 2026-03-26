/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatAmendRequest.java (fcm-service)
 * 설명        : 수정세금계산서 부가세 생성 요청 DTO (P_ACCT_ACVAT_AR_AMEND 대체)
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "수정세금계산서 부가세 생성 요청 DTO")
public class SalesVatAmendRequest {

    @Schema(description = "회사ID", example = "OSE")
    private String officeId;

    @Schema(description = "사업장ID", example = "OSE")
    private String orgId;

    @Schema(description = "수정유형 ('+':정(+), '-':부(-))", example = "-")
    private String adjustType;

    @Schema(description = "수정사유코드", example = "01")
    private String amendCode;

    @Schema(description = "배치ID (대상 부가세번호)")
    private BigDecimal batchId;

    @Schema(description = "사용자ID")
    private String userId;

    @Schema(description = "프로그램ID", example = "FCM-SERVICE")
    private String programId;

    @Schema(description = "단말기ID", example = "LOCAL")
    private String terminalId;
}
