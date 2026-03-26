/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppFormController.java (appr-service)
 * 설명        : 결재 양식 관리 API 컨트롤러
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Clean Code, Swagger, Korean Comments)
 */
package com.ocic.onerp.appr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.appr.dto.AppFormDto;
import com.ocic.onerp.appr.dto.AppFormReceiverDto;
import com.ocic.onerp.appr.service.AppFormService;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "결재 양식 관리 API", description = "결재 양식(Form)의 등록, 수정, 삭제, 복사 등 관리 기능을 제공합니다.")
@Slf4j
@RestController
@RequestMapping("/appr/forms")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AppFormController {

    private final AppFormService appFormService;

    @Operation(summary = "양식 목록 조회", description = "검색 조건(양식명, 사용여부 등)에 맞는 결재 양식 목록을 조회합니다.")
    @GetMapping
    public ResponseEntity<ApiResponse<List<AppFormDto>>> selectAppFormList(
            @Parameter(description = "검색 조건") @ModelAttribute AppFormDto request) {
        return ResponseEntity.ok(ApiResponse.success(appFormService.selectAppFormList(request)));
    }

    @Operation(summary = "양식 상세 조회", description = "양식 ID로 결재 양식의 상세 정보를 조회합니다.")
    @GetMapping("/{formId}")
    public ResponseEntity<ApiResponse<AppFormDto>> selectAppFormDetail(
            @Parameter(description = "양식 ID") @PathVariable("formId") Long formId) {
        return ResponseEntity.ok(ApiResponse.success(appFormService.selectAppFormDetail(formId)));
    }

    @Operation(summary = "양식 수신자 목록 조회", description = "양식에 설정된 수신자 목록을 조회합니다.")
    @GetMapping("/{formId}/receivers")
    public ResponseEntity<ApiResponse<List<AppFormReceiverDto>>> selectAppFormReceiverList(
            @Parameter(description = "양식 ID") @PathVariable("formId") Long formId) {
        return ResponseEntity.ok(ApiResponse.success(appFormService.selectAppFormReceiverList(formId)));
    }

    @Operation(summary = "양식 저장", description = "결재 양식을 신규 등록하거나 기존 양식을 수정합니다.")
    @PostMapping
    public ResponseEntity<ApiResponse<Long>> saveAppForm(
            @Valid @RequestBody AppFormDto appForm) {
        return ResponseEntity.ok(ApiResponse.success(appFormService.saveAppForm(appForm)));
    }

    @Operation(summary = "양식 삭제", description = "양식 ID로 결재 양식을 삭제합니다.")
    @DeleteMapping("/{formId}")
    public ResponseEntity<ApiResponse<Void>> deleteAppForm(
            @Parameter(description = "양식 ID") @PathVariable("formId") Long formId) {
        appFormService.deleteAppForm(formId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "양식 복사", description = "기존 양식을 복사하여 새로운 양식을 생성합니다. (접미사: 복사본)")
    @PostMapping("/{formId}/copy")
    public ResponseEntity<ApiResponse<Long>> copyAppForm(
            @Parameter(description = "원본 양식 ID") @PathVariable("formId") Long formId) {
        return ResponseEntity.ok(ApiResponse.success(appFormService.copyAppForm(formId)));
    }
}
