package com.ocic.onerp.fcm.ar.receipt.service;

import java.util.List;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ar.receipt.dto.request.BankTransARInqireRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.BankTransARInqireResponse;
import com.ocic.onerp.fcm.ar.receipt.mapper.BankTransARInqireMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BankTransARInqireService {
    private final BankTransARInqireMapper bankTransARInqireMapper;

    public List<BankTransARInqireResponse> selectBankTransARInqireList(@Valid BankTransARInqireRequest request){
        return bankTransARInqireMapper.selectBankTransARInqireList(request);
    }
}
