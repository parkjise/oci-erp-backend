/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MenuPickDto.java (system-service)
 * 설명        : 메뉴 설정을 위한 메뉴 선택 항목 DTO
 */
package com.ocic.onerp.system.pgm.access.permission.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 메뉴 설정을 위한 메뉴 선택 항목 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "메뉴 설정을 위한 메뉴 선택 항목 DTO")
public class MenuPickDto {

    @Schema(description = "화면코드", example = "00001")
    private String pgmNo;

    @Schema(description = "화면부모코드", example = "00000")
    private String parentPgmNo;

    @Schema(description = "프로그램명", example = "권한관리")
    private String pgmName;

    @Schema(description = "레벨", example = "1")
    private Integer level;

    @Schema(description = "권한 포함 여부 (0:미포함, 1이상:포함)", example = "1")
    private Integer roleCount;
}
