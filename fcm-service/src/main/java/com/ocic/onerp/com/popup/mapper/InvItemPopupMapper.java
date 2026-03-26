/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvItemPopupMapper.java (fcm-service)
 * 설명        : 품목 조회 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.23 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import com.ocic.onerp.com.popup.dto.request.InvItemPopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.InvItemPopupListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface InvItemPopupMapper {

  /**
   * 품목 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 품목 조회 팝업 목록
   */
  List<InvItemPopupListResponse> selectInvItemList(
      InvItemPopupSrchRequest request);
}
