/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmCreditListResponse.java (fcm-service)
 * 설명        : 매출 확정 Credit 리스트 조회 응답 DTO
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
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
@Schema(description = "매출 확정 Credit 리스트 조회 응답")
public class SalesConfirmCreditListResponse {

    @Schema(description = "체크")
    private String chk;
    
    @Schema(description = "AR 이관 여부")
    private String arYn;
    
    @Schema(description = "출하 ID")
    private Long shipId;
    
    @Schema(description = "출하번호")
    private String shipNo;
    
    @Schema(description = "출하 시퀀스 ID")
    private Long shipSeqId;
    
    @Schema(description = "주문 시퀀스 ID")
    private Long saordSeqId;
    
    @Schema(description = "주문 ID")
    private Long saordId;
    
    @Schema(description = "법인코드")
    private String officeId;
    
    @Schema(description = "사업장 코드")
    private String orgId;
    
    @Schema(description = "거래처 코드")
    private String custno;
    
    @Schema(description = "거래처명")
    private String custname;
    
    @Schema(description = "주소")
    private String addr;
    
    @Schema(description = "배송처 코드")
    private String shipCustno;
    
    @Schema(description = "배송처명")
    private String shipName;
    
    @Schema(description = "배송 주소")
    private String shipAddr;
    
    @Schema(description = "주문일자")
    private String ordDate;
    
    @Schema(description = "수금예정일 (YYYYMMDD)")
    private String dueDate;
    
    @Schema(description = "주문번호")
    private String ordNo;
    
    @Schema(description = "주문 시퀀스")
    private String ordSeq;
    
    @Schema(description = "매출 타입")
    private String saleType;
    
    @Schema(description = "주문 유형")
    private String ordType;
    
    @Schema(description = "거래 유형")
    private String trxType;
    
    @Schema(description = "거래 유형명")
    private String trxTypeName;
    
    @Schema(description = "자재코드")
    private String matcode;
    
    @Schema(description = "자재명")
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
    
    @Schema(description = "재고 수량")
    private BigDecimal invQty;
    
    @Schema(description = "매출 수량")
    private BigDecimal saleQty;
    
    @Schema(description = "통화")
    private String currency;
    
    @Schema(description = "주문 단가")
    private BigDecimal ordPrice;
    
    @Schema(description = "매출 금액")
    private BigDecimal saleAmt;
    
    @Schema(description = "매출 금액 (원화)")
    private BigDecimal saleAmtKrw;
    
    @Schema(description = "매출 부가세")
    private BigDecimal saleVat;
    
    @Schema(description = "매출 부가세 (원화)")
    private BigDecimal saleVatKrw;
    
    @Schema(description = "주문 부가세")
    private BigDecimal ordVat;
    
    @Schema(description = "부가세 타입")
    private String vatType;
    
    @Schema(description = "출하일자")
    private String shipDate;
    
    @Schema(description = "거래일자 (YYYYMMDD)")
    private String transDate;
    
    @Schema(description = "매출일자 (YYYYMMDD)")
    private String saleDate;
    
    @Schema(description = "비고")
    private String rem;
    
    @Schema(description = "상태")
    private String status;
    
    @Schema(description = "FOB")
    private String fob;
    
    @Schema(description = "최종 수정자")
    private String lastUpdatedBy;
    
    @Schema(description = "최종 수정일")
    private String lastUpdateDate;
    
    @Schema(description = "생성자")
    private String creator;
    
    @Schema(description = "최종 수정자명")
    private String lastUpdatedName;
    
    @Schema(description = "허용 오차")
    private BigDecimal tolerance;
    
    @Schema(description = "문서 ID 1")
    private Long docId1;
    
    @Schema(description = "주문 부서")
    private String ordDept;
    
    @Schema(description = "주문 사원 ID")
    private String ordEmpyId;
    
    @Schema(description = "주문 사원명")
    private String ordEmpyName;
    
    @Schema(description = "품목 그룹명")
    private String itemGroupName;
    
    @Schema(description = "품목 부품명")
    private String itemPartName;
    
    @Schema(description = "매출번호")
    private String salesNo;
    
    @Schema(description = "매출 마스터 ID")
    private Long slsMstId;
    
    @Schema(description = "환율 타입")
    private String exchgType;
    
    @Schema(description = "환율일자 (YYYYMMDD)")
    private String exchgDate;
    
    @Schema(description = "환율")
    private BigDecimal exchgRate;
    
    @Schema(description = "결제조건")
    private String paymentTerms;
    
    @Schema(description = "상태 코드")
    private String cdStatus;
    
    @Schema(description = "세율")
    private BigDecimal taxRate;
    
    @Schema(description = "승인 상태명")
    private String appStatusName;
}
