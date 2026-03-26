/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrdlstCodeInqirePopupMapper.java (fcm-service)
 * 설명        : 품목코드 조회 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.PrdlstCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.PrdlstCodeInqirePopupListResponse;

@Mapper
public interface PrdlstCodeInqirePopupMapper {

  /**
   * 품목코드 조회 팝업 목록 조회
   * 
   * @param request 검색 조건
   * @return 품목코드 조회 팝업 목록
   */
  List<PrdlstCodeInqirePopupListResponse> selectPrdlstCodeInqirePopupList(PrdlstCodeInqirePopupSrchRequest request);
}
