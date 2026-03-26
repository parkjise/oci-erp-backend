/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BcncInqirePopupService.java (fcm-service)
 * 설명        : 거래처 조회 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.BcncInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.BcncInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.BcncInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BcncInqirePopupService {

  private final BcncInqirePopupMapper bcncInqirePopupMapper;

  /**
   * 거래처 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 거래처 조회 팝업 목록
   */
  public List<BcncInqirePopupListResponse> selectBcncInqirePopupList(BcncInqirePopupSrchRequest request) {
    log.debug("거래처 조회 팝업 목록 조회 요청: {}", request);
    return bcncInqirePopupMapper.selectBcncInqirePopupList(request);
  }
}
