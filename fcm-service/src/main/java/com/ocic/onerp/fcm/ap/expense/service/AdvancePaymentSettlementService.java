package com.ocic.onerp.fcm.ap.expense.service;

import com.ocic.onerp.fcm.ap.expense.dto.request.AdvancePaymentSettlementRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.AdvancePaymentSettlementResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.AdvancePaymentSettlementMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class AdvancePaymentSettlementService {
    private final AdvancePaymentSettlementMapper advancePaymentSettlementMapper;

    /**
     * 선급정산 헤더 목록 조회
     */
    @Transactional(readOnly = true)
    public List<AdvancePaymentSettlementResponse> selectHeaderList(AdvancePaymentSettlementRequest request) {
        log.info("선급정산 헤더 조회 요청: {}", request);
        
        return advancePaymentSettlementMapper.selectHeaderList(request);
    }

    /**
     * 선급정산 상세 목록 조회
     */
    @Transactional(readOnly = true)
    public List<AdvancePaymentSettlementResponse> selectDetailList(AdvancePaymentSettlementRequest request) {
        log.info("선급정산 상세 조회 요청: {}", request);

        return advancePaymentSettlementMapper.selectDetailList(request);
    }
}
