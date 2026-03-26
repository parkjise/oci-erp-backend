/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SalesSlipCreatData.java (fcm-service)
 * 설명        : 매출전표 생성 저장 데이터 DTO
 * 변경이력    :
 * - 2026.01.07 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "매출전표 생성 저장 데이터")
public class SalesSlipCreatData {

  @Schema(description = "행 상태 (U: 수정)", example = "U")
  @NotNull(message = "행 상태는 필수입니다")
  private String rowStatus;

  @Schema(description = "출하 순번 ID (PK)", example = "123")
  @NotNull(message = "출하 순번 ID는 필수입니다")
  private Long shipSeqId;

  @Schema(description = "출하지 거래처 코드", example = "C001")
  private String shipCustno;

  @Schema(description = "출하지명", example = "서울 본사")
  private String shipName;

  @Schema(description = "출하지 주소", example = "서울시 강남구")
  private String shipAddr;

  @Schema(description = "판매 유형", example = "11")
  private String saleType;

  @Schema(description = "주문 유형", example = "10")
  private String ordType;

  @Schema(description = "거래 유형", example = "1001")
  private String trxType;

  @Schema(description = "통화", example = "KRW")
  private String currency;

  @Schema(description = "주문 단가", example = "10000")
  private BigDecimal ordPrice;

  @Schema(description = "판매 금액", example = "100000")
  private BigDecimal saleAmt;

  @Schema(description = "판매 부가세", example = "10000")
  private BigDecimal saleVat;

  @Schema(description = "주문 부가세", example = "10000")
  private BigDecimal ordVat;

  @Schema(description = "부가세 유형", example = "71")
  private String vatType;

  @Schema(description = "매출일자", example = "20260107")
  private String saleDate;

  @Schema(description = "문서 ID", example = "12345")
  private Long docId1;

  @Schema(description = "주문부서", example = "D001")
  private String ordDept;

  @Schema(description = "주문담당자 ID", example = "E001")
  private String ordEmpyId;

  @Schema(description = "환율 유형", example = "Daily Rate")
  private String exchgType;

  @Schema(description = "환율 일자", example = "20260107")
  private String exchgDate;

  @Schema(description = "환율", example = "1350.5")
  private BigDecimal exchgRate;

  @Schema(description = "수금 조건", example = "NET30")
  private String paymentTerms;

  @Schema(description = "최종 수정자 (서버에서 설정)")
  private String lastUpdatedBy;

  @Schema(description = "최종 수정일 (서버에서 설정)")
  private String lastUpdateDate;
}

