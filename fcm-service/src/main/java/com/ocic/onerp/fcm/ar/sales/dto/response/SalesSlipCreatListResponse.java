/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipCreatListResponse.java (fcm-service)
 * 설명        : 매출전표 생성 목록 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "매출전표 생성 목록 조회 응답")
public class SalesSlipCreatListResponse {

  @Schema(description = "체크박스", example = "N")
  private String chk;

  @Schema(description = "이관 여부", example = "미이관")
  private String arYn;

  @Schema(description = "출하 ID")
  private Long shipId;

  @Schema(description = "출하번호")
  private String shipNo;

  @Schema(description = "출하 순번 ID")
  private Long shipSeqId;

  @Schema(description = "주문 순번 ID")
  private Long saordSeqId;

  @Schema(description = "주문 ID")
  private Long saordId;

  @Schema(description = "사업장 ID")
  private String officeId;

  @Schema(description = "조직 ID")
  private String orgId;

  @Schema(description = "거래처 코드")
  private String custno;

  @Schema(description = "거래처명")
  private String custname;

  @Schema(description = "거래처 주소")
  private String addr;

  @Schema(description = "도착지 거래처 코드")
  private String shipCustno;

  @Schema(description = "도착지명")
  private String shipName;

  @Schema(description = "도착지 주소")
  private String shipAddr;

  @Schema(description = "주문일자")
  private String ordDate;

  @Schema(description = "납기일자")
  private String dueDate;

  @Schema(description = "주문번호")
  private String ordNo;

  @Schema(description = "주문 순번")
  private Integer ordSeq;

  @Schema(description = "판매 유형")
  private String saleType;

  @Schema(description = "주문 유형")
  private String ordType;

  @Schema(description = "거래 유형")
  private String trxType;

  @Schema(description = "거래 유형명")
  private String trxTypeName;

  @Schema(description = "품목 코드")
  private String matcode;

  @Schema(description = "품목명")
  private String matname;

  @Schema(description = "단위")
  private String uom;

  @Schema(description = "주문 수량")
  private BigDecimal ordQty;

  @Schema(description = "출하 수량")
  private BigDecimal shipQty;

  @Schema(description = "적재 수량")
  private BigDecimal loadQty;

  @Schema(description = "도착 수량")
  private BigDecimal arriveQty;

  @Schema(description = "송장 수량")
  private BigDecimal invQty;

  @Schema(description = "판매 수량")
  private BigDecimal saleQty;

  @Schema(description = "통화")
  private String currency;

  @Schema(description = "주문 단가")
  private BigDecimal ordPrice;

  @Schema(description = "판매 금액")
  private BigDecimal saleAmt;

  @Schema(description = "판매 금액 (원화)")
  private BigDecimal saleAmtKrw;

  @Schema(description = "주문 부가세")
  private BigDecimal ordVat;

  @Schema(description = "판매 부가세")
  private BigDecimal saleVat;

  @Schema(description = "판매 부가세 (원화)")
  private BigDecimal saleVatKrw;

  @Schema(description = "부가세 유형")
  private String vatType;

  @Schema(description = "세율")
  private BigDecimal taxRate;

  @Schema(description = "출하일자")
  private String shipDate;

  @Schema(description = "거래일자")
  private String transDate;

  @Schema(description = "매출일자")
  private String saleDate;

  @Schema(description = "비고")
  private String rem;

  @Schema(description = "상태")
  private String status;

  @Schema(description = "FOB")
  private String fob;

  @Schema(description = "수정자 ID")
  private String lastUpdatedBy;

  @Schema(description = "수정일시")
  private String lastUpdateDate;

  @Schema(description = "생성자명")
  private String creator;

  @Schema(description = "수정자명")
  private String lastUpdatedName;

  @Schema(description = "공차")
  private BigDecimal tolerance;

  @Schema(description = "문서 ID")
  private Long docId1;

  @Schema(description = "주문부서")
  private String ordDept;

  @Schema(description = "주문담당자 ID")
  private String ordEmpyId;

  @Schema(description = "주문담당자명")
  private String ordEmpyName;

  @Schema(description = "품목 그룹명")
  private String itemGroupName;

  @Schema(description = "품목 파트명")
  private String itemPartName;

  @Schema(description = "매출전표 번호")
  private String salesNo;

  @Schema(description = "매출전표 ID")
  private Long slsMstId;

  @Schema(description = "환율 유형")
  private String exchgType;

  @Schema(description = "환율 일자")
  private String exchgDate;

  @Schema(description = "환율")
  private BigDecimal exchgRate;

  @Schema(description = "수금 조건")
  private String paymentTerms;

  @Schema(description = "전자결재 상태")
  private String cdStatus;

  @Schema(description = "전자결재 상태명")
  private String appStatusName;

  @Schema(description = "주문 금액")
  private BigDecimal ordAmt;
}

