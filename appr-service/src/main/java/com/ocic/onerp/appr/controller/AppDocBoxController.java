/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocBoxController.java (appr-service)
 * 설명        : 결재 문서함 관리 API 컨트롤러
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

import com.ocic.onerp.appr.dto.AppDocBoxDto;
import com.ocic.onerp.appr.dto.AppDocBoxUserDto;
import com.ocic.onerp.appr.service.AppDocBoxService;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "결재 문서함 관리 API", description = "결재 문서함(DocBox)의 등록, 수정, 삭제 및 사용자 권한 관리 기능을 제공합니다.")
@Slf4j
@RestController
@RequestMapping("/appr/doc-boxes")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class AppDocBoxController {

    private final AppDocBoxService appDocBoxService;

    @Operation(summary = "문서함 목록 조회", description = "검색 조건에 맞는 결재 문서함 목록을 조회합니다.")
    @GetMapping
    public ResponseEntity<ApiResponse<List<AppDocBoxDto>>> selectAppDocBoxList(
            @Parameter(description = "검색 조건") @ModelAttribute AppDocBoxDto request) {
        return ResponseEntity.ok(ApiResponse.success(appDocBoxService.selectAppDocBoxList(request)));
    }

    @Operation(summary = "문서함 상세 조회", description = "문서함 ID로 결재 문서함의 상세 정보를 조회합니다.")
    @GetMapping("/{docBoxId}")
    public ResponseEntity<ApiResponse<AppDocBoxDto>> selectAppDocBoxDetail(
            @Parameter(description = "문서함 ID") @PathVariable Long docBoxId) {
        return ResponseEntity.ok(ApiResponse.success(appDocBoxService.selectAppDocBoxDetail(docBoxId)));
    }

    @Operation(summary = "문서함 저장", description = "결재 문서함을 신규 등록하거나 기존 문서함을 수정합니다.")
    @PostMapping
    public ResponseEntity<ApiResponse<Long>> saveAppDocBox(
            @Valid @RequestBody AppDocBoxDto appDocBox) {
        return ResponseEntity.ok(ApiResponse.success(appDocBoxService.saveAppDocBox(appDocBox)));
    }

    @Operation(summary = "문서함 삭제", description = "문서함 ID로 결재 문서함을 삭제합니다.")
    @DeleteMapping("/{docBoxId}")
    public ResponseEntity<ApiResponse<Void>> deleteAppDocBox(
            @Parameter(description = "문서함 ID") @PathVariable Long docBoxId) {
        appDocBoxService.deleteAppDocBox(docBoxId);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "문서함 권한 사용자 조회", description = "특정 문서함에 권한이 부여된 사용자 목록을 조회합니다.")
    @GetMapping("/{docBoxId}/users")
    public ResponseEntity<ApiResponse<List<AppDocBoxUserDto>>> selectAppDocBoxUserList(
            @Parameter(description = "문서함 ID") @PathVariable Long docBoxId) {
        return ResponseEntity.ok(ApiResponse.success(appDocBoxService.selectAppDocBoxUserList(docBoxId)));
    }

    @Operation(summary = "문서함 권한 사용자 저장", description = "문서함의 권한 사용자를 등록합니다. (기존 목록은 삭제되고 재등록됩니다)")
    @PostMapping("/{docBoxId}/users")
    public ResponseEntity<ApiResponse<Void>> saveAppDocBoxUsers(
            @Parameter(description = "문서함 ID") @PathVariable Long docBoxId,
            @RequestBody List<AppDocBoxUserDto> users) {
        appDocBoxService.saveAppDocBoxUsers(docBoxId, users);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
