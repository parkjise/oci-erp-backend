/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCodeRegistService.java (fcm-service)
 * 설명        : 계정코드 등록 서비스
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
 * - 2026.01.21 : Refactoring (AcntCode -> AcctCodeRegist)
 */
package com.ocic.onerp.fcm.md.account.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSaveData;
import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.AcctCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AcctCodeRegistHighResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctCodeRegistListResponse;
import com.ocic.onerp.fcm.md.account.mapper.AcctCodeRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AcctCodeRegistService {

  private final AcctCodeRegistMapper acctCodeRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 계정코드 목록 조회
   */
  @Transactional(readOnly = true)
  public List<AcctCodeRegistListResponse> selectAcctCodeRegistList(AcctCodeRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 없으면 기본값 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return acctCodeRegistMapper.selectAcctCodeRegistList(request);
  }

  /**
   * 계정코드 상위 계정 정보 조회
   */
  @Transactional(readOnly = true)
  public AcctCodeRegistHighResponse selectAcctCodeRegistHigh(AcctCodeRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 없으면 기본값 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    if (request.getAsAccCode() == null || request.getAsAccCode().isEmpty()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] { "asAccCode" });
    }
    return acctCodeRegistMapper.selectAcctCodeRegistHigh(request);
  }

  /**
   * 계정코드 벌크 저장(생성/수정/삭제)
   */
  @Transactional(readOnly = false)
  public void saveAcctCodeRegist(
      HttpServletRequest httpServletRequest,
      AcctCodeRegistSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    for (AcctCodeRegistSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      switch (data.getRowStatus()) {
        case "C": {
          acctCodeRegistMapper.insertAcctCodeRegist(data);
          break;
        }
        case "U": {
          acctCodeRegistMapper.updateAcctCodeRegist(data);
          break;
        }
        case "D": {
          acctCodeRegistMapper.deleteAcctCodeRegist(data);
          break;
        }
        default: {
          // rowStatus는 Validation으로 C/U/D만 들어올 수 밖에 없지만.
          throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
      }
    }
    return;
  }

  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }
}
