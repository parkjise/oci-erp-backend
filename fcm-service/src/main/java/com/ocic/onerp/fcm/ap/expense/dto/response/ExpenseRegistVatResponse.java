/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistVatResponse.java (fcm-service)
 * 설명        : 지출결의 등록 부가세 응답 DTO
 * 변경이력    :
 * - 2026.01.21 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.dto.response;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지출결의 등록 부가세 응답 DTO")
public class ExpenseRegistVatResponse {

    @Schema(description = "사업장 ID")
    private String mkOfficeId;

    @Schema(description = "지급증빙 부서")
    private String mkDeptPayCertf;

    @Schema(description = "지급증빙 일자")
    private String mkDatePayCertf;

    @Schema(description = "지급증빙 일련번호")
    private String serPayCertf;

    @Schema(description = "순번")
    private Integer seqPayCertf;

    @Schema(description = "차대구분")
    private String drCrType;

    @Schema(description = "관련 계정코드")
    private String relAccCode;

    @Schema(description = "관련 계정 보조코드")
    private String relAccSubCode;

    @Schema(description = "관련 계정 보조명")
    private String relAccSubNm;

    @Schema(description = "관련 금액")
    private BigDecimal relValue;

    @Schema(description = "부가세")
    private BigDecimal vat;

    @Schema(description = "계산서 소속부서")
    private String billPssnDept;

    @Schema(description = "거래처 번호")
    private String custno;

    @Schema(description = "상호")
    private String firmName;

    @Schema(description = "대표자명")
    private String prstName;

    @Schema(description = "회사 주소")
    private String coAddr;

    @Schema(description = "계산서 발행일자")
    private String cntBilIssueDate;

    @Schema(description = "계산서 유형")
    private String cntBilType;

    @Schema(description = "부가세 유형")
    private String vatType;

    @Schema(description = "단가")
    private BigDecimal prc;

    @Schema(description = "수량")
    private BigDecimal qty;

    @Schema(description = "금액")
    private BigDecimal amt;

    @Schema(description = "사업자등록번호")
    private String vatNumber;

    @Schema(description = "전자여부")
    private String elecYn;

    @Schema(description = "불공제")
    private String nonDeduct;

    @Schema(description = "자산여부")
    private String assetYn;

    @Schema(description = "자산 사유")
    private String assetReason;

    @Schema(description = "불공제 사유")
    private String exDeductReason;

    @Schema(description = "송장 ID")
    private String invoiceId;

    @Schema(description = "송장 라인 ID")
    private String invoiceLineId;

    @Schema(description = "조직 ID")
    private String orgId;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "이관 여부")
    private String transYn;

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)")
    private String rowStatus;
}
