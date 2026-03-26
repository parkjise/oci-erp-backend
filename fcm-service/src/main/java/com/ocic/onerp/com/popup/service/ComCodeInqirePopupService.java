/*
 * 프로젝트 명 : ONERP
 * 파일 명 : ComCodeInqirePopupService.java (fcm-service)
 * 설명 : 공통코드 조회 팝업 서비스
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.ComCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.request.EtcCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.ComCodeInqirePopupListResponse;
import com.ocic.onerp.com.popup.dto.response.EtcCodeInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.ComCodeInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ComCodeInqirePopupService.java (fcm-service)
 * 설명 : 공통코드 조회 팝업 서비스
 * 변경이력 :
 * - 2025.12.23 : LeeSangChan (최초 작성)
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ComCodeInqirePopupService {

    private final ComCodeInqirePopupMapper comCodeInqirePopupMapper;

    /**
     * 공통코드 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 공통코드 조회 팝업 목록
     */
    public List<ComCodeInqirePopupListResponse> selectComCodeInqirePopupList(ComCodeInqirePopupSrchRequest request) {
        log.debug("공통코드 조회 팝업 목록 조회 요청: {}", request);

        // 회사코드 필수값 검증
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new IllegalArgumentException("회사코드는 필수입니다.");
        }

        return comCodeInqirePopupMapper.selectComCodeInqirePopupList(request);
    }

    /**
     * 기타코드 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 기타코드 조회 팝업 목록
     */
    public List<EtcCodeInqirePopupListResponse> selectEtcCodeInqirePopupList(EtcCodeInqirePopupSrchRequest request) {
        log.debug("기타코드 조회 팝업 목록 조회 요청: {}", request);

        // 회사코드 필수값 검증
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new IllegalArgumentException("회사코드는 필수입니다.");
        }

        return comCodeInqirePopupMapper.selectEtcCodeInqirePopupList(request);
    }
}
