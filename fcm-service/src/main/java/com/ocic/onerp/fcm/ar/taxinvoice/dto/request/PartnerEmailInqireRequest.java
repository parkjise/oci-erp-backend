/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerEmailInqireRequest.java (fcm-service)
 * 설명        : 거래처 메일 내역 요청 DTO
 * 변경이력    :
 * - 2026.02.27 :  고은서(최초 작성)
 */
package com.ocic.onerp.fcm.ar.taxinvoice.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@Schema(description = "거래처 메일 내역 요청")
public class PartnerEmailInqireRequest {

    @Schema(description = "사업장ID", example = "HO")
    private String asOrgId;

    @Schema(description = "시작일자", example = "20250101")
    private String asFrDate;

    @Schema(description = "종료일자", example = "20251231")
    private String asToDate;

    @Schema(description = "거래처코드", example = "")
    private String asCustno;

    @Schema(description = "에러체크", example = "Y")
    private String asErrorYn;

}
