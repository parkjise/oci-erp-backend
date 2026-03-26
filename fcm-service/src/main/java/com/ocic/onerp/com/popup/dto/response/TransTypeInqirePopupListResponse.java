/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeInqirePopupListResponse.java (fcm-service)
 * 설명        : 매출유형 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.21 : HwangJunsang (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출유형 조회 팝업 목록 응답 DTO")
public class TransTypeInqirePopupListResponse {

    @Schema(description = "순번", example = "1")
    private Integer seq;

    @Schema(description = "주문유형 (T_CODE)", example = "S01")
    private String ordType;

    @Schema(description = "유형코드 (TYPE_CODE)", example = "TYPE01")
    private String ordKind;

    @Schema(description = "유형명", example = "일반매출")
    private String typeName;

    @Schema(description = "주문유형코드", example = "ORD01")
    private String ordTypeCode;

    @Schema(description = "주문유형명", example = "일반주문")
    private String ordTypeName;

    @Schema(description = "품목유형 (ORD_KIND_CODE)", example = "ITEM01")
    private String itemType;

    @Schema(description = "품목종류명 (ORD_KIND_NAME)", example = "제품")
    private String itemKindName;

    @Schema(description = "유형그룹 (ORD_TYPE_GRP)", example = "GRP01")
    private String typeGroup;

    @Schema(description = "서브유형", example = "SUB01")
    private String subType;

    @Schema(description = "서브유형명", example = "서브유형1")
    private String subTypeName;

    @Schema(description = "계정코드", example = "1010")
    private String accCode;

    @Schema(description = "외화계정코드", example = "1011")
    private String accCodeFor;

    @Schema(description = "세금코드", example = "TAX01")
    private String taxCode;

    @Schema(description = "세금유형", example = "VAT")
    private String taxType;

    @Schema(description = "LCODE 여부", example = "")
    private String lcodeYn;

    @Schema(description = "원가센터", example = "")
    private String costCenter;

    @Schema(description = "자산구분번호", example = "ASSET01")
    private String assetDivNo;

    @Schema(description = "수취계정코드", example = "1020")
    private String recAccCode;

    @Schema(description = "계정명 (함수 결과)", example = "매출")
    private String accName;

    @Schema(description = "수취계정명 (함수 결과)", example = "외상매출금")
    private String recAccName;

    @Schema(description = "외화계정명 (함수 결과)", example = "외화매출")
    private String forAccName;

    @Schema(description = "세금명 (함수 결과)", example = "부가세")
    private String taxName;

    @Schema(description = "거래ID (TO_CHAR 결과)", example = "1001")
    private String transactionId;

    @Schema(description = "완제품그룹옵션", example = "2")
    private String finGdsGrpOpt;
}
