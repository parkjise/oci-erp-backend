/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SelngSlipInqireService.java (fcm-service)
 * 설명        : 매출전표 조회 Service
 * 변경이력    :
 * - 2025.12.XX : 최초 작성
 */
package com.ocic.onerp.fcm.ar.sales.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ar.sales.dto.request.SelngSlipInqireSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngSlipInqireListResponse;
import com.ocic.onerp.fcm.ar.sales.mapper.SelngSlipInqireMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class SelngSlipInqireService {

  private final SelngSlipInqireMapper selngSlipInqireMapper;

  /**
   * 매출전표 목록 조회
   * 
   * @param request 검색 조건
   * @return 매출전표 목록
   */
  @Transactional(readOnly = true)
  public List<SelngSlipInqireListResponse> selectSelngSlipInqireList(SelngSlipInqireSrchRequest request) {
    log.debug("매출전표 목록 조회 요청: {}", request);
    
    // 파라미터 기본값 설정
    if (request.getTransferYn() == null || request.getTransferYn().isEmpty()) {
      request.setTransferYn("%");
    }
    if (request.getOrdNo() == null || request.getOrdNo().isEmpty()) {
      request.setOrdNo("%");
    }
    if (request.getShipNo() == null || request.getShipNo().isEmpty()) {
      request.setShipNo("%");
    }
    if (request.getBcncCode() == null || request.getBcncCode().isEmpty()) {
      request.setBcncCode("%");
    }
    if (request.getSalesDept() == null || request.getSalesDept().isEmpty()) {
      request.setSalesDept("%");
    }
    if (request.getSalesMan() == null || request.getSalesMan().isEmpty()) {
      request.setSalesMan("%");
    }
    
    return selngSlipInqireMapper.selectSelngSlipInqireList(request);
  }
}

