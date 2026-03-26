/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentHistoryInqireService.java (fcm-service)
 * 설명        : 지급내역조회 서비스
 * 변경이력    :
 * - 2026.02.09 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentHistoryInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentHistoryInqireResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.PaymentHistoryInqireMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentHistoryInqireService {
    private final PaymentHistoryInqireMapper paymentHistoryInqireMapper;

    /**
     * 지급내역조회 헤더 목록 조회
     */
    @Transactional(readOnly = true)
    public List<PaymentHistoryInqireResponse> selectHeaderList(PaymentHistoryInqireRequest request) {
        log.info("지급내역조회 헤더 조회 요청: {}", request);
        
        return paymentHistoryInqireMapper.selectHeaderList(request);
    }

    /**
     * 지급내역조회 상세 목록 조회
     */
    @Transactional(readOnly = true)
    public List<PaymentHistoryInqireResponse> selectDetailList(PaymentHistoryInqireRequest request) {
        log.info("지급내역조회 상세 조회 요청: {}", request);

        return paymentHistoryInqireMapper.selectDetailList(request);
    }
}

