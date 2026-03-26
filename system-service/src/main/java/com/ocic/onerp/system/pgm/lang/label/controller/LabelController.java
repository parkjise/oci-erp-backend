/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LabelController.java (system-service)
 * 설명        : 다국어 라벨 및 메시지 조회 API 컨트롤러
 * 변경이력    :
 * - 2025.11.18 : 최초 작성 (common.lang 패키지로 이동)
 * - 2025.12.01 : ckkim (LanguageController에서 LabelController로 변경)
 */
package com.ocic.onerp.system.pgm.lang.label.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.pgm.lang.label.dto.LabelDto;
import com.ocic.onerp.system.pgm.lang.label.dto.request.LabelSearchRequest;
import com.ocic.onerp.system.pgm.lang.label.dto.request.LabelSaveRequest;
import com.ocic.onerp.system.pgm.lang.label.service.LabelService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 다국어 라벨 및 메시지 조회 API
 * Frontend 배포 시 translation.json 파일 생성을 위한 데이터를 제공합니다.
 * 
 * 보안: 인증이 필요한 엔드포인트입니다. Public 접근이 필요한 경우 별도 엔드포인트를 사용하세요.
 */
@Tag(name = "다국어 관리", description = "다국어 라벨 및 메시지 관리 API")
@Slf4j
@RestController
@RequestMapping("/system/pgm/lang/label")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class LabelController {

  private final LabelService labelService;

  // ========== 다국어 라벨 조회 ==========
  /**
   * 검색 조건에 따른 다국어 라벨 목록 조회
   */
  @Operation(summary = "다국어 라벨 목록 조회", description = "검색 조건에 따른 다국어 라벨 목록을 조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<LabelDto>>> getLabelList(
      @Parameter(description = "언어 코드", example = "ko") @RequestParam(value = "asLang", required = false) String asLang,
      @Parameter(description = "레이블 키", example = "menu.login") @RequestParam(value = "asKey", required = false) String asKey,
      @Parameter(description = "레이블 단어", example = "로그인") @RequestParam(value = "asWord", required = false) String asWord) {
    LabelSearchRequest request = LabelSearchRequest.builder()
        .asLang(asLang)
        .asKey(asKey)
        .asWord(asWord)
        .build();
    List<LabelDto> labels = labelService.selectLabelList(request);
    return ResponseEntity.ok(ApiResponse.success(labels));
  }

  /**
   * 다국어 라벨 상세 조회
   */
  @Operation(summary = "다국어 라벨 상세 조회", description = "특정 다국어 라벨의 상세 정보를 조회합니다.")
  @GetMapping("/{locable}/{lKey}")
  public ResponseEntity<ApiResponse<LabelDto>> getLabelByKey(
      @Parameter(in = ParameterIn.PATH, description = "언어 코드", example = "ko", required = true)
      @PathVariable("locable") String locable,
      @Parameter(in = ParameterIn.PATH, description = "레이블 키", example = "menu.login", required = true)
      @PathVariable("lKey") String lKey) {
    LabelDto label = labelService.selectLabelByKey(locable, lKey);
    return ResponseEntity.ok(ApiResponse.success(label));
  }

  // ========== 다국어 라벨 저장 ==========
  /**
   * 다국어 라벨 저장 (추가/수정/삭제)
   */
  @Operation(summary = "다국어 라벨 저장", description = "다국어 라벨을 추가, 수정, 삭제합니다.")
  @PostMapping
  public ResponseEntity<ApiResponse<SaveResponse>> saveLabel(
      @Valid @RequestBody LabelSaveRequest request) {
    SaveResponse response = labelService.saveLabel(request);
    return ResponseEntity.ok(ApiResponse.success(response));
  }

  // ========== 다국어 조회 (Frontend용 - Public) ==========
  /**
   * 모든 언어의 라벨과 메시지를 조회하여 반환합니다.
   * Frontend 배포 시 이 API를 호출하여 translation.json 파일을 생성합니다.
   * 
   * @return 언어별로 그룹화된 라벨과 메시지 맵
   */
  @Operation(
      summary = "다국어 조회",
      description = "모든 언어의 라벨과 메시지를 조회합니다. Frontend 배포 시 translation.json 파일 생성에 사용됩니다."
  )
  @GetMapping("/translations")
  public ResponseEntity<ApiResponse<Map<String, Map<String, Object>>>> getTranslations() {
    Map<String, Map<String, Object>> translations = labelService.getAllTranslations();
    return ResponseEntity.ok(ApiResponse.success(translations));
  }
}

