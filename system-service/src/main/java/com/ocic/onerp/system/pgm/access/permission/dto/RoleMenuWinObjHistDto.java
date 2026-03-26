/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleMenuWinObjHistDto.java (system-service)
 * 설명        : 권한 메뉴 객체(버튼) 이력 정보 DTO
 * 변경이력    :
 * - 2026.01.02 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 권한 메뉴 객체(버튼) 이력 정보 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 메뉴 객체(버튼) 이력 정보 DTO")
public class RoleMenuWinObjHistDto {

    @Schema(description = "이력일시")
    private LocalDateTime hisDate;

    @Schema(description = "이력타입(I/U/D)", example = "U")
    private String hisType;

    @Schema(description = "이력사용자")
    private String hisUser;

    @Schema(description = "변경사유")
    private String description;

    @Schema(description = "시스템ID", example = "OSE")
    private String systemId;

    @Schema(description = "권한번호", example = "0000000001")
    private String roleNo;

    @Schema(description = "화면코드", example = "00001")
    private String pgmNo;

    @Schema(description = "객체ID", example = "btn_save")
    private String objectId;

    @Schema(description = "객체유형", example = "button")
    private String objectType;

    @Schema(description = "객체명", example = "저장")
    private String objName;

    @Schema(description = "권한여부", example = "Y")
    private String roleEnabled;

    @Schema(description = "조회권한", example = "Y")
    private String retrieveEnabled;

    @Schema(description = "생성권한", example = "Y")
    private String createEnabled;

    @Schema(description = "수정권한", example = "Y")
    private String updateEnabled;

    @Schema(description = "삭제권한", example = "Y")
    private String deleteEnabled;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일")
    private LocalDateTime creationDate;

    @Schema(description = "최종수정자")
    private String lastUpdatedBy;

    @Schema(description = "최종수정일")
    private LocalDateTime lastUpdateDate;

    @Schema(description = "프로그램ID")
    private String programId;

    @Schema(description = "단말기ID")
    private String terminalId;
}
