/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrdlstSeInqirePopupService.java (fcm-service)
 * 설명        : 품목군 조회 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.PrdlstSeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.PrdlstSeInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.PrdlstSeInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrdlstSeInqirePopupService {

  private final PrdlstSeInqirePopupMapper prdlstSeInqirePopupMapper;

  /**
   * 품목군 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 품목군 조회 팝업 목록
   */
  public List<PrdlstSeInqirePopupListResponse> selectPrdlstSeInqirePopupList(PrdlstSeInqirePopupSrchRequest request) {
    log.debug("품목군 조회 팝업 목록 조회 요청: {}", request);
    return prdlstSeInqirePopupMapper.selectPrdlstSeInqirePopupList(request);
  }
}
