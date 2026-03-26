/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeInqirePopupMapper.java (fcm-service)
 * 설명        : 매출유형 조회 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.21 : HwangJunsang (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.TransTypeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.TransTypeInqirePopupListResponse;

@Mapper
public interface TransTypeInqirePopupMapper {

    /**
     * 매출유형 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 매출유형 조회 팝업 목록
     */
    List<TransTypeInqirePopupListResponse> selectTransTypeInqirePopupList(TransTypeInqirePopupSrchRequest request);
}
