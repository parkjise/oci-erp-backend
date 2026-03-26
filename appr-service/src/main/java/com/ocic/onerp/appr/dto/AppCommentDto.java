/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppCommentDto.java (appr-service)
 * 설명        : 결재 문서 댓글(의견) DTO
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
@Schema(description = "결재 문서 댓글(의견) DTO")
public class AppCommentDto {

    @Schema(description = "댓글ID", example = "100")
    private Long commentId;

    @Schema(description = "문서ID", example = "202601120001")
    private Long docId;

    @Schema(description = "상위댓글ID (대댓글)", example = "99")
    private Long parentCommentId;

    @Schema(description = "작성자GUID", example = "user-guid-001")
    private String writerGuid;

    @Schema(description = "작성자명", example = "홍길동")
    private String writerName;

    @Schema(description = "작성자부서명", example = "인사팀")
    private String writerDeptName;

    @Schema(description = "작성자직위", example = "대리")
    private String writerPosition;

    @Schema(description = "댓글내용", example = "확인 부탁드립니다.")
    private String commentContent;

    @Schema(description = "삭제여부 (Y/N)", example = "N")
    private String isDeleted;

    @Schema(description = "생성자GUID")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @Schema(description = "수정일시")
    private LocalDateTime updatedAt;
}
