/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MyVoucherSummaryService.java (fcm-service)
 * 설명        : 홈 나의 전표현황 집계 서비스
 */
package com.ocic.onerp.main.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.main.dto.MyVoucherStatRow;
import com.ocic.onerp.main.dto.MyVoucherSummaryParam;
import com.ocic.onerp.main.mapper.MyVoucherSummaryMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class MyVoucherSummaryService {

  private final MyVoucherSummaryMapper myVoucherSummaryMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 로그인 사용자·사업장 기준 전표 결재 상태별 건수 (당월 1일 ~ 오늘)
   */
  public List<MyVoucherStatRow> getSummaryForCurrentUser() {
    String officeId = securityContextUtils.getCurrentOfficeId().orElse("");
    String userId = securityContextUtils.getCurrentUserIdOrSystem();
    MyVoucherSummaryParam param = MyVoucherSummaryParam.builder()
        .officeId(officeId)
        .userId(userId)
        .allUsers(false)
        .build();
    return myVoucherSummaryMapper.selectMyVoucherSummary(param);
  }
}
