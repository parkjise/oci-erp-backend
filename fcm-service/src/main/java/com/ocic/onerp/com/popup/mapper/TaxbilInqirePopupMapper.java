/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TaxbilInqirePopupMapper.java (com-service)
 * 설명        : 세금계산서 조회 팝업 Mapper
 * 변경이력    :
 * - 2026.01.29 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.TaxbilInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.TaxbilInqirePopupItemResponse;
import com.ocic.onerp.com.popup.dto.response.TaxbilInqirePopupResponse;

@Mapper
public interface TaxbilInqirePopupMapper {

    /**
     * 세금계산서 헤더 조회
     * 
     * @param request
     * @return
     */
    TaxbilInqirePopupResponse selectTaxbilInqire(TaxbilInqirePopupSrchRequest request);

    /**
     * 세금계산서 품목 상세 조회
     * 
     * @param request
     * @return
     */
    List<TaxbilInqirePopupItemResponse> selectTaxbilItemInqire(TaxbilInqirePopupSrchRequest request);
}
