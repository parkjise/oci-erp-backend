/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankCodeInqirePopupService.java (fcm-service)
 * 설명        : BankCode 조회 팝업 서비스
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ocic.onerp.com.popup.dto.request.BankCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.BankCodeInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.BankCodeInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BankCodeInqirePopupService {

    private final BankCodeInqirePopupMapper bankCodeInqirePopupMapper;

    /**
     * BankCode 조회 팝업 목록 조회
     * 
     * @param request 검색 조건
     * @return BankCode 조회 팝업 목록
     */
    public List<BankCodeInqirePopupListResponse> selectBankCodeInqirePopupList(BankCodeInqirePopupSrchRequest request) {
        log.debug("BankCode 조회 팝업 목록 조회 요청: {}", request);
        return bankCodeInqirePopupMapper.selectBankCodeInqirePopupList(request);
    }
}
