
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "부가세유형 조회 팝업 목록 응답")
public class VatTyInqirePopupListResponse {

    @Schema(description = "부가세코드")
    private String taxCode;

    @Schema(description = "설명")
    private String description;

    @Schema(description = "세율")
    private String taxRate;

    @Schema(description = "계정코드")
    private String accountCode;

    @Schema(description = "관려거래처여부")
    private String relCusYn;

    @Schema(description = "불공제")
    private String nonDeduct;

    @Schema(description = "전자여부")
    private String elecYn;

    @Schema(description = "부가세명")
    private String taxName;

    @Schema(description = "적요")
    private String remark;

    @Schema(description = "카테고리1")
    private String category1;

    @Schema(description = "카테고리2")
    private String category2;

    @Schema(description = "카테고리3")
    private String category3;

    @Schema(description = "카테고리4")
    private String category4;
}
