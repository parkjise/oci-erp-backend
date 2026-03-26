/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DeptInqirePopupService.java (fcm-service)
 * 설명        : 부서 조회 팝업 Service
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.DeptInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.DeptInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.DeptInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class DeptInqirePopupService {

  private final DeptInqirePopupMapper deptInqirePopupMapper;

  /**
   * 부서 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 부서 조회 팝업 목록
   */
  public List<DeptInqirePopupListResponse> selectDeptInqirePopupList(DeptInqirePopupSrchRequest request) {
    log.debug("부서 조회 팝업 목록 조회 요청: {}", request);
    return deptInqirePopupMapper.selectDeptInqirePopupList(request);
  }
}
