/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidSettlementPopupService.java (fcm-service)
 * 설명        : 선급금정산 팝업 Service
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.service;

import com.ocic.onerp.fcm.ap.expense.popup.dto.request.PrepaidSettlementPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.PrepaidSettlementPopupResponse;
import com.ocic.onerp.fcm.ap.expense.popup.mapper.PrepaidSettlementPopupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PrepaidSettlementPopupService {

    private final PrepaidSettlementPopupMapper prepaidSettlementPopupMapper;

    /**
     * 선급금정산 대상 목록 조회
     *
     * @param request 검색 요청 DTO
     * @return 선급금정산 대상 목록
     */
    public List<PrepaidSettlementPopupResponse> getPrepaidSettlementPopupList(
            PrepaidSettlementPopupSearchRequest request) {
        return prepaidSettlementPopupMapper.selectPrepaidSettlementPopupList(request);
    }
}
