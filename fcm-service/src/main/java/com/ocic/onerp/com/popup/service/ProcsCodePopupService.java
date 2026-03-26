/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProcsCodePopupService.java (fcm-service)
 * 설명        : 공정코드 조회 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.ProcsCodePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.ProcsCodePopupListResponse;
import com.ocic.onerp.com.popup.mapper.ProcsCodePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ProcsCodePopupService {

  private final ProcsCodePopupMapper procsCodePopupMapper;

  /**
   * 공정코드 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 공정코드 조회 팝업 목록
   */
  public List<ProcsCodePopupListResponse> selectProcsCodePopupList(ProcsCodePopupSrchRequest request) {
    log.debug("공정코드 조회 팝업 목록 조회 요청: {}", request);
    return procsCodePopupMapper.selectProcsCodePopupList(request);
  }
}
