
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.VatTyInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.VatTyInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.VatTyInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : VatTyInqirePopupService.java (fcm-service)
 * 설명 : 부가세유형 조회 팝업 서비스
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VatTyInqirePopupService {

    private final VatTyInqirePopupMapper vatTyInqirePopupMapper;

    /**
     * 부가세유형 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 부가세유형 조회 팝업 목록
     */
    public List<VatTyInqirePopupListResponse> selectVatTyInqirePopupList(VatTyInqirePopupSrchRequest request) {
        log.debug("부가세유형 조회 팝업 목록 조회 요청: {}", request);

        // 회사코드 필수값 검증
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new IllegalArgumentException("회사코드는 필수입니다.");
        }

        return vatTyInqirePopupMapper.selectVatTyInqirePopupList(request);
    }
}
