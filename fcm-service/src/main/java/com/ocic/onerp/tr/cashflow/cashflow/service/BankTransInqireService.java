package com.ocic.onerp.tr.cashflow.cashflow.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.tr.cashflow.cashflow.dto.request.BankTransInqireSrchRequest;
import com.ocic.onerp.tr.cashflow.cashflow.dto.response.BankTransInqireListResponse;
import com.ocic.onerp.tr.cashflow.cashflow.mapper.BankTransInqireMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankTransInqireService.java (fcm-service)
 * 설명        : 은행거래내역 조회 서비스
 * 변경이력    :
 * - 2026.03.11 : LeeSangChan (최초 작성)
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class BankTransInqireService {

    private final BankTransInqireMapper bankTransInqireMapper;

    /**
     * 은행거래내역 조회
     */
    public List<BankTransInqireListResponse> selectBankTransInqireList(BankTransInqireSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException("요청 파라미터가 비어 있습니다.");
        }
        
        // 검색어 NULL 처리 방어
        if (request.getAsBankNm() == null) {
            request.setAsBankNm("");
        }
        if (request.getAsAcctNo() == null) {
            request.setAsAcctNo("");
        }
        
        return bankTransInqireMapper.selectBankTransInqireList(request);
    }
}
