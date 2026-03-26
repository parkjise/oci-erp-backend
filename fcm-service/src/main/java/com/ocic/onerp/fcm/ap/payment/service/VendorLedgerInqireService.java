/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLedgerInqireService.java (fcm-service)
 * 설명        : 매입처원장 조회 서비스
 * 변경이력    :
 * - 2026.02.24 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.service;

import com.ocic.onerp.fcm.ap.payment.dto.request.VendorLedgerInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.VendorLedgerInqireResponse;
import com.ocic.onerp.fcm.ap.payment.mapper.VendorLedgerInqireMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class VendorLedgerInqireService {
    private final VendorLedgerInqireMapper vendorLedgerInqireMapper;

    /**
     * 매입처원장 목록 조회
     * procCapCustLedger 프로시저를 먼저 실행하여 데이터를 생성한 후
     * selectHeaderList로 데이터를 조회합니다.
     */
    @Transactional
    public List<VendorLedgerInqireResponse> selectHeaderList(VendorLedgerInqireRequest request) {
        log.info("매입처원장 조회 요청: {}", request);

        // 1. 프로시저 호출하여 임시 테이블에 데이터 생성
        vendorLedgerInqireMapper.procCapCustLedger(request);

        // 2. 생성된 데이터 조회
        return vendorLedgerInqireMapper.selectHeaderList(request);
    }
}
