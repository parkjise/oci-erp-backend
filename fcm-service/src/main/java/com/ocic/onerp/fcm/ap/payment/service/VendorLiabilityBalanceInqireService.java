/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLiabilityBalanceInqireService.java (fcm-service)
 * 설명        : 거래처별 채무잔액 조회 서비스
 * 변경이력    :
 * - 2026.02.26 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.fcm.ap.payment.dto.request.VendorLiabilityBalanceInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.VendorLiabilityBalanceInqireResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.VendorLiabilityBalanceInqireMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VendorLiabilityBalanceInqireService {
    private final VendorLiabilityBalanceInqireMapper vendorLiabilityBalanceInqireMapper;

    /**
     * 거래처별 채무잔액 목록 조회
     */
    @Transactional(readOnly = true)
    public List<VendorLiabilityBalanceInqireResponse> selectHeaderList(VendorLiabilityBalanceInqireRequest request) {
        log.info("거래처별 채무잔액 조회 요청: {}", request);
        return vendorLiabilityBalanceInqireMapper.selectHeaderList(request);
    }
}
