/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MyVoucherSummaryController.java (fcm-service)
 * 설명        : 홈 대시보드 나의 전표현황 API
 */
package com.ocic.onerp.main.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ocic.onerp.common.response.ApiResponse;
import com.ocic.onerp.main.dto.MyVoucherStatRow;
import com.ocic.onerp.main.service.MyVoucherSummaryService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;

@Tag(name = "메인(홈)", description = "대시보드 위젯용 API")
@RestController
@RequestMapping("/fcm/main/my-vouchers")
@RequiredArgsConstructor
public class MyVoucherSummaryController {

  private final MyVoucherSummaryService myVoucherSummaryService;

  @Operation(summary = "나의 전표현황 집계", description = "당월 1일~오늘, 로그인 사용자 기준 전표 결재 상태별 건수")
  @GetMapping("/summary")
  public ResponseEntity<ApiResponse<List<MyVoucherStatRow>>> getSummary() {
    return ResponseEntity
        .ok(ApiResponse.success(myVoucherSummaryService.getSummaryForCurrentUser()));
  }
}
