/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatItemResponse.java (fcm-service)
 * 설명        : 매출부가세 상세(품목) 응답 DTO
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 상세(품목) 응답 DTO")
public class SalesVatItemResponse {

    @Schema(description = "부가세번호 (FK)")
    private String vatNumber;

    @Schema(description = "라인번호 (PK)")
    private Integer lineNum;

    @Schema(description = "품목코드")
    private String matCode;

    @Schema(description = "품목명")
    private String matName;

    @Schema(description = "품목코드 품목명")
    private String matNameOrg;

    @Schema(description = "단위")
    private String matUom;

    @Schema(description = "매출일자")
    private String mdDate;

    @Schema(description = "단가")
    private BigDecimal unitPrice;

    @Schema(description = "수량")
    private BigDecimal itemQty;

    @Schema(description = "공급가액")
    private BigDecimal supAmt;

    @Schema(description = "부가세액")
    private BigDecimal vatAmt;

    @Schema(description = "합계금액 (조회용)")
    private BigDecimal totAmt;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "외화 공급가액")
    private BigDecimal frSupAmt;

    @Schema(description = "외화금액 (조회용)")
    private BigDecimal sumFrSupAmt;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "수출서류번호")
    private String attribute3;

    @Schema(description = "속성1")
    private String attribute1;

    @Schema(description = "속성2")
    private String attribute2;

    @Schema(description = "속성4")
    private String attribute4;

    @Schema(description = "속성5")
    private String attribute5;

    @Schema(description = "속성6")
    private String attribute6;

    @Schema(description = "속성7")
    private String attribute7;

    @Schema(description = "속성8")
    private String attribute8;

    @Schema(description = "속성9")
    private String attribute9;

    @Schema(description = "속성10")
    private String attribute10;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "단말기ID")
    private String terminalId;
}
