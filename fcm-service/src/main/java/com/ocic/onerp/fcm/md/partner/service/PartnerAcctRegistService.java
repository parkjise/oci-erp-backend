/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctRegistService.java (fcm-service)
 * 설명        : 거래처 계좌 등록 서비스
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerAcctSaveData;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerAcctSaveRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerAcctSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerAcctListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerAcctMaxSeqResponse;
import com.ocic.onerp.fcm.md.partner.mapper.PartnerAcctRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static com.ocic.onerp.fcm.md.partner.dto.response.PartnerAcctListResponse.INOUT_TYPE___OUT;

@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerAcctRegistService {

  private final PartnerAcctRegistMapper partnerAcctRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 거래처 계좌 등록 - 메인 목록 조회
   */
  @Transactional(readOnly = true)
  public List<PartnerAcctListResponse> selectBcncAcnutList(PartnerAcctSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerAcctRegistMapper.selectBcncAcnutList(request);
  }

  /**
   * 거래처 계좌 등록 최대 순번 조회
   */
  @Transactional(readOnly = true)
  public PartnerAcctMaxSeqResponse selectBcncAcnutMaxSeq(PartnerAcctSrchRequest request) {
    if (request == null || !StringUtils.hasText(request.getAsCustno())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerAcctRegistMapper.selectBcncAcnutMaxSeq(request);
  }

  /**
   * 거래처 계좌 등록 저장
   */
  @Transactional
  public void saveBcncAcnut(
      HttpServletRequest httpServletRequest,
      PartnerAcctSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    PartnerAcctSaveData newDefaultAccountData = null;
    PartnerAcctSaveData deletedDefaultAccountData = null;
    for (PartnerAcctSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      
      if ("C".equals(data.getRowStatus())) {
        // 데이터 유효성 검증
        validateBcncAcnutSaveData(data);

        partnerAcctRegistMapper.insertBcncAcnut(data);
        
        // Default 계좌이고 출금(2)인 경우 거래처의 기준 출금 계좌로 설정할 대상으로 기억.
        if (newDefaultAccountData == null
            && "Y".equals(data.getDefaultYn())
            && INOUT_TYPE___OUT.equals(data.getInoutType())) {
          newDefaultAccountData = data;
        }
      } else if ("U".equals(data.getRowStatus())) {
        // 데이터 유효성 검증
        validateBcncAcnutSaveData(data);

        partnerAcctRegistMapper.updateBcncAcnut(data);
        
        // Default 계좌이고 출금(2)인 경우 거래처의 기준 출금 계좌로 설정할 대상으로 기억.
        if (newDefaultAccountData == null
            && "Y".equals(data.getDefaultYn())
            && INOUT_TYPE___OUT.equals(data.getInoutType())) {
          newDefaultAccountData = data;
        }
      } else if ("D".equals(data.getRowStatus())) {
        // 삭제는 Requst Body Validator 외에 추가로 데이터 검증 필요 없음.
        partnerAcctRegistMapper.deleteBcncAcnut(data);

        // 삭제하는 계좌가 기존에 Default 출금 계좌였다면 거래처의 기준 출금 계좌 정보를 초기화하기 위해 기억.
        if (deletedDefaultAccountData == null
            && "Y".equals(data.getDefaultYn())
            && INOUT_TYPE___OUT.equals(data.getInoutType())) {
          deletedDefaultAccountData = data;
        }
      }
    }

    /*
      거래처(CD_CUSTOMER)의 ACCT_NBR, DEPOSITOR, BANK를 수정하거나 NULL화 하는 것이므로, 한 번만 수행하면 됨.
     */
    // 추가/수정 행 중 Default(DEFAULT_YN = 'Y') 출금(INOUT_TYPE = '2') 계좌인 행으로 거래처 정보 수정.
    if (newDefaultAccountData != null) {
      partnerAcctRegistMapper.updateBcncAcnutCustomer(newDefaultAccountData);
      // 추가/수정 행 중 새롭게 기준 출금 계좌로 설정된 것이 없고, 기존 기준 출금 계좌가 삭제되었다면 거래처 정보에서 기준 출금 정보 초기화.
    } else if (deletedDefaultAccountData != null) {
      partnerAcctRegistMapper.clearBcncAcnutCustomer(deletedDefaultAccountData);
    }
  }

  /**
   * 거래처 계좌 데이터 유효성 검증
   */
  private void validateBcncAcnutSaveData(PartnerAcctSaveData data) {
    if (data.getInoutType() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].inoutType"});
    }
  }

  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }
}




