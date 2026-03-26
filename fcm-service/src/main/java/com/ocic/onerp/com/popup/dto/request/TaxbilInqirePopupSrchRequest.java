package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "세금계산서 조회 팝업 검색 요청")
public class TaxbilInqirePopupSrchRequest {

    @Schema(description = "승인번호", example = "202310100000000000000000")
    private String approveNo;
}
