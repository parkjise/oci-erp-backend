/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SaOrdShipVo.java (fcm-service)
 * 설명        : apps.saordshp_v 뷰 조회 결과 VO
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
public class SaOrdShipVo {

  // 기본 정보
  private String officeId;
  private String orgId;
  private String subOrgId;
  private Long docId;
  private String salesDate;
  private String ordNo;
  private String shipId;

  // 거래처 정보
  private String custno;
  private String billCustno;
  private String shipCustno;

  // 주문 정보
  private String ordType;
  private String ordKind;
  private String curUnit;
  private String exchgType;
  private BigDecimal exchgRate;
  private String vatType;

  // 담당자/부서 정보
  private String salesPerson;
  private String recDept;
  private String dvs;

  // 채널 정보
  private String channel;
  private String transType;
  private String recAccCde;
  private String channel2;
  private String channel3;
  private String vatKind;

  // 금액 정보
  private BigDecimal revAmtF;
  private BigDecimal revAmt;
  private BigDecimal vatAmtF;
  private BigDecimal vatAmt;

  // 쇼핑몰 관련 금액
  private BigDecimal itemSaveMoney;
  private BigDecimal itemCoupon;
  private BigDecimal itemPoint;
  private BigDecimal itemDelivery;

  // 기타 정보
  private String saleRem;
  private String contractNo;
  private String revQty;
  private String transGroupType;
  private String inputGb;
  private String inputGubun;
  private String inputGubunAbbrv;
  private String lcNo;
  private String ciNo;
  private String custPoNo;
  private String onBoardDate;
  private String userId;

  // 추가 정보 (P_CRT_SALES_INV 프로시저 변환용)
  private String custnm;
  private String matname;
  private BigDecimal ordQty;
  private BigDecimal ordPrice;
}

