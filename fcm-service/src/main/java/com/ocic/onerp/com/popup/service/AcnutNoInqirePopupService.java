/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcnutNoInqirePopupService.java (fcm-service)
 * 설명        : 계좌번호 조회 팝업 서비스
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ocic.onerp.com.popup.dto.request.AcnutNoInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AcnutNoInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.AcnutNoInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AcnutNoInqirePopupService {

    private final AcnutNoInqirePopupMapper acnutNoInqirePopupMapper;

    /**
     * 계좌번호 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 계좌번호 조회 팝업 목록
     */
    public List<AcnutNoInqirePopupListResponse> selectAcnutNoInqirePopupList(AcnutNoInqirePopupSrchRequest request) {
        log.debug("계좌번호 조회 팝업 목록 조회 요청: {}", request);

        // 회사코드 필수값 검증
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new IllegalArgumentException("회사코드는 필수입니다.");
        }

        return acnutNoInqirePopupMapper.selectAcnutNoInqirePopupList(request);
    }

    /**
     * 지급 계좌번호 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return 지급 계좌번호 조회 팝업 목록
     */
    public List<AcnutNoInqirePopupListResponse> selectPaymentBankAcctList(AcnutNoInqirePopupSrchRequest request) {
        log.debug("지급 계좌번호 조회 팝업 목록 조회 요청: {}", request);

        // 회사코드 필수값 검증
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            throw new IllegalArgumentException("회사코드는 필수입니다.");
        }

        return acnutNoInqirePopupMapper.selectPaymentBankAcctList(request);
    }
}
