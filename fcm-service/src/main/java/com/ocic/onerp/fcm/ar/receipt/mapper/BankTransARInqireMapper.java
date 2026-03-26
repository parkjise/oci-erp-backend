package com.ocic.onerp.fcm.ar.receipt.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ar.receipt.dto.request.BankTransARInqireRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.BankTransARInqireResponse;

@Mapper
public interface BankTransARInqireMapper {
    /**
     * 은행거래내역 리스트 조회
     * @param request 검색조건
     * @return 은행거래내역 리스트
     *  */
    List<BankTransARInqireResponse> selectBankTransARInqireList(BankTransARInqireRequest request);
}
