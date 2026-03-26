/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocAttachDto.java (appr-service)
 * 설명        : 결재 문서 첨부/관련문서 DTO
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
@Schema(description = "결재 문서 관련문서(첨부) DTO")
public class AppDocAttachDto {

    @Schema(description = "문서ID", example = "202601120001", hidden = true)
    private Long docId;

    @Schema(description = "첨부된 문서ID (관련문서)", example = "202512310099")
    private Long refDocId;

    // Join해서 가져올 관련문서 제목 등
    @Schema(description = "첨부된 문서 제목", example = "이전 품의서")
    private String refDocTitle;

    @Schema(description = "첨부된 문서 번호", example = "HR-2025-001")
    private String refDocNo;

    @Schema(description = "첨부순서", example = "1")
    private Integer attachOrder;

    @Schema(description = "생성자GUID")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @Schema(description = "행 상태")
    private String rowStatus;
}
