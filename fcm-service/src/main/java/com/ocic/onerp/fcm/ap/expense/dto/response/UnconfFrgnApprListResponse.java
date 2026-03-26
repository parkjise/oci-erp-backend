/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnconfFrgnApprListResponse.java (fcm-service)
 * 설명        : 미확정외화채무 승인 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "미확정외화채무 승인 목록 응답 DTO")
public class UnconfFrgnApprListResponse {
    @Schema(description = "체크플래그")
    private String checkFlag;

    @Schema(description = "회계일자")
    private String glDate;

    @Schema(description = "환율일자")
    private String exchangeDate;

    @Schema(description = "지출결의번호")
    private String invoiceNo;

    @Schema(description = "회계전표번호")
    private String glSlipNo;

    @Schema(description = "지출결의유형")
    private String invoiceType;

    @Schema(description = "지급방법")
    private String cstPayMthd;

    @Schema(description = "지급희망일")
    private String payHopeDate;

    @Schema(description = "통화단위")
    private String currUnit;

    @Schema(description = "환율")
    private BigDecimal exchangeRate;

    @Schema(description = "신청금액")
    private BigDecimal reqAmt;

    @Schema(description = "거래처코드")
    private String cusCde;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "적요")
    private String description;

    @Schema(description = "작성자명")
    private String empName;

    @Schema(description = "사업부")
    private String dvs;

    @Schema(description = "기지급액")
    private BigDecimal paidAmount;

    @Schema(description = "선급정산")
    private BigDecimal appliedAmount;

    @Schema(description = "상태")
    private String status;

    @Schema(description = "GW상태")
    private String gwStatus;

    @Schema(description = "통화포맷")
    private String currFormat;

    @Schema(description = "전표승인여부")
    private String invApproveYn;

    @Schema(description = "전기여부")
    private String exptnTgt;

    @Schema(description = "지결회사코드")
    private String mkOfficeId;

    @Schema(description = "지결부서")
    private String mkDeptPayCertf;

    @Schema(description = "지결작성일자")
    private String mkDatePayCertf;

    @Schema(description = "지결순번")
    private Long serPayCertf;

    @Schema(description = "지결승인일자")
    private String payCertfAckDate;

    @Schema(description = "전표회사코드")
    private String bltOfficeId;

    @Schema(description = "전표부서")
    private String bltDeptAckSlp;

    @Schema(description = "전표일자")
    private String bltDateAckSlp;

    @Schema(description = "전표순번")
    private Integer serAckSlp;

    @Schema(description = "세무적요")
    private String taxRemark;
}
