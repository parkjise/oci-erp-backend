/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CditPrecdntExcclcPopupService.java (fcm-service)
 * 설명        : 채권선수금정산 팝업 서비스
 * 변경이력    :
 * - 2026.01.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.service;

import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.CditPrecdntExcclcPopupSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.CditPrecdntExcclcPopupResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.mapper.CditPrecdntExcclcPopupMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CditPrecdntExcclcPopupService {

    private final CditPrecdntExcclcPopupMapper cditPrecdntExcclcPopupMapper;

    /**
     * 채권선수금정산 목록 조회
     * 
     * @param request 검색 조건
     * @return 조회 목록
     */
    @Transactional(readOnly = true)
    public List<CditPrecdntExcclcPopupResponse> selectCditPrecdntExcclcList(
            CditPrecdntExcclcPopupSearchRequest request) {
        log.debug("채권선수금정산 목록 조회 REO: {}", request);

        // 필터링을 위한 최소한의 기본값 설정 (Standard)
        if (request.getMiscType() == null || request.getMiscType().isEmpty()) {
            request.setMiscType("Standard");
        }
        if (request.getReceiptApplyType() == null || request.getReceiptApplyType().isEmpty()) {
            request.setReceiptApplyType("Standard");
        }

        return cditPrecdntExcclcPopupMapper.selectCditPrecdntExcclcList(request);
    }
}
