/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrjctInqirePopupService.java (fcm-service)
 * 설명        : 프로젝트 조회 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.PrjctInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.PrjctInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.PrjctInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrjctInqirePopupService {

  private final PrjctInqirePopupMapper prjctInqirePopupMapper;

  /**
   * 프로젝트 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 프로젝트 조회 팝업 목록
   */
  public List<PrjctInqirePopupListResponse> selectPrjctInqirePopupList(PrjctInqirePopupSrchRequest request) {
    log.debug("프로젝트 조회 팝업 목록 조회 요청: {}", request);
    return prjctInqirePopupMapper.selectPrjctInqirePopupList(request);
  }
}
