/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TaxbilInqirePopupService.java (com-service)
 * 설명        : 세금계산서 조회 팝업 서비스
 * 변경이력    :
 * - 2026.01.29 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.com.popup.dto.request.TaxbilInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.TaxbilInqirePopupItemResponse;
import com.ocic.onerp.com.popup.dto.response.TaxbilInqirePopupResponse;
import com.ocic.onerp.com.popup.mapper.TaxbilInqirePopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaxbilInqirePopupService {

    private final TaxbilInqirePopupMapper taxbilInqirePopupMapper;

    /**
     * 세금계산서 헤더 조회
     */
    @Transactional(readOnly = true)
    public TaxbilInqirePopupResponse selectTaxbilInqire(TaxbilInqirePopupSrchRequest request) {
        if (request == null || request.getApproveNo() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return taxbilInqirePopupMapper.selectTaxbilInqire(request);
    }

    /**
     * 세금계산서 품목 상세 조회
     */
    @Transactional(readOnly = true)
    public List<TaxbilInqirePopupItemResponse> selectTaxbilItemInqire(TaxbilInqirePopupSrchRequest request) {
        if (request == null || request.getApproveNo() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return taxbilInqirePopupMapper.selectTaxbilItemInqire(request);
    }
}
