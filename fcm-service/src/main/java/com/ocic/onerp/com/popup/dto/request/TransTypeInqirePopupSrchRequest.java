/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeInqirePopupSrchRequest.java (fcm-service)
 * 설명        : 매출유형 조회 팝업 검색 요청 DTO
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
@Schema(description = "매출유형 조회 팝업 검색 요청 DTO")
public class TransTypeInqirePopupSrchRequest {

    @Schema(description = "대표사무소", example = "OSE", required = true)
    @NotBlank(message = "대표사무소는 필수입니다")
    private String asOfficeId;

    @Schema(description = "유형명 검색어", example = "매출")
    private String asTransName;

    @Schema(description = "역분개 여부", example = "Y")
    private String asReverseFlag;

    @Schema(description = "판매 인터페이스 여부", example = "Y")
    private String asSaleInterfaceYn;
}
