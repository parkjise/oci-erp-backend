/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeRegistResponse.java
 * 설명        : 거래유형 등록 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "거래유형 등록 목록 응답 DTO")
public class TransTypeRegistResponse {

    @Schema(description = "거래ID")
    private String transactionId;

    @Schema(description = "사업장ID")
    private String officeId;

    @Schema(description = "타입명")
    private String typeName;

    @Schema(description = "타입 영문명")
    private String typeNameEng;

    @Schema(description = "조회순")
    private String seq;

    @Schema(description = "판매유형코드")
    private String saleTypeCode;

    @Schema(description = "판매유형명")
    private String saleTypeName;

    @Schema(description = "판매구분코드")
    private String ordTypeCode;

    @Schema(description = "판매구분명")
    private String ordTypeName;

    @Schema(description = "제/상품구분코드")
    private String ordKindCode;

    @Schema(description = "제/상품구분명")
    private String ordKindName;

    @Schema(description = "SUB_TYPE")
    private String subType;

    @Schema(description = "SUB_TYPE_NAME")
    private String subTypeName;

    @Schema(description = "매출계정코드")
    private String accCode;

    @Schema(description = "매출계정명")
    private String accName;

    @Schema(description = "매출원가계정코드")
    private String accCodeFor;

    @Schema(description = "매출원가계정명")
    private String accFrName;

    @Schema(description = "매출채권계정코드")
    private String recAccCode;

    @Schema(description = "매출채권계정명")
    private String recAccName;

    @Schema(description = "부가세코드")
    private String taxCode;

    @Schema(description = "부가세타입")
    private String taxType;

    @Schema(description = "ASSET_DIV_NO")
    private String assetDivNo;

    @Schema(description = "CREDIT_TYPE")
    private String creditType;

    @Schema(description = "SALE_INTERFACE_YN")
    private String saleInterfaceYn;

    @Schema(description = "통화")
    private String curUnit;

    @Schema(description = "ORD_TYPE_GRP")
    private String ordTypeGrp;

    @Schema(description = "T_CODE")
    private String tCode;

    @Schema(description = "TYPE_CODE")
    private String typeCode;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "수정자")
    private String lastUpdatedBy;

    @Schema(description = "수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "터미널ID")
    private String terminalId;

    @Schema(description = "TYPE_GROUP")
    private String typeGroup;

    @Schema(description = "사용여부")
    private String useYn;
}

