/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocumentController.java (appr-service)
 * 설명        : 결재 문서 관리 API 컨트롤러
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Clean Code, Swagger, Korean Comments)
 */
package com.ocic.onerp.appr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.appr.dto.AppDocumentDto;
import com.ocic.onerp.appr.dto.AppErpLinkDto;
import com.ocic.onerp.appr.dto.AppSignRequestDto;
import com.ocic.onerp.appr.service.AppDocumentService;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "결재 문서 관리 API", description = "결재 문서의 작성, 조회, 결재 처리 등 생명주기를 관리합니다.")
@Slf4j
@RestController
@RequestMapping("/appr/documents")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AppDocumentController {

    private final AppDocumentService appDocumentService;

    @Operation(summary = "결재 대기 문서(Inbox) 조회", description = "사용자가 결재해야 할 대기 문서 목록을 조회합니다.")
    @GetMapping("/inbox")
    public ResponseEntity<ApiResponse<List<AppDocumentDto>>> selectInboxList(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(description = "문서 제목 검색어") @RequestParam(name = "docTitle", required = false) String docTitle,
            @Parameter(description = "조회 연도") @RequestParam(name = "year", required = false) String year) {
        return ResponseEntity.ok(ApiResponse.success(appDocumentService.selectInboxList(userId, docTitle, year)));
    }

    @Operation(summary = "기안 문서(Draft) 조회", description = "사용자가 기안한 문서 목록(임시저장 포함)을 조회합니다.")
    @GetMapping("/draft")
    public ResponseEntity<ApiResponse<List<AppDocumentDto>>> selectDraftList(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(description = "문서 제목 검색어") @RequestParam(name = "docTitle", required = false) String docTitle,
            @Parameter(description = "조회 연도") @RequestParam(name = "year", required = false) String year) {
        return ResponseEntity.ok(ApiResponse.success(appDocumentService.selectDraftList(userId, docTitle, year)));
    }

    @Operation(summary = "결재한 문서(Completed) 조회", description = "사용자가 결재(승인/반려) 처리한 문서 목록을 조회합니다.")
    @GetMapping("/completed")
    public ResponseEntity<ApiResponse<List<AppDocumentDto>>> selectCompletedList(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(description = "문서 제목 검색어") @RequestParam(name = "docTitle", required = false) String docTitle,
            @Parameter(description = "조회 연도") @RequestParam(name = "year", required = false) String year) {
        return ResponseEntity.ok(ApiResponse.success(appDocumentService.selectCompletedList(userId, docTitle, year)));
    }

    @Operation(summary = "수신/참조 문서(Received) 조회", description = "사용자가 수신하거나 참조된 문서 목록을 조회합니다.")
    @GetMapping("/received")
    public ResponseEntity<ApiResponse<List<AppDocumentDto>>> selectReceivedList(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(description = "문서 제목 검색어") @RequestParam(name = "docTitle", required = false) String docTitle,
            @Parameter(description = "조회 연도") @RequestParam(name = "year", required = false) String year) {
        return ResponseEntity.ok(ApiResponse.success(appDocumentService.selectReceivedList(userId, docTitle, year)));
    }

    @Operation(summary = "첨부용 문서 검색 (통합 검색)", description = "결재 문서 작성 시 '관련 문서'로 첨부하기 위한 문서를 검색합니다. 본인 기안/결재/수신/참조 문서를 통합 조회합니다.")
    @GetMapping("/attach-search")
    public ResponseEntity<ApiResponse<List<AppDocumentDto>>> searchAttachTargetList(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(description = "문서 제목 검색어") @RequestParam(name = "docTitle", required = false) String docTitle,
            @Parameter(description = "문서 번호 검색어") @RequestParam(name = "docNo", required = false) String docNo,
            @Parameter(description = "기안자명 검색어") @RequestParam(name = "writerName", required = false) String writerName,
            @Parameter(description = "검색 시작일 (YYYY-MM-DD)") @RequestParam(name = "startDate", required = false) String startDate,
            @Parameter(description = "검색 종료일 (YYYY-MM-DD)") @RequestParam(name = "endDate", required = false) String endDate) {
        return ResponseEntity.ok(ApiResponse.success(appDocumentService.searchAttachTargetList(userId, docTitle, docNo, writerName, startDate, endDate)));
    }

    @Operation(summary = "전체 문서 목록 조회", description = "조건에 맞는 전체 결재 문서 목록을 조회합니다.")
    @GetMapping
    public ResponseEntity<ApiResponse<List<AppDocumentDto>>> selectAppDocumentList(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(description = "문서 제목 검색어") @RequestParam(name = "docTitle", required = false) String docTitle,
            @Parameter(description = "문서 상태 코드") @RequestParam(name = "statusCode", required = false) String statusCode) {

        AppDocumentDto request = AppDocumentDto.builder()
                .docTitle(docTitle)
                .statusCode(statusCode)
                .writerGuid(userId) // 본인 작성 문서 위주 조회
                .build();

        return ResponseEntity.ok(ApiResponse.success(appDocumentService.selectAppDocumentList(request)));
    }

    @Operation(summary = "문서 상세 조회", description = "문서 ID로 문서의 상세 정보(결재선, 첨부파일 등)를 조회합니다.")
    @GetMapping("/{docId}")
    public ResponseEntity<ApiResponse<AppDocumentDto>> selectAppDocumentDetail(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Parameter(hidden = true) @RequestHeader(value = "User-Agent", required = false) String userAgent,
            @PathVariable("docId") Long docId) {
        
        // 모바일 접속 여부 간단 체크 (필요 시 정교한 로직으로 대체)
        String deviceInfo = "pc";
        if (userAgent != null && (userAgent.contains("Mobile") || userAgent.contains("Android") || userAgent.contains("iPhone"))) {
            deviceInfo = "mobile";
        }
        
        return ResponseEntity.ok(ApiResponse.success(appDocumentService.selectAppDocumentDetail(docId, userId, userAgent, deviceInfo)));
    }

    @Operation(summary = "문서 저장", description = "문서를 임시저장하거나 수정합니다. (상신 전 단계)")
    @PostMapping
    public ResponseEntity<ApiResponse<Long>> saveAppDocument(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @Valid @RequestBody AppDocumentDto docDto) {

        if (docDto.getWriterGuid() == null && userId != null) {
            docDto.setWriterGuid(userId);
            docDto.setCreatedBy(userId);
            docDto.setUpdatedBy(userId);
        }

        return ResponseEntity.ok(ApiResponse.success(appDocumentService.saveAppDocument(docDto)));
    }

    @Operation(summary = "ERP 문서 연동(Import)", description = "ERP 연동 정보를 수신하여 임시 문서를 생성하고 저장합니다.")
    @PostMapping("/erp/import")
    public ResponseEntity<ApiResponse<Long>> importFromErp(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @RequestBody AppErpLinkDto erpLinkDto) {
        return ResponseEntity.ok(ApiResponse.success(appDocumentService.importFromErp(erpLinkDto, userId)));
    }

    @Operation(summary = "결재 처리 (승인/반려)", description = "문서에 대한 승인, 반려, 전결 등의 결재 행위를 수행합니다.")
    @PostMapping("/{docId}/sign")
    public ResponseEntity<ApiResponse<Void>> processSign(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @PathVariable("docId") Long docId,
            @RequestBody AppSignRequestDto request) {
        appDocumentService.processSign(docId, userId, request.getActionCode(), request.getComment());
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "기안 취소 (상신 회수)", description = "결재 진행 중인 문서를 회수하여 임시저장 상태로 되돌립니다.")
    @PostMapping("/{docId}/cancel-draft")
    public ResponseEntity<ApiResponse<Void>> cancelDraft(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @PathVariable("docId") Long docId) {
        appDocumentService.cancelDraft(docId, userId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "문서 상신 (Draft -> In Progress)", description = "임시저장 상태의 문서를 상신하여 결재 진행 상태로 변경합니다.")
    @PostMapping("/{docId}/submit")
    public ResponseEntity<ApiResponse<Void>> submitDocument(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @PathVariable("docId") Long docId) {
        appDocumentService.submitDocument(docId, userId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "문서 삭제 (논리 삭제)", description = "임시저장 또는 회수된 문서를 삭제 처리합니다.")
    @PostMapping("/{docId}/delete")
    public ResponseEntity<ApiResponse<Void>> deleteDocument(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @PathVariable("docId") Long docId) {
        appDocumentService.deleteDocument(docId, userId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "문서 강제 취소 (관리자용 - Hard Delete)", description = "문서를 완전히 취소하고 모든 관련 데이터를 영구 삭제합니다.")
    @PostMapping("/{docId}/cancel")
    public ResponseEntity<ApiResponse<Void>> cancelAppDocument(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @PathVariable("docId") Long docId) {
        appDocumentService.cancelAppDocument(docId, userId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "참조 확인 처리", description = "참조자로 지정된 사용자가 문서를 확인(읽음) 처리합니다.")
    @PostMapping("/{docId}/confirm-ref")
    public ResponseEntity<ApiResponse<Void>> confirmReference(
            @Parameter(hidden = true) @RequestHeader(value = "X-User-Id", required = false) String userId,
            @PathVariable("docId") Long docId) {
        appDocumentService.confirmReference(docId, userId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
