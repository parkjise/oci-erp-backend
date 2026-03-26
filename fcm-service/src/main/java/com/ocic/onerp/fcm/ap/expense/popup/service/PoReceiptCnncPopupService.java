/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PoReceiptCnncPopupService.java (fcm-service)
 * 설명        : PO/입고 연결 팝업 서비스
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.service;

import com.ocic.onerp.fcm.ap.expense.popup.dto.request.PoReceiptCnncPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.PoReceiptCnncPopupResponse;
import com.ocic.onerp.fcm.ap.expense.popup.mapper.PoReceiptCnncPopupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class PoReceiptCnncPopupService {

    private final PoReceiptCnncPopupMapper mapper;

    public List<PoReceiptCnncPopupResponse> selectRcptCnncList(PoReceiptCnncPopupSearchRequest request) {
        return mapper.selectRcptCnncList(request);
    }

    public List<PoReceiptCnncPopupResponse> selectPoCnncList(PoReceiptCnncPopupSearchRequest request) {
        return mapper.selectPoCnncList(request);
    }

    public List<PoReceiptCnncPopupResponse> selectCnstrcCnncList(PoReceiptCnncPopupSearchRequest request) {
        return mapper.selectCnstrcCnncList(request);
    }

    public String selectOutsourcingYn(PoReceiptCnncPopupSearchRequest request) {
        return mapper.selectOutsourcingYn(request);
    }

    public String selectPoType(PoReceiptCnncPopupSearchRequest request) {
        return mapper.selectPoType(request);
    }
}
