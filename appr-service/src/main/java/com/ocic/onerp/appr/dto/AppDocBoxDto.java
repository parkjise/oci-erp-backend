/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocBoxDto.java (appr-service)
 * 설명        : 결재 문서함 정보 DTO
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.dto;

import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "결재 문서함 정보 DTO")
public class AppDocBoxDto {

    @Schema(description = "문서함ID", example = "10")
    private Long docBoxId;

    @Schema(description = "상위문서함ID", example = "1")
    private Long parentDocBoxId;

    @Schema(description = "문서함명", example = "기안문서함")
    private String docBoxName;

    @Schema(description = "문서함설명", example = "기안한 문서들이 보관되는 함")
    private String docBoxDesc;

    @Schema(description = "정렬순서", example = "1")
    private Integer sortOrder;

    @Schema(description = "생성자GUID", example = "user-guid-001")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @Schema(description = "수정자GUID")
    private String updatedBy;

    @Schema(description = "수정일시")
    private LocalDateTime updatedAt;

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
    private String rowStatus;
}
