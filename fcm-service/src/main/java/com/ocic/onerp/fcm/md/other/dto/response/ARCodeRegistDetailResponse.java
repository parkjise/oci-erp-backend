/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistDetailResponse.java
 * 설명        : 코드등록 상세 목록 응답 DTO
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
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
@Schema(description = "코드등록 상세 목록 응답 DTO")
public class ARCodeRegistDetailResponse {

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

    @Schema(description = "타입, 부모코드", example = "ACCDMG")
    private String type;

    @Schema(description = "코드", example = "01")
    private String code;

    @Schema(description = "코드명1", example = "계정손상1")
    private String name1;

    @Schema(description = "코드약명", example = "ACCDMG01")
    private String nameAbbrv;

    @Schema(description = "사용여부", example = "Y")
    private String enabledFlag;

    @Schema(description = "추가컬럼1", example = "")
    private String segment1;

    @Schema(description = "추가컬럼2", example = "")
    private String segment2;

    @Schema(description = "추가컬럼3", example = "")
    private String segment3;

    @Schema(description = "추가컬럼4", example = "")
    private String segment4;

    @Schema(description = "수정자타입 A : Admin, U : User", example = "A")
    private String userType;
}

