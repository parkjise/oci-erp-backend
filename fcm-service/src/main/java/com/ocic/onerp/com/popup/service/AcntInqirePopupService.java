/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcntInqirePopupService.java (fcm-service)
 * 설명        : 계정조회 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.AcntInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AcntInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.AcntInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AcntInqirePopupService {
  
  private final AcntInqirePopupMapper acntInqirePopupMapper;
  
  /**
   * 계정조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 계정조회 팝업 목록
   */
  public List<AcntInqirePopupListResponse> selectAcntInqirePopupList(AcntInqirePopupSrchRequest request) {
    log.debug("계정조회 팝업 목록 조회 요청: {}", request);
    return acntInqirePopupMapper.selectAcntInqirePopupList(request);
  }
}

