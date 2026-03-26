
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "회계공통코드 조회 팝업 검색 조건")
public class AccnutComCodeInqirePopupSrchRequest {

    @Schema(description = "회사코드", example = "1000")
    private String asOfficeId;

    @Schema(description = "모듈", example = "GL")
    private String asModule;

    @Schema(description = "코드유형", example = "ACCT_TYPE")
    private String asCodeTy;

    @Schema(description = "조직ID", example = "100")
    private String asOrgId;

    @Schema(description = "검색어", example = "급여")
    private String asSrchKwrd;

    @Schema(description = "세그먼트1")
    private String asSgmt1;

    @Schema(description = "세그먼트2")
    private String asSgmt2;

    @Schema(description = "세그먼트3")
    private String asSgmt3;

    @Schema(description = "세그먼트4")
    private String asSgmt4;

    @Schema(description = "세그먼트5")
    private String asSgmt5;

    @Schema(description = "세그먼트6")
    private String asSgmt6;

    @Schema(description = "기본여부")
    private String asDefaultYn;

    @Schema(description = "사용여부")
    private String asEnabledFlag;
}
