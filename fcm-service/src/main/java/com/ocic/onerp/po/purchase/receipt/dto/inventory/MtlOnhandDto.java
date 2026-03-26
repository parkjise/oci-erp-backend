/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtlOnhandDto.java
 * 설명        : 현재고(MTL_ONHAND) DTO
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.inventory;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 현재고 DTO
 */
@Getter
@Setter
@ToString
public class MtlOnhandDto {

    /** 회사 ID */
    private String officeId;

    /** 사업장 ID */
    private String orgId;

    /** 품목코드 */
    private String matcode;

    /** 창고 */
    private String subinv;

    /** LOT 번호 */
    private String lotNo;

    /** 저장위치 */
    private String locNo;

    /** 시리얼 번호 */
    private String serNo;

    /** 수량 */
    private BigDecimal qty;

    /** 생성자 */
    private String createdBy;

    /** 수정자 */
    private String lastUpdatedBy;

    /** 터미널 ID */
    private String terminalId;

    /** 프로그램 ID */
    private String programId;
}
