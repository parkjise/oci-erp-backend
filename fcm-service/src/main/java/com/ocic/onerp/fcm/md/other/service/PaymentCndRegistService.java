/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCndRegistService.java (fcm-service)
 * 설명        : 지급조건 등록 서비스
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.PaymentCndRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.PaymentCndRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PaymentCndRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.PaymentCndRegistListResponse;
import com.ocic.onerp.fcm.md.other.mapper.PaymentCndRegistMapper;

import jakarta.servlet.http.HttpServletRequest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentCndRegistService {

  private final PaymentCndRegistMapper paymentCndRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 지급조건 등록 메인 목록 조회
   * 
   * @param request 조회 요청
   * @return 지급조건 목록
   */
  @Transactional(readOnly = true)
  public List<PaymentCndRegistListResponse> selectPaymentCndRegistList(
      PaymentCndRegistSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return paymentCndRegistMapper.selectPaymentCndRegistList(request);
  }

  /**
   * 지급조건 등록 메인 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void savePaymentCndRegist(
      HttpServletRequest httpServletRequest,
      PaymentCndRegistSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    
    log.info("지급조건 등록 메인 저장 시작");
    
    for (PaymentCndRegistData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      // 삭제(D)가 아닌 작업에서 필수 필드들
      if (!"D".equals(data.getRowStatus())) {
        if (data.getTermsName() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].termsName"});
        }
        if (data.getTermsType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].termsType"});
        }
        if (data.getHolidayPayType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].holidayPayType"});
        }
        if (data.getUseYn() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].useYn"});
        }
      }

      if ("C".equals(data.getRowStatus())) {
        paymentCndRegistMapper.insertPaymentCndRegist(data);
      } else if ("U".equals(data.getRowStatus())) {
        paymentCndRegistMapper.updatePaymentCndRegist(data);
      } else if ("D".equals(data.getRowStatus())) {
        paymentCndRegistMapper.deletePaymentCndRegist(data);
      }
    }
    
    log.info("지급조건 등록 메인 저장 완료");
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
