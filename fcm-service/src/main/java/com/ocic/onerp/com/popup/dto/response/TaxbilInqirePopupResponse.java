package com.ocic.onerp.com.popup.dto.response;

import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "세금계산서 조회 팝업 응답 (헤더)")
public class TaxbilInqirePopupResponse {

    @Schema(description = "작성일자")
    private String wrkDate;

    @Schema(description = "승인번호")
    private String approveNo;

    @Schema(description = "발급일자")
    private String issueDate;

    @Schema(description = "전송일자")
    private String sendDate;

    @Schema(description = "공급자 등록번호")
    private String vendorRegtno;

    @Schema(description = "공급자 종사업장번호")
    private String vendorRegtnoNo;

    @Schema(description = "공급자 명")
    private String vendorName;

    @Schema(description = "공급자 대표자명")
    private String vendorPrincipal;

    @Schema(description = "공급자 주소")
    private String vendorAddress;

    @Schema(description = "공급자 업태")
    private String suBustype;

    @Schema(description = "공급자 종목")
    private String suIndtype;

    @Schema(description = "공급받는자 등록번호")
    private String customerRegtno;

    @Schema(description = "공급받는자 종사업장번호")
    private String customerRegtnoNo;

    @Schema(description = "공급받는자 명")
    private String customerName;

    @Schema(description = "공급받는자 대표자명")
    private String customerPrincipal;

    @Schema(description = "공급받는자 주소")
    private String customerAddress;

    @Schema(description = "공급받는자 업태")
    private String ipBustype;

    @Schema(description = "공급받는자 종목")
    private String ipIndtype;

    @Schema(description = "합계금액")
    private BigDecimal totalAmt;

    @Schema(description = "공급가액")
    private BigDecimal revenueAmt;

    @Schema(description = "세액")
    private BigDecimal taxAmt;

    @Schema(description = "전자세금계산서 종류")
    private String elecVatCategory;

    @Schema(description = "전자세금계산서 분류")
    private String elecVatKind;

    @Schema(description = "발급유형")
    private String issueType;

    @Schema(description = "비고")
    private String remark;

    @Schema(description = "영수/청구 구분")
    private String receiptRequest;

    @Schema(description = "공급자 이메일")
    private String vendorEmail;

    @Schema(description = "공급자 이메일1")
    private String vendorEmail1;

    @Schema(description = "공급자 이메일2")
    private String vendorEmail2;
}
