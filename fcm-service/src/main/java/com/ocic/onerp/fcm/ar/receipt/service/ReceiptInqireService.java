package com.ocic.onerp.fcm.ar.receipt.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptInqireSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptInqireSearchResponse;
import com.ocic.onerp.fcm.ar.receipt.mapper.ReceiptInqireMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ReceiptInqireService {
    private final ReceiptInqireMapper receiptInqireMapper;

    public List<ReceiptInqireSearchResponse> selectReceiptInqireList(ReceiptInqireSearchRequest request){
        return receiptInqireMapper.selectReceiptInqireList(request);
    }
}
