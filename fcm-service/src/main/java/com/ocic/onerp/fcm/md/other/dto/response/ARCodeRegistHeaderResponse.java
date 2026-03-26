/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistHeaderResponse.java
 * 설명        : 코드등록 헤더 목록 응답 DTO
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
@Schema(description = "코드등록 헤더 목록 응답 DTO")
public class ARCodeRegistHeaderResponse {

    @Schema(description = "타입, 부모코드", example = "ACCDMG")
    private String type;

    @Schema(description = "코드명1", example = "계정손상")
    private String name1;

    @Schema(description = "수정자타입 A : Admin, U : User", example = "A")
    private String userType;
}

