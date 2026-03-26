/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessDetailResponse.java
 * 설명        : 지급처리 상세 응답 DTO
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
@Schema(description = "지급처리 상세 응답")
public class PaymentProcessDetailResponse {

    @Schema(description = "지급 ID")
    private String paymentId;

    @Schema(description = "지급 송장 번호")
    private String apInvoiceNo;

    @Schema(description = "송장 거래처 번호")
    private String invCustNo;

    @Schema(description = "송장 거래처 명")
    private String invCusNme;

    @Schema(description = "송장 통화")
    private String invCurr;

    @Schema(description = "송장 환율 유형")
    private String invExType;

    @Schema(description = "송장 환율")
    private Double invExRate;

    @Schema(description = "송장 입력 금액")
    private Double invEntAmt;

    @Schema(description = "송장 원화 금액")
    private Double invAcctAmt;

    @Schema(description = "외환 차손익")
    private Double gainLossAmt;

    @Schema(description = "송장 계정 코드")
    private String invAccCode;

    @Schema(description = "송장 계정 명")
    private String invAccName;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "처리 부서")
    private String pssnDept;

    @Schema(description = "처리 부서 명")
    private String pssnDeptName;

    @Schema(description = "작성 부서")
    private String mkDept;

    @Schema(description = "작성 일자")
    private String mkDate;

    @Schema(description = "작성 순번")
    private Integer mkSer;

    @Schema(description = "작성 사업장")
    private String mkOfficeId;

    // ===================== 구소스 기준 추가 필드 =====================

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "작업 일자")
    private Date wrkDate;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "속성3")
    private String attribute3;

    @Schema(description = "속성4")
    private String attribute4;

    @Schema(description = "속성5")
    private String attribute5;

    @Schema(description = "속성6")
    private String attribute6;

    @Schema(description = "속성7")
    private String attribute7;

    @Schema(description = "속성8")
    private String attribute8;

    @Schema(description = "속성9")
    private String attribute9;

    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "평가 원화 금액")
    private Double evaluInvAcctAmt;

    @Schema(description = "평가 환율")
    private Double evaluExRate;

    @Schema(description = "평가 외환 차손익")
    private Double evaluGainLossAmt;

    @Schema(description = "GL 전표 번호")
    private String glSlipNo;

    @Schema(description = "전기 대상 여부")
    private String exptnTgt;

    @Schema(description = "승인 전표 부서")
    private String bltDeptAckSlp;

    @Schema(description = "승인 전표 일자")
    private String bltDateAckSlp;

    @Schema(description = "승인 전표 순번")
    private Integer serAckSlp;

    @Schema(description = "AP 송장 상태")
    private String apInvStatus;

    @Schema(description = "외화 통화 포맷")
    private String eCurrFormat;

    @Schema(description = "외화 소수점 자리수")
    private Integer eCurrDeci;

    @Schema(description = "기준 통화")
    private String gCurr;

    @Schema(description = "기준 통화 소수점 자리수")
    private Integer gCurrDeci;

    @Schema(description = "기준 통화 포맷")
    private String gCurrFormat;

    @Schema(description = "지급 조건")
    private String paymentTerms;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private Date creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private Date lastUpdateDate;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "단말기 ID")
    private String terminalId;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "구분")
    private String dvs;

    @Schema(description = "행 상태")
    private String rowStatus;
}
