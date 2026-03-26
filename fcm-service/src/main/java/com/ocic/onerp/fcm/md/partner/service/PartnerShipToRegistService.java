/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToRegistService.java (fcm-service)
 * 설명        : 거래처 SHIP TO 등록 서비스
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToPopSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToCustResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToPopSrchResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToShipResponse;
import com.ocic.onerp.fcm.md.partner.mapper.PartnerShipToRegistMapper;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerShipToRegistService {

  private final PartnerShipToRegistMapper partnerShipToRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 거래처 SHIP TO 등록 - 목록 조회
   */
  @Transactional(readOnly = true)
  public List<PartnerShipToListResponse> selectBcncShipToList(PartnerShipToSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerShipToRegistMapper.selectBcncShipToList(request);
  }

  /**
   * 거래처 SHIP TO 등록 - 거래처 정보 조회
   */
  @Transactional(readOnly = true)
  public PartnerShipToCustResponse selectBcncShipToCust(PartnerShipToSrchRequest request) {
    if (request == null || !StringUtils.hasText(request.getAsCustno())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerShipToRegistMapper.selectBcncShipToCust(request);
  }

  /**
   * 거래처 SHIP TO 등록 - 단일 조회
   */
  @Transactional(readOnly = true)
  public PartnerShipToShipResponse selectBcncShipToShip(PartnerShipToSrchRequest request) {
    if (request == null || !StringUtils.hasText(request.getAsShipId())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return partnerShipToRegistMapper.selectBcncShipToShip(request);
  }

  // 거래처 SHIP TO 저장은 거래처 등록에서 함께 수행함.
//  /**
//   * 거래처 SHIP TO 등록 - 저장
//   */
//  @Transactional
//  public void saveBcncShipTo(
//      HttpServletRequest httpServletRequest,
//      BcncShipToSaveRequest request) {
//    if (request == null) {
//      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
//    }
//
//    String currentUser = getCurrentUser();
//    String publicIp = IpUtil.getPublicIp(httpServletRequest);
//
//    for (BcncShipToSaveData data : request.getList()) {
//      // 유효성 검증 수행
//      validateBcncShipToSaveRequest(data);
//
//      data.setLastUpdatedBy(currentUser);
//      data.setTerminalId(publicIp);
//
//      if ("C".equals(data.getRowStatus())) {
//        // 생성(C)시 시퀀스 조회하여 PK로 사용
//        Integer shipId = bcncShipToRegistMapper.getShipSeq();
//        data.setShipId(String.valueOf(shipId));
//        bcncShipToRegistMapper.insertBcncShipTo(data);
//      } else if ("U".equals(data.getRowStatus())) {
//        bcncShipToRegistMapper.updateBcncShipTo(data);
//        // Hard Delete 는 금지하고, 사용여부 변경의 Soft Delete 로 한다.
////      } else if ("D".equals(data.getRowStatus())) {
////        bcncShipToRegistMapper.deleteBcncShipTo(data);
//      }
//    }
//
//    return;
//  }

  /**
   * 팝업 검색 - 거래처 SHIP TO 검색
   */
  @Transactional(readOnly = true)
  public List<PartnerShipToPopSrchResponse> searchBcncShopToList(PartnerShipToPopSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerShipToRegistMapper.searchBcncShopToList(request);
  }

  // 거래처 SHIP TO 저장은 거래처 등록에서 함께 수행함.
//  /**
//   * 거래처 SHIP TO 데이터 유효성 검증
//   */
//  public void validateBcncShipToSaveRequest(BcncShipToSaveData data) {
//    // 생성(C)이 아니라 수정(U)/삭제(D)일 땐 PK인 shipId가 필수임.
//    if (!"C".equals(data.getRowStatus())
//        && data.getShipId() == null) {
//      throw new OnerpBizException("MSG_CM_2482", new Object[] {"shipToList[].shipId"});
//    }
//    // 생성(C)일 땐 어느 거래처의 배송지가 될지 custno가 필수임.
//    if ("C".equals(data.getRowStatus())
//        && data.getCustno() == null) {
//      throw new OnerpBizException("MSG_CM_2482", new Object[] {"shipToList[].custno"});
//    }
//  }

  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }
}
