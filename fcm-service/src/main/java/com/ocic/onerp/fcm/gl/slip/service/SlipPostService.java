/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostService.java (fcm-service)
 * 설명        : 전표 전기 서비스
 * 변경이력    :
 * - 2025.12.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostDetailRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostHderRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostSaveRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostSrchRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipPostListResponse;
import com.ocic.onerp.fcm.gl.slip.mapper.SlipPostMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

@Slf4j
@Service
@RequiredArgsConstructor
public class SlipPostService {

  private final SlipPostMapper slipPostMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 전표 전기 목록 조회
   */
  @Transactional(readOnly = true)
  public List<SlipPostListResponse> selectSlipPostList(SlipPostSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    if (!StringUtils.hasText(request.getAsOfficeId())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    if (!StringUtils.hasText(request.getAsFrDate()) || !StringUtils.hasText(request.getAsToDate())) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return slipPostMapper.selectSlipPostList(request);
  }

  /**
   * 전표 전기 저장
   */
  @Transactional
  public void saveSlipPost(SlipPostSaveRequest request) {
    if (request == null || request.getHeaders() == null || request.getDetails() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();

    // 헤더 처리
    for (SlipPostHderRequest header : request.getHeaders()) {
      if (header == null || !StringUtils.hasText(header.getSlpHeaderId())) {
        continue;
      }

      header.setLastUpdatedBy(currentUser);
      header.setProgramId("FCM-SERVICE");
      header.setTerminalId("LOCAL");

      if ("U".equals(header.getRowStatus())) {
        slipPostMapper.updateSlipPostHeader(header);
      }
    }

    // 디테일 처리
    for (SlipPostDetailRequest detail : request.getDetails()) {
      if (detail == null || !StringUtils.hasText(detail.getSlpHeaderId())) {
        continue;
      }

      detail.setLastUpdatedBy(currentUser);
      detail.setProgramId("FCM-SERVICE");
      detail.setTerminalId("LOCAL");

      if ("U".equals(detail.getRowStatus())) {
        slipPostMapper.updateSlipPostDetail(detail);
      }
    }
  }

  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }
}



