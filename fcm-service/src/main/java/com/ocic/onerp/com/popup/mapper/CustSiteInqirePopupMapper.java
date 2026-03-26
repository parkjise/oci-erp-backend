/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustSiteInqirePopupMapper.java (fcm-service)
 * 설명        : 거래처 SITE 조회 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.21 : HwangJunsang (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.CustSiteInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.CustSiteInqirePopupListResponse;

@Mapper
public interface CustSiteInqirePopupMapper {

    /**
     * 거래처 SITE 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 거래처 SITE 조회 팝업 목록
     */
    List<CustSiteInqirePopupListResponse> selectCustSiteInqirePopupList(CustSiteInqirePopupSrchRequest request);
}
