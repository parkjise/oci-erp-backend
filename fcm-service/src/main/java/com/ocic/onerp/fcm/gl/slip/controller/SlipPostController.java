/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostController.java (fcm-service)
 * 설명        : 전표 전기 API 컨트롤러
 * 변경이력    :
 * - 2025.12.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.controller;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostSaveRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostSrchRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipPostListResponse;
import com.ocic.onerp.fcm.gl.slip.service.SlipPostService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "전표 전기 API", description = "전표 전기에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/fcm/gl/slip")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class SlipPostController {

  private final SlipPostService slipPostService;

  /**
   * 전표 전기 목록 조회
   */
  @Operation(summary = "전표전기 조회", description = "검색조건에 맞는 전표 전기 목록을 조회합니다.")
  @PostMapping("/selectSlipPostList")
  public ResponseEntity<ApiResponse<List<SlipPostListResponse>>> selectSlipPostList(
      @Valid @RequestBody SlipPostSrchRequest request) {
    List<SlipPostListResponse> result = slipPostService.selectSlipPostList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }

  /**
   * 전표 전기 저장
   */
  @Operation(summary = "전표전기 저장", description = "전표 전기 정보를 저장합니다.")
  @PostMapping("/saveSlipPost")
  public ResponseEntity<ApiResponse<Void>> saveSlipPost(
      @Valid @RequestBody SlipPostSaveRequest request) {
    slipPostService.saveSlipPost(request);
    return ResponseEntity.ok(ApiResponse.success(null));
  }
}



