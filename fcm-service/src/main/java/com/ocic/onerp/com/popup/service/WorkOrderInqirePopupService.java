/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkOrderInqirePopupService.java (fcm-service)
 * 설명        : 작업지시(W/O) 조회 팝업 Service
 * 변경이력    :
 * - 2026.02.05 : (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.com.popup.dto.request.WorkOrderInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.WorkOrderInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.WorkOrderInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class WorkOrderInqirePopupService {

  private final WorkOrderInqirePopupMapper workOrderInqirePopupMapper;

  /**
   * 작업지시(W/O) 조회 팝업 목록 조회
   *
   * @param request 검색 조건
   * @return 작업지시(W/O) 조회 팝업 목록
   */
  @Transactional(readOnly = true)
  public List<WorkOrderInqirePopupListResponse> selectWorkOrderInqirePopupList(WorkOrderInqirePopupSrchRequest request) {
    log.debug("작업지시(W/O) 조회 팝업 목록 조회 요청: {}", request);
    return workOrderInqirePopupMapper.selectWorkOrderInqirePopupList(request);
  }
}
