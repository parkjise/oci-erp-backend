/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CredtcardInqirePopupService.java (fcm-service)
 * 설명        : 신용카드 조회 팝업 서비스
 * 변경이력    :
 * - 2026.02.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ocic.onerp.com.popup.dto.request.CredtcardInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.CredtcardInqirePopupListResponse;
import com.ocic.onerp.com.popup.mapper.CredtcardInqirePopupMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CredtcardInqirePopupService {

    private final CredtcardInqirePopupMapper credtcardInqirePopupMapper;

    /**
     * 신용카드 조회 팝업 목록 조회
     *
     * @param request 검색 요청 DTO
     * @return 신용카드 목록
     */
    public List<CredtcardInqirePopupListResponse> selectCredtcardInqirePopupList(
            CredtcardInqirePopupSrchRequest request) {
        log.debug("신용카드 조회 팝업 목록 조회 요청: {}", request);
        return credtcardInqirePopupMapper.selectCredtcardInqirePopupList(request);
    }
}
