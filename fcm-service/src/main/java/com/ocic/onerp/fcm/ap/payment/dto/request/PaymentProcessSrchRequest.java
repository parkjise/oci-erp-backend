/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessSrchRequest.java
 * 설명        : 지급처리 조회 요청 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지급처리 조회 요청")
public class PaymentProcessSrchRequest {

    @Schema(description = "지급 ID", example = "1001")
    private String paymentId;

    @Schema(description = "사업장 코드")
    private String officeId;

    @Schema(description = "지급 일자")
    private String payDate;

    @Schema(description = "거래처 명")
    private String custName;

    @Schema(description = "통화")
    private String curr;

    @Schema(description = "회계 전표 일자 To")
    private String glDateTo;

    @Schema(description = "지급 그룹")
    private String payGrp;

    @Schema(description = "송장 번호")
    private String invoiceNo;

    @Schema(description = "계정")
    private String crAcct;

    @Schema(description = "지급 일자 From")
    private String asDateFr;

    @Schema(description = "지급 일자 To")
    private String asDateTo;

    @Schema(description = "조직 ID")
    private String asOrgId;

    @Schema(description = "거래처 번호")
    private String asCustNo;

    @Schema(description = "작성자 ID")
    private String asMkUser;

    // 기준 통화 파라미터 (상세 조회 시 사용)

    @Schema(description = "기준 통화")
    private String asGCurr;

    @Schema(description = "기준 통화 소수점 자리수")
    private Integer asGCurrDeci;

    @Schema(description = "기준 통화 포맷")
    private String asGCurrFormat;
}
