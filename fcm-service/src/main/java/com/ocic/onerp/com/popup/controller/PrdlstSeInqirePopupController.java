/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrdlstSeInqirePopupController.java (fcm-service)
 * 설명        : 품목군 조회 팝업 API 컨트롤러
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.controller;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ocic.onerp.com.popup.dto.request.PrdlstSeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.PrdlstSeInqirePopupListResponse;
import com.ocic.onerp.com.popup.service.PrdlstSeInqirePopupService;
import com.ocic.onerp.common.response.ApiResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Tag(name = "품목군 조회 팝업 API", description = "품목군 조회 팝업에 대한 작업을 수행합니다.")
@Slf4j
@RestController
@RequestMapping("/com/popup")
@RequiredArgsConstructor
@SecurityRequirement(name = "Bearer Authentication")
public class PrdlstSeInqirePopupController {

  private final PrdlstSeInqirePopupService prdlstSeInqirePopupService;

  /**
   * 품목군 조회 팝업 목록 조회
   */
  @Operation(summary = "품목군 조회 팝업 목록 조회", description = "검색조건에 맞는 품목군 조회 팝업 목록을 조회합니다.")
  @GetMapping("/product-sections")
  public ResponseEntity<ApiResponse<List<PrdlstSeInqirePopupListResponse>>> selectPrdlstSeInqirePopupList(
      @Valid @ModelAttribute PrdlstSeInqirePopupSrchRequest request) {
    List<PrdlstSeInqirePopupListResponse> result = prdlstSeInqirePopupService.selectPrdlstSeInqirePopupList(request);
    return ResponseEntity.ok(ApiResponse.success(result));
  }
}
