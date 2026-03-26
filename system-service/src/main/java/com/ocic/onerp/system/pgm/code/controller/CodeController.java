/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CodeController.java (system-service)
 * 설명        : 공통코드 관리 API 컨트롤러
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.system.pgm.code.dto.CodeDetailSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeDto;
import com.ocic.onerp.system.pgm.code.dto.CodeSaveRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeTypeSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.OnerpCodeDto;
import com.ocic.onerp.system.pgm.code.dto.OnerpCodeSearchRequest;
import com.ocic.onerp.system.pgm.code.service.CodeService;
import com.ocic.onerp.system.pgm.code.service.CodeService.CodeSaveResult;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "공통코드 API", description = "공통코드 관리에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/system/pgm/code")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class CodeController {

  private final CodeService codeService;

  /**
   * 공통코드 목록 조회 (여러 타입)
   */
  @Operation(summary = "공통코드 목록 조회", description = "여러 타입의 공통코드를 조회합니다.")
  @GetMapping
  public ResponseEntity<ApiResponse<List<CodeDto>>> selectCodeList(
      @Parameter(description = "모듈(SYS:시스템, GL:회계, AR:매출, INV:재고)", required = true) @RequestParam(value = "module", required = true) String module,
      @Parameter(description = "타입 목록 (쉼표로 구분)", required = true) @RequestParam(value = "types", required = true) String types,
      @Parameter(description = "사용여부 필터 (Y: 사용, N: 미사용)", required = false) @RequestParam(value = "enabledFlag", required = false) String enabledFlag,
      @Parameter(description = "날짜 범위 체크 여부", required = false) @RequestParam(value = "checkDateRange", required = false, defaultValue = "true") Boolean checkDateRange,
      @Parameter(description = "코드", required = false) @RequestParam(value = "code", required = false) String code) {

    List<String> typeList = List.of(types.split(","));

    CodeSearchRequest request = CodeSearchRequest.builder()
        .module(module)
        .types(typeList)
        .enabledFlag(enabledFlag)
        .checkDateRange(checkDateRange)
        .code(code)
        .build();

    List<CodeDto> codeList = codeService.selectCodeList(request);
    return ResponseEntity.ok(ApiResponse.success(codeList));
  }

  /**
   * 공통코드 상세 조회 (헤더 + 상세)
   */
  @Operation(summary = "공통코드 상세 조회", description = "특정 타입의 공통코드를 헤더와 상세로 조회합니다.")
  @GetMapping("/detail")
  public ResponseEntity<ApiResponse<List<CodeDto>>> selectCodeDetailList(
      @Parameter(description = "모듈(SYS:시스템, GL:회계, AR:매출, INV:재고)", required = true) @RequestParam(value = "module", required = true) String module,
      @Parameter(description = "타입, 부모코드", required = true) @RequestParam(value = "type", required = true) String type,
      @Parameter(description = "사용여부 필터 (Y: 사용, N: 미사용)", required = false) @RequestParam(value = "enabledFlag", required = false) String enabledFlag,
      @Parameter(description = "날짜 범위 체크 여부", required = false) @RequestParam(value = "checkDateRange", required = false, defaultValue = "true") Boolean checkDateRange,
      @Parameter(description = "속성4", required = false) @RequestParam(value = "attribute4", required = false) String attribute4) {

    CodeDetailSearchRequest request = CodeDetailSearchRequest.builder()
        .module(module)
        .type(type)
        .enabledFlag(enabledFlag)
        .checkDateRange(checkDateRange)
        .attribute4(attribute4)
        .build();

    List<CodeDto> codeList = codeService.selectCodeDetailList(request);
    return ResponseEntity.ok(ApiResponse.success(codeList));
  }

  /**
   * 공통코드 타입 목록 조회 (모듈별 타입 헤더)
   */
  @Operation(summary = "공통코드 타입 목록 조회", description = "모듈별 공통코드 타입 목록(헤더)을 조회합니다.")
  @GetMapping("/types")
  public ResponseEntity<ApiResponse<List<CodeDto>>> selectCodeTypeList(
      @Parameter(description = "모듈(SYS:시스템, GL:회계, AR:매출, INV:재고)", required = true) @RequestParam(value = "module", required = true) String module,
      @Parameter(description = "사용여부 필터 (Y: 사용, N: 미사용)", required = false) @RequestParam(value = "enabledFlag", required = false) String enabledFlag,
      @Parameter(description = "날짜 범위 체크 여부", required = false) @RequestParam(value = "checkDateRange", required = false, defaultValue = "true") Boolean checkDateRange) {

    CodeTypeSearchRequest request = CodeTypeSearchRequest.builder()
        .module(module)
        .enabledFlag(enabledFlag)
        .checkDateRange(checkDateRange)
        .build();

    List<CodeDto> codeList = codeService.selectCodeTypeList(request);
    return ResponseEntity.ok(ApiResponse.success(codeList));
  }

  /**
   * 공통코드 저장 (등록/수정/삭제)
   */
  @Operation(summary = "공통코드 저장", description = "공통코드를 등록/수정/삭제합니다.")
  @PostMapping
  public ResponseEntity<ApiResponse<CodeSaveResult>> saveCodeList(
      @Valid @RequestBody CodeSaveRequest request) {
    CodeSaveResult result = codeService.saveCodeList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * ONERP_CODE 목록 조회
   */
  @Operation(summary = "ONERP_CODE 목록 조회", description = "ONERP_CODE 테이블의 코드 목록을 조회합니다.")
  @GetMapping("/onerp")
  public ResponseEntity<ApiResponse<List<OnerpCodeDto>>> selectOnerpCodeList(
      @Parameter(description = "부모코드 목록 (쉼표로 구분)", required = false) @RequestParam(value = "parentCodes", required = false) String parentCodes,
      @Parameter(description = "사용여부 필터 (Y: 사용, N: 미사용)", required = false) @RequestParam(value = "useYn", required = false) String useYn) {

    if (parentCodes == null || parentCodes.trim().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    List<String> parentCodeList = List.of(parentCodes.split(","));

    OnerpCodeSearchRequest request = OnerpCodeSearchRequest.builder()
        .parentCodes(parentCodeList)
        .useYn(useYn)
        .build();

    List<OnerpCodeDto> codeList = codeService.selectOnerpCodeList(request);
    return ResponseEntity.ok(ApiResponse.success(codeList));
  }
}
