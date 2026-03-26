/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustSiteInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 거래처 SITE 조회 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : HwangJunsang (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "거래처 SITE 조회 팝업 검색 요청 DTO")
public class CustSiteInqirePopupSrchRequest {

    @Schema(description = "대표사무소", example = "OSE", required = true)
    @NotBlank(message = "대표사무소는 필수입니다")
    private String asOfficeId;

    @Schema(description = "영업담당자", example = "")
    private String asSalesMan;

    @Schema(description = "조직ID", example = "")
    private String asOrgId;

    @Schema(description = "거래처 검색어 (거래처코드/명/약어/담당자/사업자번호/SHIP 코드/명)", example = "")
    private String asCustno;

    @Schema(description = "거래처 구분", example = "")
    private String asCustnoGb;
}
