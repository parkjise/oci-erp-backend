/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistDetailResponse.java (fcm-service)
 * 설명        : 매출부가세 등록 상세(품목) 응답 DTO
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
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
@Schema(description = "매출부가세 등록 상세(품목) 응답 DTO")
public class SalesVatRegistDetailResponse {

    @Schema(description = "부가세번호 (FK)")
    private String vatNumber;

    @Schema(description = "라인번호 (PK)")
    private Integer lineNum;

    @Schema(description = "품목코드")
    private String matCode;

    @Schema(description = "품목명")
    private String matName;

    @Schema(description = "단위")
    private String matUom;

    @Schema(description = "매출일자")
    private String mdDate;

    @Schema(description = "매출일자 (DATE 타입)")
    private java.util.Date mdDateDatetime;

    @Schema(description = "단가")
    private BigDecimal unitPrice;

    @Schema(description = "수량")
    private BigDecimal itemQty;

    @Schema(description = "공급가액")
    private BigDecimal supAmt;

    @Schema(description = "부가세액")
    private BigDecimal vatAmt;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "환율")
    private BigDecimal exRate;

    @Schema(description = "외화 공급가액")
    private BigDecimal frSupAmt;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일시")
    private String lastUpdateDate;

    @Schema(description = "행상태 (C/U/D)")
    private String rowStatus;
}
