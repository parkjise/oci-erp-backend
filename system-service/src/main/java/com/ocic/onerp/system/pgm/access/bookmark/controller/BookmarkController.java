/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BookmarkController.java (system-service)
 * 설명        : 메뉴 즐겨찾기(ONERP_BOOKMARK) API 컨트롤러
 * 변경이력    :
 * - 2026.01.20 : 김민수 (최초작성)
 */
package com.ocic.onerp.system.pgm.access.bookmark.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.access.bookmark.dto.BookmarkDto;
import com.ocic.onerp.system.pgm.access.bookmark.dto.BookmarkSaveRequest;
import com.ocic.onerp.system.pgm.access.bookmark.service.BookmarkService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Tag(name = "즐겨찾기(메뉴) API", description = "ONERP_BOOKMARK 기반 메뉴 즐겨찾기 관리")
@Slf4j
@RestController
@RequestMapping("/system/pgm/access/bookmark")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class BookmarkController {
  private final BookmarkService bookmarkService;

  @Operation(summary = "나의 즐겨찾기 목록 조회", description = "로그인한 사용자의 즐겨찾기 목록을 조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<BookmarkDto>>> selectMyBookmarks() {
    return ResponseEntity.ok(ApiResponse.success(bookmarkService.selectMyBookmarks()));
  }

  @Operation(summary = "즐겨찾기 저장", description = "ONERP_BOOKMARK에 즐겨찾기 1건을 저장(존재 시 갱신)합니다.")
  @PostMapping
  public ResponseEntity<ApiResponse<Void>> saveBookmark(@Valid @RequestBody BookmarkSaveRequest request) {
    bookmarkService.saveMyBookmark(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

  @Operation(summary = "즐겨찾기 삭제", description = "나의 즐겨찾기 1건을 삭제합니다.")
  @DeleteMapping("/{pgmNo}")
  public ResponseEntity<ApiResponse<Void>> deleteBookmark(@PathVariable("pgmNo") String pgmNo) {
    bookmarkService.deleteMyBookmark(pgmNo);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}

