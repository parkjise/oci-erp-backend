/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptAtmcApplyService.java (fcm-service)
 * 설명        : 수금 자동Apply Service
 * 변경이력    :
 * - 2026.01.20 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptAtmcApplyProcedureRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptAtmcApplySearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptAtmcApplyDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.mapper.ReceiptAtmcApplyMapper;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReceiptAtmcApplyService {

    private final ReceiptAtmcApplyMapper mapper;
    private final ArReceiptsService arReceiptsService;

    public List<ReceiptAtmcApplyDetailResponse> selectReceiptAtmcApplyList(ReceiptAtmcApplySearchRequest request) {
        return mapper.selectReceiptAtmcApplyList(request);
    }

    @Transactional
    public void createApply(ReceiptAtmcApplyProcedureRequest request) {
        String userId = request.getUserId(); // Controller sets this

        if (request.getReceiptIds() == null || request.getReceiptIds().isEmpty()) {
            return;
        }

        for (String receiptIdStr : request.getReceiptIds()) {
            Long receiptId = Long.parseLong(receiptIdStr);

            // 1. Auto Apply
            arReceiptsService.createAutoApply(receiptId, userId);

            // 2. Create Slip
            arReceiptsService.createReceiptsSlip(receiptId);
        }
    }

}
