/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppCommentController.java (appr-service)
 * 설명        : 결재 문서 댓글 API 컨트롤러
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Clean Code, Swagger, Korean Comments)
 */
package com.ocic.onerp.appr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.appr.dto.AppCommentDto;
import com.ocic.onerp.appr.service.AppCommentService;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "결재 댓글 API", description = "결재 문서에 대한 댓글(의견) 등록, 조회, 삭제 기능을 제공합니다.")
@Slf4j
@RestController
@RequestMapping("/appr/comments")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AppCommentController {

    private final AppCommentService appCommentService;

    @Operation(summary = "댓글 목록 조회", description = "문서 ID로 해당 문서의 댓글 목록을 조회합니다.")
    @GetMapping("/doc/{docId}")
    public ResponseEntity<ApiResponse<List<AppCommentDto>>> selectAppCommentList(
            @Parameter(description = "문서 ID") @PathVariable Long docId) {
        return ResponseEntity.ok(ApiResponse.success(appCommentService.selectAppCommentList(docId)));
    }

    @Operation(summary = "댓글 저장", description = "댓글을 등록하거나 수정합니다.")
    @PostMapping
    public ResponseEntity<ApiResponse<Long>> saveAppComment(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @RequestBody AppCommentDto comment) {
        
        if (comment.getWriterGuid() == null && userId != null) {
            comment.setWriterGuid(userId);
            comment.setCreatedBy(userId);
        }
        
        return ResponseEntity.ok(ApiResponse.success(appCommentService.saveAppComment(comment)));
    }

    @Operation(summary = "댓글 삭제", description = "댓글 ID로 댓글을 삭제합니다.")
    @DeleteMapping("/{commentId}")
    public ResponseEntity<ApiResponse<Void>> deleteAppComment(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(description = "댓글 ID") @PathVariable Long commentId) {
        appCommentService.deleteAppComment(commentId, userId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
