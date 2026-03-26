/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrdlstCodeInqirePopupService.java (fcm-service)
 * 설명        : 품목코드 조회 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.PrdlstCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.PrdlstCodeInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.PrdlstCodeInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrdlstCodeInqirePopupService {

  private final PrdlstCodeInqirePopupMapper prdlstCodeInqirePopupMapper;

  /**
   * 품목코드 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 품목코드 조회 팝업 목록
   */
  public List<PrdlstCodeInqirePopupListResponse> selectPrdlstCodeInqirePopupList(
      PrdlstCodeInqirePopupSrchRequest request) {
    log.debug("품목코드 조회 팝업 목록 조회 요청: {}", request);
    return prdlstCodeInqirePopupMapper.selectPrdlstCodeInqirePopupList(request);
  }
}
