
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.AccnutComCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AccnutComCodeInqirePopupListResponse;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : AccnutComCodeInqirePopupMapper.java (fcm-service)
 * 설명 : 회계공통코드 조회 팝업 Mapper
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Mapper
public interface AccnutComCodeInqirePopupMapper {

    /**
     * 회계공통코드 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 회계공통코드 조회 팝업 목록
     */
    List<AccnutComCodeInqirePopupListResponse> selectAccnutComCodeInqirePopupList(
            AccnutComCodeInqirePopupSrchRequest request);
}
