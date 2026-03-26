/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseCanclPopupService.java (fcm-service)
 * 설명        : 지출결의 취소 팝업 Service
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.service;

import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseCanclPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.ExpenseCanclPopupResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ExpenseCanclPopupService {

    private final ApInvCancelService apInvCancelService;

    @Transactional
    public ExpenseCanclPopupResponse cancelExpense(ExpenseCanclPopupSearchRequest request) {
        return apInvCancelService.cancelApInv(request);
    }

    public BigDecimal getExchangeRate(String date, String curr) {
        return BigDecimal.ONE;
    }
}
