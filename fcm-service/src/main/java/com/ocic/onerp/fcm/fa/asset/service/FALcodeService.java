/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FALcodeService.java (fcm-service)
 * 설명        : 고정자산 대분류 서비스
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.fa.asset.dto.request.FALcodeSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FALcodeSaveRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FALcodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FALcodeResponse;
import com.ocic.onerp.fcm.fa.asset.mapper.FALcodeMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FALcodeService {

  private final FALcodeMapper fALcodeMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 고정자산 대분류 목록 조회
   * @return 고정자산 대분류 목록
   */
  @Transactional(readOnly = true)
  public List<FALcodeResponse> selectFALcodeList(FALcodeSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return fALcodeMapper.selectFALcodeList(request);
  }

  /**
   * 고정자산 대분류 저장
   */
  @Transactional(readOnly = false)
  public void saveFALcodeList(FALcodeSaveRequest request,
      HttpServletRequest httpServletRequest) {
    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    List<FALcodeSaveData> deleteList = new ArrayList<>();
    List<FALcodeSaveData> updateList = new ArrayList<>();
    List<FALcodeSaveData> createList = new ArrayList<>();
    for (FALcodeSaveData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);
      if ("C".equals(data.getRowStatus())) {
        createList.add(data);
      } else if ("U".equals(data.getRowStatus())) {
        updateList.add(data);
      } else if ("D".equals(data.getRowStatus())) {
        deleteList.add(data);
      }
    }
    for (FALcodeSaveData data : deleteList) {
      fALcodeMapper.deleteFALcode(data);
    }
    for (FALcodeSaveData data : updateList) {
      fALcodeMapper.updateFALcode(data);
    }
    for (FALcodeSaveData data : createList) {
      Long existCount = fALcodeMapper.selectCountLcodePK(data);
      if (existCount > 0L) {
        throw new OnerpBizException("이미 해당 대분류코드의 대분류가 존재합니다.");
      }

      fALcodeMapper.insertFALcode(data);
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
