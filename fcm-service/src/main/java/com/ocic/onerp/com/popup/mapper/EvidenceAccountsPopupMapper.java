/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EvidenceAccountsPopupMapper.java (fcm-service)
 * 설명        : 증빙 계정 조회 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.20 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import com.ocic.onerp.com.popup.dto.request.EvidenceAccountsPopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.EvidenceAccountsPopupListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface EvidenceAccountsPopupMapper {

  /**
   * 증빙 계정 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 증빙 계정 조회 팝업 목록
   */
  List<EvidenceAccountsPopupListResponse> selectEvidenceAccountsList(
      EvidenceAccountsPopupSrchRequest request);
}
