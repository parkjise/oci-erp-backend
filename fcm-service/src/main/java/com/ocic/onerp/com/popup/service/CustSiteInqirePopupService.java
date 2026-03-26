/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustSiteInqirePopupService.java (fcm-service)
 * 설명        : 거래처 SITE 조회 팝업 Service
 * 변경이력    :
 * - 2026.01.21 : HwangJunsang (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.CustSiteInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.CustSiteInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.CustSiteInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustSiteInqirePopupService {

    private final CustSiteInqirePopupMapper custSiteInqirePopupMapper;

    /**
     * 거래처 SITE 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 거래처 SITE 조회 팝업 목록
     */
    public List<CustSiteInqirePopupListResponse> selectCustSiteInqirePopupList(
            CustSiteInqirePopupSrchRequest request) {
        log.debug("거래처 SITE 조회 팝업 목록 조회 요청: {}", request);
        return custSiteInqirePopupMapper.selectCustSiteInqirePopupList(request);
    }
}
