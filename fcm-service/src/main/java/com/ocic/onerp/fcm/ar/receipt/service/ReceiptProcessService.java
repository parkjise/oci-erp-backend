/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ReceiptProcessService.java (fcm-service)
 * 설명        : 수금처리 Service implementation
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessSaveRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptProcessUpdateRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptProcessDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.mapper.ReceiptProcessMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReceiptProcessService {

    private final ReceiptProcessMapper receiptProcessMapper;

    /**
     * 수금처리 리스트 조회
     */
    public List<ReceiptProcessDetailResponse> selectReceiptProcessList(ReceiptProcessSearchRequest request) {
        return receiptProcessMapper.selectReceiptProcessList(request);
    }

    /**
     * 수금자료 생성
     */
    @Transactional
    public void saveReceiptProcess(ReceiptProcessSaveRequest request) {
        if (request.getData() == null || request.getData().isEmpty()) {
            return;
        }

        for (ReceiptProcessSaveRequest.ReceiptProcessSaveItem item : request.getData()) {
            item.setCreatedBy(item.getSalesMan());
            item.setLastUpdatedBy(item.getSalesMan());
            item.setProgramId("ReceiptProcess");
            item.setTerminalId("LOCALHOST"); // Or get from context if available
            receiptProcessMapper.insertReceiptProcess(item);
        }
    }

    /**
     * 수금처리 제외/제외취소
     */
    @Transactional
    public void updateException(ReceiptProcessUpdateRequest request) {
        if (request.getData() == null || request.getData().isEmpty()) {
            return;
        }

        for (ReceiptProcessUpdateRequest.ReceiptProcessUpdateItem item : request.getData()) {
            String curr = item.getAcctTonghwa();

            // 통화가 KRW인 경우 BRIF_ACCT_HSTR, 그 외는 BRIF_FEXI_ACCT_HSTR 업데이트
            if ("KRW".equals(curr)) {
                receiptProcessMapper.updateReceiptProcessExceptionKrw(item);
            } else {
                receiptProcessMapper.updateReceiptProcessExceptionFrn(item);
            }
        }
    }
}
