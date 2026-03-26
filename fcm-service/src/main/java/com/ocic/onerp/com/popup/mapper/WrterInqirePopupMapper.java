/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WrterInqirePopupMapper.java (fcm-service)
 * 설명        : 작성자 조회 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.18 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.WrterInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.WrterInqirePopupListResponse;

@Mapper
public interface WrterInqirePopupMapper {

  /**
   * 작성자 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 작성자 조회 팝업 목록
   */
  List<WrterInqirePopupListResponse> selectWrterInqirePopupList(WrterInqirePopupSrchRequest request);
}
