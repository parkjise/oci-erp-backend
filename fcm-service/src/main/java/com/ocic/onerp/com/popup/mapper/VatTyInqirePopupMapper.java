
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.VatTyInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.VatTyInqirePopupListResponse;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : VatTyInqirePopupMapper.java (fcm-service)
 * 설명 : 부가세유형 조회 팝업 Mapper
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Mapper
public interface VatTyInqirePopupMapper {

    /**
     * 부가세유형 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 부가세유형 조회 팝업 목록
     */
    List<VatTyInqirePopupListResponse> selectVatTyInqirePopupList(VatTyInqirePopupSrchRequest request);
}
