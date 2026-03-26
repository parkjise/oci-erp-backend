/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BilclctRegistCopyPopupService.java (fcm-service)
 * 설명        : 수금등록 복사 팝업 서비스
 * 변경이력    :
 * - 2026.01.19 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.ReceiptRegistCopyPopupRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.ReceiptRegistCopyPopupResponse;
import com.ocic.onerp.fcm.ar.receipt.service.ArReceiptsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ReceiptRegistCopyPopupService {

    private final ArReceiptsService arReceiptsService;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 수금 정보 복사
     */
    @Transactional
    public ReceiptRegistCopyPopupResponse copyReceipt(ReceiptRegistCopyPopupRequest request) {
        if (request.getReceiptId() == null || request.getGlDate() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String formattedGlDate = request.getGlDate().replace("-", "");
        String currentUser = getCurrentUser();

        Long newReceiptId = arReceiptsService.copyReceiptsInv(
                request.getReceiptId(),
                formattedGlDate,
                currentUser,
                "ReceiptRegistCopyPopup",
                "LOCAL");

        return ReceiptRegistCopyPopupResponse.builder()
                .newReceiptId(newReceiptId)
                .build();
    }

    /**
     * 현재 사용자 ID 조회
     */
    private String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");
    }
}
