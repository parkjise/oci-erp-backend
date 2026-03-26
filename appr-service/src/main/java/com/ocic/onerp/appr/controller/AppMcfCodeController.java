package com.ocic.onerp.appr.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.appr.dto.AppMcfCodeDto;
import com.ocic.onerp.appr.dto.AppMcfCodeTreeDto;
import com.ocic.onerp.appr.service.AppMcfCodeService;
import com.ocic.onerp.common.response.ApiResponse;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/appr/mcf-codes")
@Tag(name = "결재 양식 레이아웃 코드 관리 API(MCF_CODES)", description = "전자결재 양식 템플릿/레이아웃 관리를 처리합니다.")
public class AppMcfCodeController {

    private final AppMcfCodeService appMcfCodeService;

    @Operation(summary = "전체 양식 레이아웃 트리 조회", description = "결재 양식 트리 전체 목록을 계층적으로 조회합니다.")
    @GetMapping("/tree")
    public ResponseEntity<ApiResponse<List<AppMcfCodeTreeDto>>> getMcfCodeTree() {
        List<AppMcfCodeTreeDto> tree = appMcfCodeService.selectMcfCodeTree();
        return ResponseEntity.ok(ApiResponse.success(tree));
    }

    @Operation(summary = "양식 레이아웃 상세 조회", description = "단일 양식 코드의 상세 정보를 조회합니다.")
    @GetMapping("/{mcfCode}")
    public ResponseEntity<ApiResponse<AppMcfCodeDto>> getMcfCodeDetail(@PathVariable("mcfCode") String mcfCode) {
        AppMcfCodeDto dto = appMcfCodeService.selectMcfCodeDetail(mcfCode);
        return ResponseEntity.ok(ApiResponse.success(dto));
    }

    @Operation(summary = "양식 레이아웃 저장", description = "새로운 양식 레이아웃 노드를 저장하거나 단건 수정합니다.")
    @PostMapping
    public ResponseEntity<ApiResponse<AppMcfCodeDto>> saveMcfCode(@RequestBody AppMcfCodeDto dto) {
        AppMcfCodeDto savedDto = appMcfCodeService.saveMcfCode(dto);
        return ResponseEntity.ok(ApiResponse.success(savedDto));
    }

    @Operation(summary = "양식 레이아웃 삭제", description = "단일 양식 코드를 삭제합니다. 자식 노드가 있으면 에러를 반환합니다.")
    @DeleteMapping("/{mcfCode}")
    public ResponseEntity<ApiResponse<Void>> deleteMcfCode(@PathVariable("mcfCode") String mcfCode) {
        appMcfCodeService.deleteMcfCode(mcfCode);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @Operation(summary = "양식 레이아웃 모바일용 전체 복제", description = "특정 양식 코드와 하위 노드 전체를 모바일용(M접두사)으로 재귀 복제합니다.")
    @PostMapping("/{mcfCode}/clone-mobile")
    public ResponseEntity<ApiResponse<Void>> cloneMcfCodeToMobile(@PathVariable("mcfCode") String mcfCode) {
        appMcfCodeService.cloneToMobile(mcfCode);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
