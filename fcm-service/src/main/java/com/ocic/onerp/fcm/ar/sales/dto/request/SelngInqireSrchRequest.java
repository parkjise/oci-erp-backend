/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SelngInqireSrchListRequest.java (fcm-service)
 * 설명        : 매출내역 조회 검색 조건건 DTO
 * 변경이력    :
 * - 2026.01.07 : 고은서 (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출내역 조회 검색 조건 DTO")
public class SelngInqireSrchRequest {
    
    @Schema(description = "사업장 ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "매출일자 시작")
    @NotBlank(message = "매출일자 시작은 필수입니다")
    private String asSaleDateFr;

    @Schema(description = "매출일자 종료")
    @NotBlank(message = "매출일자 종료는 필수입니다")
    private String asSaleDateTo;

    @Schema(description = "사업장 ID", example = "")
    private String asOrgId;

    @Schema(description = "매출부서", example = "")
    private String asSaleDept;

    @Schema(description = "매출 구분", example = "")
    private String asSalesType;

    @Schema(description = "거래처 코드", example = "")
    private String asCustno;

    @Schema(description = "세금계산서 발행처 코드", example = "")
    private String asBillCustno;

    @Schema(description = "배송처 코드", example = "")
    private String asShipCustno;

    @Schema(description = "지급처 코드", example = "")
    private String asPayCustno;

    @Schema(description = "미수금 여부", example = "")
    private String asRemainYn;

    @Schema(description = "Invoice Type", example = "")
    private String asInvoiceType;

    @Schema(description = "채널1", example = "")
    private String asChannel1;

    @Schema(description = "오더타입", example = "")
    private String asOrdType;

    @Schema(description = "매출 유형", example = "")
    private String asTransType;

    @Schema(description = "화폐단위", example = "")
    private String asCurr;

    @Schema(description = "종사업장 코드", example = "")
    private String asParCustno;

    @Schema(description = "주문번호", example = "")
    private String asOrdNo;

    @Schema(description = "매출번호", example = "")
    private String asSalesNo;

    @Schema(description = "주문 순번", example = "")
    private String asOrdSeq;
}
