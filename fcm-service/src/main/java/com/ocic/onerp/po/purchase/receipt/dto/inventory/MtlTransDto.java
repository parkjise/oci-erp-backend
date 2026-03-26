/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtlTransDto.java
 * 설명        : 수불 내역(MTL_TRANS) DTO
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.inventory;

import java.math.BigDecimal;
import java.util.Date;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 수불 내역 DTO
 */
@Getter
@Setter
@ToString
public class MtlTransDto {

    /** 수불 ID */
    private Long mtlTransId;

    /** 회사 ID */
    private String officeId;

    /** 사업장 ID */
    private String orgId;

    /** 트랜잭션 유형 ID (111=구매입고) */
    private String tTypeId;

    /** 트랜잭션 일자 */
    private Date tDate;

    /** 트랜잭션 번호 */
    private String tNo;

    /** 트랜잭션 순번 */
    private Integer tSeq;

    /** 순번 */
    private Integer seq;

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

    /** 비고 */
    private String remark;

    /** 부서코드 */
    private String deptCode;

    /** 트랜잭션 소스 유형 ID */
    private String tSourceTypeId;

    /** 생성자 */
    private String createdBy;

    /** 생성일시 */
    private Date creationDate;

    /** 수정자 */
    private String lastUpdatedBy;

    /** 수정일시 */
    private Date lastUpdateDate;

    /** 프로그램 ID */
    private String programId;

    /** 터미널 ID */
    private String terminalId;

    /** 소스 ID (입고상세 ID) */
    private Long sourceId;

    /** 소스 헤더 ID (입고헤더 ID) */
    private Long sourceHId;
}
