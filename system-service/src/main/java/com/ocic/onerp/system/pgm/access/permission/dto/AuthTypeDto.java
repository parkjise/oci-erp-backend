/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AuthTypeDto.java (system-service)
 * 설명        : 권한 타입 코드 정보 DTO
 * 변경이력    :
 * - 2025.12.30 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 권한 타입 코드 정보 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 타입 코드 정보 DTO")
public class AuthTypeDto {

    @Schema(description = "부모코드", example = "ROLE_TYPE")
    private String parentCode;

    @Schema(description = "코드", example = "EM")
    private String code;

    @Schema(description = "코드ID")
    private String codeId;

    @Schema(description = "코드명", example = "임직원")
    private String codeName;

    @Schema(description = "코드명1", example = "임직원")
    private String name1;
}
