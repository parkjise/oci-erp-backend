package com.ocic.onerp.com.popup.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "세금계산서 조회 팝업 응답 (품목)")
public class TaxbilInqirePopupItemResponse {

    @Schema(description = "품목 일자")
    private String itemDate;

    @Schema(description = "품목 월")
    private String itemMonth;

    @Schema(description = "품목 일")
    private String itemDay;

    @Schema(description = "품목명")
    private String itemName;

    @Schema(description = "규격")
    private String itemSpec;

    @Schema(description = "수량")
    private BigDecimal itemQty;

    @Schema(description = "단가")
    private BigDecimal itemUnitPrice;

    @Schema(description = "공급가액")
    private BigDecimal itemRevenueAmt;

    @Schema(description = "세액")
    private BigDecimal itemVatAmt;

    @Schema(description = "비고")
    private String itemRemark;
}
