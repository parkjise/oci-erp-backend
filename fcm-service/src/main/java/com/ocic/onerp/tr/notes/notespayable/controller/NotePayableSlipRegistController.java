/*
 * 프로젝트 명  : ONERP
 * 파일 명     : NotePayableSlipRegistController.java (fcm-service)
 * 설명        : 지급어음 전표등록 API 컨트롤러
 * 변경이력    :
 * - 2026.03.19 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.notes.notespayable.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSearchRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.request.NotePayableSlipRegistSlipRequest;
import com.ocic.onerp.tr.notes.notespayable.dto.response.NotePayableSlipRegistListResponse;
import com.ocic.onerp.tr.notes.notespayable.service.NotePayableSlipRegistService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

@Tag(name = "지급어음 전표등록 API", description = "지급어음 전표등록에서 사용되는 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/tr/notes/notespayable")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class NotePayableSlipRegistController {

  private final NotePayableSlipRegistService notePayableSlipRegistService;

  /**
   * 지급어음 전표등록 - 목록 조회
   */
  @Operation(summary = "지급어음 전표등록 - 목록 조회", description = "지급어음 전표등록 목록을 조회합니다.")
  @GetMapping("/note-slip-list")
  public ResponseEntity<ApiResponse<List<NotePayableSlipRegistListResponse>>> selectList(
      @Valid @ModelAttribute NotePayableSlipRegistSearchRequest request) {
    List<NotePayableSlipRegistListResponse> result =
        notePayableSlipRegistService.selectList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 지급어음 전표등록 - 전표생성/취소
   */
  @Operation(summary = "지급어음 전표등록 - 전표생성/취소", description = "지급어음 전표 생성/취소합니다.")
  @PostMapping("/proceed-note-slip-list")
  public ResponseEntity<ApiResponse<Void>> proceedSlip(
      @Valid @RequestBody NotePayableSlipRegistSlipRequest request,
      HttpServletRequest httpServletRequest) {
    notePayableSlipRegistService.proceedSlip(request, httpServletRequest);
    return ResponseEntity.ok(ApiResponse.success(null));
  }

}
