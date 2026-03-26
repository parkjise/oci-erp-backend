/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerEmailInqireResponse.java (fcm-service)
 * 설명        : 거래처 메일 내역 응답 DTO
 * 변경이력    :
 * - 2026.02.27 :  고은서(최초 작성)
 */
package com.ocic.onerp.fcm.ar.taxinvoice.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "거래처 메일 내역")
public class PartnerEmailInqireResponse {
    @Schema(description = "거래처번호")
    private String custno;

    @Schema(description = "거래처명")
    private String custname;

    @Schema(description = "사업자번호")
    private String regtno;

    @Schema(description = "업태")
    private String uptae;

    @Schema(description = "업종")
    private String jong;

    @Schema(description = "이메일주소")
    private String emailId;

    @Schema(description = "전자여부")
    private String elecYn;

    @Schema(description = "개인여부")
    private String personYn;

    @Schema(description = "에러여부")
    private String errorYn;

    @Schema(description = "사업자번호 길이")
    private String regLength;

    @Schema(description = "전자여부오류")
    private String elecErrorYn;

    @Schema(description = "개인여부오류")
    private String perErrorYn;

    @Schema(description = "체크박스")
    private String chFlag;
}

