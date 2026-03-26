/*
 * 프로젝트 명 : ONERP
 * 파일 명 : ComCodeInqirePopupMapper.java (fcm-service)
 * 설명 : 공통코드 조회 팝업 Mapper
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.ComCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.request.EtcCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.ComCodeInqirePopupListResponse;
import com.ocic.onerp.com.popup.dto.response.EtcCodeInqirePopupListResponse;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ComCodeInqirePopupMapper.java (fcm-service)
 * 설명 : 공통코드 조회 팝업 Mapper
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Mapper
public interface ComCodeInqirePopupMapper {

    /**
     * 공통코드 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 공통코드 조회 팝업 목록
     */
    List<ComCodeInqirePopupListResponse> selectComCodeInqirePopupList(ComCodeInqirePopupSrchRequest request);

    /**
     * 기타코드 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 기타코드 조회 팝업 목록
     */
    List<EtcCodeInqirePopupListResponse> selectEtcCodeInqirePopupList(EtcCodeInqirePopupSrchRequest request);
}
