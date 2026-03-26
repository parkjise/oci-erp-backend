
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.AccnutComCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AccnutComCodeInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.AccnutComCodeInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : AccnutComCodeInqirePopupService.java (fcm-service)
 * 설명 : 회계공통코드 조회 팝업 서비스
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AccnutComCodeInqirePopupService {

    private final AccnutComCodeInqirePopupMapper accnutComCodeInqirePopupMapper;

    /**
     * 회계공통코드 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 회계공통코드 조회 팝업 목록
     */
    public List<AccnutComCodeInqirePopupListResponse> selectAccnutComCodeInqirePopupList(
            AccnutComCodeInqirePopupSrchRequest request) {
        log.debug("회계공통코드 조회 팝업 목록 조회 요청: {}", request);

        // 회사코드 필수값 검증
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new IllegalArgumentException("회사코드는 필수입니다.");
        }

        return accnutComCodeInqirePopupMapper.selectAccnutComCodeInqirePopupList(request);
    }
}
