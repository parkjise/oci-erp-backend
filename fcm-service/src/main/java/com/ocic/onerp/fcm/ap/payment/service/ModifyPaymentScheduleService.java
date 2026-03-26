/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ModifyPaymentScheduleService.java (fcm-service)
 * 설명        : 지급예정자료수정 서비스
 * 변경이력    :
 * - 2026.02.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.ap.payment.dto.request.ModifyPaymentScheduleSaveData;
import com.ocic.onerp.fcm.ap.payment.dto.request.ModifyPaymentScheduleSaveRequest;
import com.ocic.onerp.fcm.ap.payment.dto.request.ModifyPaymentScheduleSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.ModifyPaymentScheduleListResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.ModifyPaymentScheduleMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ModifyPaymentScheduleService {

  private final ModifyPaymentScheduleMapper modifyPaymentScheduleMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 지급예정자료수정 목록 조회
   *
   * @return 지급예정자료수정 목록
   */
  @Transactional(readOnly = true)
  public List<ModifyPaymentScheduleListResponse> selectModifyPaymentScheduleList(
      ModifyPaymentScheduleSrchRequest request) {
    List<ModifyPaymentScheduleListResponse> list = modifyPaymentScheduleMapper.selectModifyPaymentScheduleList(request);
    ArrayList<ModifyPaymentScheduleListResponse> result = new ArrayList<>(list.size());
    // 신청금액 - 기지금액 - 선급정산 이 0원인 항목은 결과에서 제외.
    for (ModifyPaymentScheduleListResponse item : list) {
      if (item.getJan().compareTo(BigDecimal.ZERO) == 0) {
        continue;
      }
      result.add(item);
    }
    return result;
  }

  /**
   * 지급예정자료수정 업데이트
   *
   */
  @Transactional(readOnly = false)
  public void saveModifyPaymentScheduleList(
      ModifyPaymentScheduleSaveRequest request,
      HttpServletRequest httpServletRequest) {

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    for (ModifyPaymentScheduleSaveData saveData : request.getList()) {
      saveData.setLastUpdatedBy(currentUser);
      saveData.setTerminalId(publicIp);
      modifyPaymentScheduleMapper.updateModifyPaymentScheduleList(saveData);
    }

    return;
  }

  /**
   * 현재 사용자 조회
   *
   * @return 현재 사용자 ID
   */
  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }

}
