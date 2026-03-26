package com.ocic.onerp.fcm.ar.receipt.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptInqireSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptInqireSearchResponse;

@Mapper
public interface ReceiptInqireMapper {

    /**
     * 수금처리 리스트 조회
     *
     * @param request 검색조건
     * @return 수금내역 리스트
     */
    List<ReceiptInqireSearchResponse> selectReceiptInqireList(ReceiptInqireSearchRequest request);
}
