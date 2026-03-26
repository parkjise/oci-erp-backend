/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CrrncyKndPopupService.java (fcm-service)
 * 설명        : 화폐종류 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.CrrncyKndPopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.CrrncyKndPopupListResponse;
import com.ocic.onerp.com.popup.mapper.CrrncyKndPopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CrrncyKndPopupService {

  private final CrrncyKndPopupMapper crrncyKndPopupMapper;

  /**
   * 화폐종류 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 화폐종류 팝업 목록
   */
  public List<CrrncyKndPopupListResponse> selectCrrncyKndPopupList(CrrncyKndPopupSrchRequest request) {
    log.debug("화폐종류 팝업 목록 조회 요청: {}", request);
    return crrncyKndPopupMapper.selectCrrncyKndPopupList(request);
  }
}
