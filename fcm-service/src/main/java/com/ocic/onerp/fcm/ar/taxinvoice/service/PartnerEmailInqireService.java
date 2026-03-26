/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerEmailInqireService.java (fcm-service)
 * 설명        : 거래처 메일 조회 서비스
 * 변경이력    :
 * - 2026.02.27 :  고은서(최초 작성)
 */
package com.ocic.onerp.fcm.ar.taxinvoice.service;

import com.ocic.onerp.fcm.ar.taxinvoice.dto.request.PartnerEmailInqireRequest;
import com.ocic.onerp.fcm.ar.taxinvoice.dto.response.PartnerEmailInqireResponse;
import com.ocic.onerp.fcm.ar.taxinvoice.mapper.PartnerEmailInqireMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerEmailInqireService {
    private final PartnerEmailInqireMapper PartnerEmailInqireMapper;

    /**
     * 거래처 메일 목록 조회
     */
    @Transactional(readOnly = true)
    public List<PartnerEmailInqireResponse> selectPartnerEmailInqire(PartnerEmailInqireRequest request) {
        log.info("거래처 메일 목록 조회 요청: {}", request);
        return PartnerEmailInqireMapper.selectPartnerEmailInqire(request);
    }
}
