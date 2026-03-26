package com.ocic.onerp.tr.cashflow.cashflow.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.tr.cashflow.cashflow.dto.request.BankTransInqireSrchRequest;
import com.ocic.onerp.tr.cashflow.cashflow.dto.response.BankTransInqireListResponse;

/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankTransInqireMapper.java (fcm-service)
 * 설명        : 은행거래내역 조회 매퍼
 * 변경이력    :
 * - 2026.03.11 : LeeSangChan (최초 작성)
 */
@Mapper
public interface BankTransInqireMapper {
    /**
     * 은행거래내역 조회
     */
    List<BankTransInqireListResponse> selectBankTransInqireList(BankTransInqireSrchRequest request);
}
