/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SelngSlipInqireListResponse.java (fcm-service)
 * 설명        : 매출전표 조회 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.XX : 최초 작성
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출전표 조회 목록 응답 DTO")
public class SelngSlipInqireListResponse {
  
  @Schema(description = "체크박스", example = "N")
  private String chk;
  
  @Schema(description = "이관여부", example = "이관")
  private String arYn;
  
  @Schema(description = "출하ID")
  private String shipId;
  
  @Schema(description = "출하번호")
  private String shipNo;
  
  @Schema(description = "출하순번ID")
  private String shipSeqId;
  
  @Schema(description = "주문순번ID")
  private String saordSeqId;
  
  @Schema(description = "주문ID")
  private String saordId;
  
  @Schema(description = "사무소ID")
  private String officeId;
  
  @Schema(description = "조직ID")
  private String orgId;
  
  @Schema(description = "거래처코드")
  private String custno;
  
  @Schema(description = "거래처명")
  private String custname;
  
  @Schema(description = "주소")
  private String addr;
  
  @Schema(description = "출하거래처코드")
  private String shipCustno;
  
  @Schema(description = "출하거래처명")
  private String shipName;
  
  @Schema(description = "출하주소")
  private String shipAddr;
  
  @Schema(description = "주문일자")
  private String ordDate;
  
  @Schema(description = "납기일자")
  private String dueDate;
  
  @Schema(description = "주문번호")
  private String ordNo;
  
  @Schema(description = "주문순번")
  private String ordSeq;
  
  @Schema(description = "매출구분")
  private String saleType;
  
  @Schema(description = "주문구분")
  private String ordType;
  
  @Schema(description = "거래구분")
  private String trxType;
  
  @Schema(description = "거래구분명")
  private String trxTypeName;
  
  @Schema(description = "품목코드")
  private String matcode;
  
  @Schema(description = "품목명")
  private String matname;
  
  @Schema(description = "단위")
  private String uom;
  
  @Schema(description = "주문수량")
  private BigDecimal ordQty;
  
  @Schema(description = "출하수량")
  private BigDecimal shipQty;
  
  @Schema(description = "적재수량")
  private BigDecimal loadQty;
  
  @Schema(description = "도착수량")
  private BigDecimal arriveQty;
  
  @Schema(description = "인도수량")
  private BigDecimal invQty;
  
  @Schema(description = "매출수량")
  private BigDecimal saleQty;
  
  @Schema(description = "통화")
  private String currency;
  
  @Schema(description = "주문단가")
  private BigDecimal ordPrice;
  
  @Schema(description = "매출금액")
  private BigDecimal saleAmt;
  
  @Schema(description = "주문부가세")
  private BigDecimal ordVat;
  
  @Schema(description = "부가세구분")
  private String vatType;
  
  @Schema(description = "출하일자")
  private String shipDate;
  
  @Schema(description = "이관일자")
  private String transDate;
  
  @Schema(description = "매출확정일")
  private String saleDate;
  
  @Schema(description = "비고")
  private String rem;
  
  @Schema(description = "상태")
  private String status;
  
  @Schema(description = "인도조건")
  private String fob;
  
  @Schema(description = "최종수정자")
  private String lastUpdatedBy;
  
  @Schema(description = "최종수정일시")
  private LocalDateTime lastUpdateDate;
  
  @Schema(description = "생성자")
  private String creator;
  
  @Schema(description = "허용오차")
  private BigDecimal tolerance;
  
  @Schema(description = "문서ID1")
  private String docId1;
  
  @Schema(description = "주문부서")
  private String ordDept;
  
  @Schema(description = "주문직원ID")
  private String ordEmpyId;
  
  @Schema(description = "주문직원명")
  private String ordEmpyName;
  
  @Schema(description = "품목그룹명")
  private String itemGroupName;
  
  @Schema(description = "품목부품명")
  private String itemPartName;
  
  @Schema(description = "매출전표번호")
  private String salesNo;
  
  @Schema(description = "환율구분")
  private String exchgType;
  
  @Schema(description = "환율일자")
  private String exchgDate;
  
  @Schema(description = "환율")
  private BigDecimal exchgRate;
}

