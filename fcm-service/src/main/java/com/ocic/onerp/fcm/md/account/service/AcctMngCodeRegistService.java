/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeRegistService.java (fcm-service)
 * 설명        : 회계관리코드 등록 서비스
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.account.dto.request.AcctMngCodeSaveData;
import com.ocic.onerp.fcm.md.account.dto.request.AcctMngCodeSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.AcctMngCodeSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeDetailResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeMgmtDivCodeListResponse;
import com.ocic.onerp.fcm.md.account.mapper.AcctMngCodeRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static com.ocic.onerp.fcm.md.account.dto.response.AcctMngCodeDetailResponse.MODULE___ACCOUNTING;

@Slf4j
@Service
@RequiredArgsConstructor
public class AcctMngCodeRegistService {

  private final AcctMngCodeRegistMapper acctMngCodeRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 회계관리코드 등록 - 관리구분코드 목록 조회
   * 
   * @param request 조회 요청
   * @return 관리구분코드 목록
   */
  @Transactional(readOnly = true)
  public List<AcctMngCodeMgmtDivCodeListResponse> selectMgmtDivCodeList(
      AcctMngCodeSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return acctMngCodeRegistMapper.selectMgmtDivCodeList(request);
  }

  /**
   * 회계관리코드 등록 - 목록 조회
   * 
   * @param request 조회 요청
   * @return 회계관리코드 목록
   */
  @Transactional(readOnly = true)
  public List<AcctMngCodeListResponse> selectAcctMngCodeList(AcctMngCodeSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return acctMngCodeRegistMapper.selectAcctMngCodeList(request);
  }

  /**
   * 회계관리코드 등록 - 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveAcctMngCode(
      HttpServletRequest httpServletRequest,
      AcctMngCodeSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    for (AcctMngCodeSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      // ACCT.CMETC 에 데이터 복제하기 위해 반영된 항목 혹은 제거될 항목 데이터 가져올 준비.
      AcctMngCodeDetailResponse oldOne = null;
      AcctMngCodeDetailResponse newOne = null;
      AcctMngCodeSrchRequest srchRequest =
          AcctMngCodeSrchRequest.builder()
              .asOfficeId(data.getOfficeId())
              .asModule(data.getModule())
              .asType(data.getType())
              .asCode(data.getCode())
              .build();

      if ("C".equals(data.getRowStatus())) {
        acctMngCodeRegistMapper.createAcctMngCode(data);
        newOne = acctMngCodeRegistMapper.selectAcctMngCodeDetail(srchRequest);
      } else if ("U".equals(data.getRowStatus())) {
        acctMngCodeRegistMapper.updateAcctMngCode(data);
        newOne = acctMngCodeRegistMapper.selectAcctMngCodeDetail(srchRequest);
      } else if ("D".equals(data.getRowStatus())) {
        oldOne = acctMngCodeRegistMapper.selectAcctMngCodeDetail(srchRequest);
        acctMngCodeRegistMapper.deleteAcctMngCode(data);
      }

      /*
        (기존 APPS.ONERP_CODES_GL_TRG 동작)
        생성/수정/삭제한 회계관리코드의 module이 GL이면
        APPS.ONERP_CODES의 데이터 일부를 ACCT.CMETC에 복제.
       */
      if (MODULE___ACCOUNTING.equals(data.getModule())) {
        cloneToAcctCmetc(data, oldOne, newOne);
      }
    }
    return;
  }

  /**
   * (기존 APPS.ONERP_CODES_GL_TRG 동작)
   * 생성/수정/삭제한 회계관리코드의 module이 GL이면
   * APPS.ONERP_CODES의 데이터 일부를 ACCT.CMETC에 복제.
   */
  private void cloneToAcctCmetc(
      AcctMngCodeSaveData data,
      AcctMngCodeDetailResponse oldOne,
      AcctMngCodeDetailResponse newOne
  ) {
    if ("D".equals(data.getRowStatus())) {
      // 삭제(D)는 기존 데이터가 존재해야 함.
      if (oldOne == null) {
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      acctMngCodeRegistMapper.deleteAcctCmetc(oldOne);
    } else if ("C".equals(data.getRowStatus()) || "U".equals(data.getRowStatus())) {
      // 생성(C), 수정(U)은 반영된 데이터가 존재해야 함.
      if (newOne == null) {
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      Integer existCount = acctMngCodeRegistMapper.selectCountAcctCmetc(newOne);
      if (existCount == null || existCount == 0) {
        acctMngCodeRegistMapper.insertAcctCmetc(newOne);
      } else if (existCount > 0) {
        acctMngCodeRegistMapper.updateAcctCmetc(newOne);
      }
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
