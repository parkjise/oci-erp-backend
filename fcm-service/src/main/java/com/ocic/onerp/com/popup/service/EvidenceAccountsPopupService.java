/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EvidenceAccountsPopupService.java (fcm-service)
 * 설명        : 증빙 계정 조회 팝업 Service
 * 변경이력    :
 * - 2026.02.20 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import com.ocic.onerp.com.popup.dto.request.EvidenceAccountsPopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.EvidenceAccountsPopupListResponse;
import com.ocic.onerp.com.popup.mapper.EvidenceAccountsPopupMapper;

import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class EvidenceAccountsPopupService {

  private final EvidenceAccountsPopupMapper evidenceAccountsPopupMapper;

  /**
   * 증빙 계정 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 증빙 계정 조회 팝업 목록
   */
  public List<EvidenceAccountsPopupListResponse> selectEvidenceAccountsList(
      EvidenceAccountsPopupSrchRequest request) {
    return evidenceAccountsPopupMapper.selectEvidenceAccountsList(request);
  }
}
