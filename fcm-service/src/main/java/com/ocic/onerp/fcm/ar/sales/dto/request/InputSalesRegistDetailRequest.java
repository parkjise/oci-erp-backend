/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistDetailRequest.java (fcm-service)
 * 설명        : 입력매출 등록 상세 요청 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 등록 상세 요청")
public class InputSalesRegistDetailRequest {

    @Schema(description = "매출 상세 ID")
    private Long slsDtlId;

    @Schema(description = "매출 마스터 ID")
    private Long slsMstId;

    @Schema(description = "회계전표 ID")
    private Long accSlpId;

    @Schema(description = "사업장 ID")
    private String orgId;

    @Schema(description = "품목구분")
    private String matKind;

    @Schema(description = "품목코드")
    private String matcode;

    @Schema(description = "품목명")
    private String matname;

    @Schema(description = "품목군 코드")
    private String attribute4;

    @Schema(description = "품목군명")
    private String itmgrp2Nme;

    @Schema(description = "귀속부서 코드")
    private String attribute8;

    @Schema(description = "귀속부서명")
    private String salesDeptName;

    @NotBlank(message = "적요는 필수입니다")
    @Schema(description = "적요", requiredMode = Schema.RequiredMode.REQUIRED)
    private String description;

    @Schema(description = "단위")
    private String itemUnit;

    @Schema(description = "수량")
    private BigDecimal itemQty;

    @Schema(description = "단가")
    private BigDecimal itemPrice;

    @Schema(description = "통화")
    private String curr;

    @NotNull(message = "공급가액은 필수입니다")
    @Schema(description = "공급가액 (통화)", requiredMode = Schema.RequiredMode.REQUIRED)
    private BigDecimal itemAmt;

    @Schema(description = "VAT 코드")
    private String vatCode;

    @Schema(description = "VAT명")
    private String vatName;

    @Schema(description = "VAT 비율")
    private BigDecimal vatRate;

    @Schema(description = "부가세액 (통화)")
    private BigDecimal vatAmt;

    @NotBlank(message = "매출계정은 필수입니다")
    @Schema(description = "매출계정 코드", requiredMode = Schema.RequiredMode.REQUIRED)
    private String itemAcctCode;

    @Schema(description = "매출계정명")
    private String itemAcctName;

    @Schema(description = "공급가액 (원화)")
    private BigDecimal itemAmtKr;

    @Schema(description = "부가세 계정코드")
    private String vatAcctCode;

    @Schema(description = "부가세 계정명")
    private String vatAcctName;

    @Schema(description = "부가세액 (원화)")
    private BigDecimal vatAmtKr;

    @Schema(description = "메모")
    private String attribute1;

    @Schema(description = "운송수단")
    private String attribute2;

    @Schema(description = "창고")
    private String attribute3;

    @Schema(description = "예비5")
    private String attribute5;

    @Schema(description = "예비6")
    private String attribute6;

    @Schema(description = "예비7 (수출면장번호)")
    private String attribute7;

    @Schema(description = "예비9")
    private String attribute9;

    @Schema(description = "예비10")
    private String attribute10;

    @Schema(description = "선적일 (YYYYMMDD)")
    private String shipDate;

    @Schema(description = "배송처 ID (SHIP_ID)")
    private String shipId;

    @Schema(description = "최종 사용자 (END_USER)")
    private String endUser;

    @Schema(description = "오더번호")
    private String ordNo;

    @Schema(description = "오더순번")
    private String ordSeq;

    @Schema(description = "환율구분")
    private String exRateType;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "차변/대변 구분")
    private String drCrType;

    @Schema(description = "할인액 (통화)")
    private BigDecimal discount;

    @Schema(description = "할인액 (원화)")
    private BigDecimal discountKr;

    @Schema(description = "채널1")
    private String channel1;

    @Schema(description = "채널2")
    private String channel2;

    @Schema(description = "채널3")
    private String channel3;

    @Schema(description = "통화 소수점")
    private Integer eCurrDeci;

    @Schema(description = "통화 포맷")
    private String eCurrFormat;

    @Schema(description = "기준통화")
    private String gCurr;

    @Schema(description = "기준통화 소수점")
    private Integer gCurrDeci;

    @Schema(description = "기준통화 포맷")
    private String gCurrFormat;

    @Schema(description = "회계일자 (YYYYMMDD)")
    private String glDate;

    @Schema(description = "완료여부")
    private String complete;

    @Schema(description = "결재상태")
    private String appStatus;

    @Schema(description = "작업일자")
    private String wrkDate;

    @Schema(description = "사용자 ID")
    private String userId;

    @Schema(description = "행 상태 (C:생성, U:수정, D:삭제)")
    private String rowStatus;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "수정자")
    private String lastUpdatedBy;

    @Schema(description = "수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램 ID")
    private String programId;

    @Schema(description = "터미널 ID")
    private String terminalId;
}
