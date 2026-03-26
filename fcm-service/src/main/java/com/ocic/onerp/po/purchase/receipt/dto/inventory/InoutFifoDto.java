/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InoutFifoDto.java
 * 설명        : 선입선출(INOUT_FIFO) DTO
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.dto.inventory;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 선입선출 DTO
 */
@Getter
@Setter
@ToString
public class InoutFifoDto {

    /** FIFO ID */
    private Long fifoId;

    /** 입출고일자 (YYYYMMDD) */
    private String rapDate;

    /** 입출고 구분 (I=입고, O=출고) */
    private String rapType;

    /** 입출고 번호 */
    private String rapNo;

    /** 입출고 순번 */
    private Integer rapSeq;

    /** 품목코드 */
    private String matcode;

    /** 수량 */
    private BigDecimal qty;

    /** 단가 */
    private BigDecimal price;

    /** 금액 */
    private BigDecimal amt;

    /** B/L 번호 (NOT NULL 주의!) */
    private String blNo;

    /** 거래처번호 */
    private String custno;

    /** 현재고 수량 */
    private BigDecimal onHandQty;

    /** 소스 ID (입고상세 ID) */
    private Long rSourceId;

    /** 소스 번호 */
    private String rSourceNo;

    /** 소스 순번 */
    private Integer rSourceSeq;

    /** 입고 열량 */
    private BigDecimal kcalIn;

    /** 출고 열량 */
    private BigDecimal kcalOut;

    /** 출고 열량 일자 */
    private String kcalOutDate;

    /** 시작일자 */
    private String startDate;

    /** 종료일자 */
    private String lastDate;

    /** 사용자 ID */
    private String userId;

    /** 터미널 ID */
    private String terminalId;

    /** 화면 ID */
    private String winId;

    /** 트랜잭션 일자 */
    private String tDate;
}
