/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EtcCodeRegistListResponse.java
 * 설명        : 기타코드등록 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.21 : 박지연
 */
package com.ocic.onerp.fcm.md.other.dto.response;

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
@Schema(description = "기타코드등록 목록 응답 DTO")
public class EtcCodeRegistListResponse {

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

    @Schema(description = "모듈", example = "GL")
    private String module;

    @Schema(description = "유형", example = "TAX")
    private String type;

    @Schema(description = "코드", example = "VAT10")
    private String code;

    @Schema(description = "코드명", example = "부가세10%")
    private String name1;

    @Schema(description = "코드설명", example = "일반 과세 10%")
    private String nameDesc;

    @Schema(description = "기본여부(Y/N)", example = "N")
    private String defaultYn;

    @Schema(description = "세그먼트1", example = "")
    private String segment1;

    @Schema(description = "세그먼트2", example = "")
    private String segment2;

    @Schema(description = "세그먼트3", example = "")
    private String segment3;

    @Schema(description = "세그먼트4", example = "")
    private String segment4;

    @Schema(description = "세그먼트5", example = "")
    private String segment5;

    @Schema(description = "세그먼트6", example = "")
    private String segment6;

    @Schema(description = "생성자", example = "ADMIN")
    private String createdBy;

    @Schema(description = "생성일시", example = "2025-01-01 10:00:00")
    private String creationDate;

    @Schema(description = "사용자유형", example = "INTERNAL")
    private String userType;

    @Schema(description = "코드설명(보조)", example = "")
    private String codeDec;

    @Schema(description = "사용가능여부(Y/N)", example = "Y")
    private String enabledFlag;

    @Schema(description = "정렬순서", example = "1")
    private String orderSeq;
}