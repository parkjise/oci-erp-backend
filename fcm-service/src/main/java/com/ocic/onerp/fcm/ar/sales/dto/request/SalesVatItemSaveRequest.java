/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatItemSaveRequest.java (fcm-service)
 * 설명        : 매출부가세 상세(품목) 저장 요청 DTO (C/U/D 래퍼)
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "매출부가세 상세(품목) 저장 요청 DTO")
public class SalesVatItemSaveRequest {

    @Valid
    @NotNull
    @Schema(description = "매출부가세 상세 목록")
    private List<SalesVatItemRequest> items;

    /** 매출부가세 상세 개별 행 */
    @Getter
    @Setter
    @ToString
    @NoArgsConstructor
    @AllArgsConstructor
    @Schema(description = "매출부가세 상세 행 요청 DTO")
    public static class SalesVatItemRequest {

        @Schema(description = "행상태 (C/U/D)")
        private String rowStatus;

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

        @Schema(description = "속성1~10")
        private String attribute1;
        private String attribute2;
        private String attribute3;
        private String attribute4;
        private String attribute5;
        private String attribute6;
        private String attribute7;
        private String attribute8;
        private String attribute9;
        private String attribute10;

        @Schema(description = "생성자")
        private String createdBy;

        @Schema(description = "최종수정자")
        private String lastUpdatedBy;

        @Schema(description = "프로그램ID")
        private String programId;

        @Schema(description = "단말기ID")
        private String terminalId;
    }
}
