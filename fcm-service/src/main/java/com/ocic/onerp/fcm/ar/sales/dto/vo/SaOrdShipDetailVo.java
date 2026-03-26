/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SaOrdShipDetailVo.java (fcm-service)
 * 설명        : apps.saordshp_v 뷰 상세(품목별) 조회 결과 VO
 *              P_CRT_SALES_INV 프로시저의 c_shp_d 커서에 해당
 * 변경이력    :
 * - 2026.02.12 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class SaOrdShipDetailVo {

  // 기본 정보
  private String officeId;
  private String orgId;
  private String subOrgId;

  // 주문 정보
  private String ordNo;
  private String ordSeq;
  private String custno;
  private String billCustno;
  private String shipCustno;
  private String shipDate;
  private String ordType;
  private String ordKind;
  private String curUnit;
  private String exchgType;
  private BigDecimal exchgRate;
  private String vatType;
  private String salesPerson;
  private String ordUnit;

  // 품목 정보
  private String matcode;
  private String matname;
  private BigDecimal shipPrice;

  // 거래유형/계정코드
  private String transType;
  private String recAccCde;
  private String revAccCde;
  private String vatAccCde;

  // 창고/기타
  private String warehCd;
  private String ysale;

  // 수량/금액
  private BigDecimal ordQty;
  private BigDecimal revAmtF;
  private BigDecimal revAmt;
  private BigDecimal vatAmtF;
  private BigDecimal vatAmt;

  // 비고
  private String rem1;
  private String saleRem;
  private String contractNo;

  // Free Goods
  private BigDecimal fgQty;

  // 출하 정보
  private String shipNo;
  private String shipSeq;
  private Long shipId;
  private Long shipSeqId;

  // 기타
  private String ciNo;
  private String custPoNo;
  private String onBoardDate;
  private String endUser;
}
