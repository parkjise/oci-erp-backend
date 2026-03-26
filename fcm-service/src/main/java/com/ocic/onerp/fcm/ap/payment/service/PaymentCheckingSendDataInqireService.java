/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCheckingSendDataInqireService.java (fcm-service)
 * 설명        : 당좌송부용자료 조회 서비스
 * 변경이력    :
 * - 2026.02.19 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentCheckingSendDataInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentCheckingSendDataInqireResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.PaymentCheckingSendDataInqireMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentCheckingSendDataInqireService {
    private final PaymentCheckingSendDataInqireMapper paymentCheckingSendDataInqireMapper;

    /**
     * 당좌송부용자료 목록 조회
     */
    @Transactional(readOnly = true)
    public List<PaymentCheckingSendDataInqireResponse> selectSEHeaderList(PaymentCheckingSendDataInqireRequest request) {
        log.info("당좌송부용자료 조회 요청: {}", request);
        
        return paymentCheckingSendDataInqireMapper.selectSEHeaderList(request);
    }
}

