/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankAcctRegistService.java (fcm-service)
 * 설명        : 은행계좌 등록 서비스
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 * - 2026.02.02 : BankAcnutRegist → BankAcctRegist 명칭 변경
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.BankAcctRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.BankAcctRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.BankAcctRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.BankAcctRegistListResponse;
import com.ocic.onerp.fcm.md.other.mapper.BankAcctRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BankAcctRegistService {

  private final BankAcctRegistMapper bankAcctRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 은행계좌 등록 메인 목록 조회
   *
   * @param request 조회 요청
   * @return 은행계좌 목록
   */
  @Transactional(readOnly = true)
  public List<BankAcctRegistListResponse> selectBankAcctRegistList(BankAcctRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return bankAcctRegistMapper.selectBankAcctRegistList(request);
  }

  /**
   * 은행계좌 등록 메인 저장
   *
   * @param request 저장 요청
   */
  @Transactional
  public void saveBankAcctRegist(
      HttpServletRequest httpServletRequest,
      BankAcctRegistSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    log.info("은행계좌 등록 메인 저장 시작");

    for (BankAcctRegistData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      if ("C".equals(data.getRowStatus())) {
        bankAcctRegistMapper.insertBankAcctRegist(data);
      } else if ("U".equals(data.getRowStatus())) {
        bankAcctRegistMapper.updateBankAcctRegist(data);
      } else if ("D".equals(data.getRowStatus())) {
        bankAcctRegistMapper.deleteBankAcctRegist(data);
      }
    }

    log.info("은행계좌 등록 메인 저장 완료");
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
