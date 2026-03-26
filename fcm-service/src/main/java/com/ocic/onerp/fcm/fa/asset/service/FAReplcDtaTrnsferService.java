/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferService.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관 서비스
 * 변경이력    :
 * - 2026.01.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferProceedData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcDtaTrnsferListResponse;
import com.ocic.onerp.fcm.fa.asset.mapper.FAReplcDtaTrnsferMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FAReplcDtaTrnsferService {

  private final FAReplcDtaTrnsferMapper fAReplcDtaTrnsferMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 고정자산 대체자료 이관 목록 조회
   *
   * @return 고정자산 대체자료 이관 목록
   */
  @Transactional(readOnly = true)
  public List<FAReplcDtaTrnsferListResponse> selectFAReplcDtaTrnsferList(
      FAReplcDtaTrnsferSrchRequest request) {
    if ("N".equals(request.getAsAssetYn())
        && "N".equals(request.getAsCipYn())
        && "N".equals(request.getAsInvYn())) {
      return Collections.emptyList();
    }
//    if ("Y".equals(request.getAsInvYn()) && "I".equals(request.getAsType())) {
//    }
    List<FAReplcDtaTrnsferListResponse> result = fAReplcDtaTrnsferMapper.selectFAReplcDtaTrnsferList(request);

    Collections.sort(result);
    return result;
  }

  /**
   * 고정자산 대체자료 이관/취소 진행
   */
  @Transactional(readOnly = false)
  public void saveFAReplcDtaTrnsferList(
      FAReplcDtaTrnsferRequest request,
      HttpServletRequest httpServletRequest) {
    FAReplcDtaTrnsferSrchRequest apSrchRequest = FAReplcDtaTrnsferSrchRequest.builder()
        .asType(request.getStatus())
        .asOfficeId(request.getAsOfficeId())
        .asOrgId(request.getAsOrgId())
        .asToDate(request.getAsToDate())
        .build();
    FAReplcDtaTrnsferSrchRequest cipSrchRequest = FAReplcDtaTrnsferSrchRequest.builder()
        .asType(request.getStatus())
        .asOfficeId(request.getAsOfficeId())
        .asOrgId(request.getAsOrgId())
        .asToDate(request.getAsToDate())
        .build();
    FAReplcDtaTrnsferSrchRequest invSrchRequest = FAReplcDtaTrnsferSrchRequest.builder()
        .asType(request.getStatus())
        .asOfficeId(request.getAsOfficeId())
        .asOrgId(request.getAsOrgId())
        .asToDate(request.getAsToDate())
        .build();
    for (FAReplcDtaTrnsferData data : request.getList()) {
      FAReplcDtaTrnsferSrchRequest srchRequest = null;
      if ("AP".equals(data.getType())) {
        srchRequest = apSrchRequest;
      } else if ("CIP".equals(data.getType())) {
        srchRequest = cipSrchRequest;
      } else if ("INV".equals(data.getType())) {
        srchRequest = invSrchRequest;
      }
      if (srchRequest != null) {
        srchRequest.getIdList().add(Long.parseLong(data.getId()));
      }
    }
    List<FAReplcDtaTrnsferListResponse> apList = null;
    List<FAReplcDtaTrnsferListResponse> cipList = null;
    List<FAReplcDtaTrnsferListResponse> invList = null;
    if (apSrchRequest.getIdList().isEmpty()) {
      apList = Collections.emptyList();
    } else {
      apList = fAReplcDtaTrnsferMapper.selectApOfFAReplcDtaTrnsferList(apSrchRequest);
    }
    if (cipSrchRequest.getIdList().isEmpty()) {
      cipList = Collections.emptyList();
    } else {
      cipList = fAReplcDtaTrnsferMapper.selectCipOfFAReplcDtaTrnsferList(cipSrchRequest);
    }
    if (invSrchRequest.getIdList().isEmpty()) {
      invList = Collections.emptyList();
    } else {
      invList = fAReplcDtaTrnsferMapper.selectInvOfFAReplcDtaTrnsferList(invSrchRequest);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    if ("I".equals(request.getStatus())) {
      // 이관 진행
      Long massId = fAReplcDtaTrnsferMapper.getNextValOfMassId();
      if (massId == null) {
        // 시퀀스 값 가져오지 못함.
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      proceedTrnsfer(massId, apList, currentUser, publicIp);
      proceedTrnsfer(massId, cipList, currentUser, publicIp);
      proceedTrnsfer(massId, invList, currentUser, publicIp);
    } else if ("C".equals(request.getStatus())) {
      // 이관 취소
      cancelTrnsfer(apList, currentUser, publicIp);
      cancelTrnsfer(cipList, currentUser, publicIp);
      cancelTrnsfer(invList, currentUser, publicIp);
    }
    return;
  }

  private void proceedTrnsfer(
      long massId,
      List<FAReplcDtaTrnsferListResponse> list,
      String currentUser,
      String publicIp) {
    if (list == null || list.isEmpty()) {
      return;
    }
    for (FAReplcDtaTrnsferListResponse row : list) {
      // 이관하지 않은 상태여야 이관 가능
      if (!"N".equals(row.getFaInterface())) {
        continue;
      }
      Long faInterfaceId = fAReplcDtaTrnsferMapper.getNextValOfFaInterfaceId();
      if (faInterfaceId == null) {
        // 시퀀스 값 가져오지 못함.
        throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
      }
      FAReplcDtaTrnsferProceedData data = new FAReplcDtaTrnsferProceedData(
          row,
          massId,
          faInterfaceId,
          currentUser,
          publicIp
      );
      fAReplcDtaTrnsferMapper.proceedTrnsfer(data);
      fAReplcDtaTrnsferMapper.updateDataInProceedTrnsfer(data);
    }
  }

  private void cancelTrnsfer(
      List<FAReplcDtaTrnsferListResponse> list,
      String currentUser,
      String publicIp) {
    if (list == null || list.isEmpty()) {
      return;
    }
    for (FAReplcDtaTrnsferListResponse row : list) {
      // 이관한 상태여야 취소 가능
      if (!"Y".equals(row.getFaInterface())) {
        continue;
      }

      if ("Y".equals(row.getIoChk())) {
        // 고정자산화 되어 있으므로 이관취소 불가능. 먼저 등재취소해야 삭제 가능.
        throw new OnerpBizException(ErrorCode.INVALID_INPUT);
      }

      FAReplcDtaTrnsferProceedData data = new FAReplcDtaTrnsferProceedData(
          row,
          currentUser,
          publicIp
      );
      fAReplcDtaTrnsferMapper.cancelTrnsfer(data);
      fAReplcDtaTrnsferMapper.updateDataInCancelTrnsfer(data);
    }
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
