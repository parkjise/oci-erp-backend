/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustBankAcctPopupService.java (fcm-service)
 * 설명        : 거래처은행계좌 팝업 서비스
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.fcm.ap.payment.popup.dto.request.CustBankAcctPopupSrchRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.CustBankAcctPopupListResponse;
import com.ocic.onerp.fcm.ap.payment.popup.mapper.CustBankAcctPopupMapper;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CustBankAcctPopupService {

    private final CustBankAcctPopupMapper mapper;

    /**
     * 거래처은행계좌 목록 조회
     */
    public List<CustBankAcctPopupListResponse> selectCustBankAcctList(CustBankAcctPopupSrchRequest request) {
        return mapper.selectCustBankAcctList(request);
    }
}
