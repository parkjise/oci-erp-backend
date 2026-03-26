
package com.ocic.onerp.com.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "회계공통코드 조회 팝업 목록 응답")
public class AccnutComCodeInqirePopupListResponse {

    @Schema(description = "회사코드")
    private String officeId;

    @Schema(description = "모듈")
    private String module;

    @Schema(description = "코드유형")
    private String codeTy;

    @Schema(description = "코드")
    private String code;

    @Schema(description = "코드명")
    private String codeNme;

    @Schema(description = "코드명2")
    private String codeNme2;

    @Schema(description = "코드설명")
    private String codeDesc;

    @Schema(description = "코드약어")
    private String codeAbbr;

    @Schema(description = "세그먼트1")
    private String sgmt1;

    @Schema(description = "세그먼트2")
    private String sgmt2;

    @Schema(description = "세그먼트3")
    private String sgmt3;

    @Schema(description = "세그먼트4")
    private String sgmt4;

    @Schema(description = "세그먼트5")
    private String sgmt5;

    @Schema(description = "세그먼트6")
    private String sgmt6;

    @Schema(description = "세그먼트7")
    private String sgmt7;

    @Schema(description = "세그먼트8")
    private String sgmt8;

    @Schema(description = "세그먼트9")
    private String sgmt9;

    @Schema(description = "세그먼트10")
    private String sgmt10;

    @Schema(description = "세그먼트11")
    private String sgmt11;

    @Schema(description = "세그먼트12")
    private String sgmt12;

    @Schema(description = "세그먼트13")
    private String sgmt13;

    @Schema(description = "세그먼트14")
    private String sgmt14;

    @Schema(description = "세그먼트15")
    private String sgmt15;

    @Schema(description = "조직ID")
    private String orgId;

    @Schema(description = "사용여부")
    private String enabledFlag;

    @Schema(description = "시작일자")
    private String startDate;

    @Schema(description = "종료일자")
    private String endDate;

    @Schema(description = "정렬순서")
    private String sortCol;

    @Schema(description = "기본여부")
    private String defaultYn;

    @Schema(description = "사용자유형")
    private String userTy;

    @Schema(description = "ONERP실행")
    private String onerpExec;

    @Schema(description = "명약어길이")
    private String nmeAbbrLen;
}
