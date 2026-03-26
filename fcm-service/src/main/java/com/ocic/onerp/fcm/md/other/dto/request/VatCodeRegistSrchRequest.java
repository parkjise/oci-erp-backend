/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCodeRegistSrchRequest.java
 * 설명        : 부가세코드등록 조회 조건 DTO (dma_search)
 * 변경이력    :
 * - 2026.01.21 : 박지연
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "")
public class VatCodeRegistSrchRequest {

    @Schema(description = "사업장ID", example = "OSE")
    private String asOfficeId;

    @Schema(description = "유형", example = "VAT")
    private String asType;

    @Schema(description = "카테고리1", example = "A")
    private String asCat1;

    @Schema(description = "카테고리2", example = "01")
    private String asCat2;

    @Schema(description = "사용여부(Y/N)", example = "Y")
    private String asUsedYn;
}