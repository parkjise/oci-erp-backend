
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "부가세유형 조회 팝업 검색 조건")
public class VatTyInqirePopupSrchRequest {

    @Schema(description = "회사코드", example = "1000")
    private String asOfficeId;

    @Schema(description = "부가세코드", example = "10")
    private String asTaxCode;

    @Schema(description = "부가세유형", example = "AP")
    private String asTaxTy;
}
