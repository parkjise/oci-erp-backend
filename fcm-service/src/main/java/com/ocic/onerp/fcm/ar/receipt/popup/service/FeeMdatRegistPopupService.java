/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupService.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 서비스
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupSaveRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupItemRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupDefaultRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.FeeMdatRegistPopupResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.FeeMdatRegistPopupDefaultResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.mapper.FeeMdatRegistPopupMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FeeMdatRegistPopupService {

    private final FeeMdatRegistPopupMapper feeMdatRegistPopupMapper;

    /**
     * 수수료/조정 목록 조회
     */
    @Transactional(readOnly = true)
    public List<FeeMdatRegistPopupResponse> selectFeeMdatRegistList(FeeMdatRegistPopupSearchRequest request) {
        if (request == null || request.getReceiptId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return feeMdatRegistPopupMapper.selectFeeMdatRegistList(request);
    }

    /**
     * 수수료/조정 목록 저장
     */
    @Transactional
    public void saveFeeMdatRegistList(FeeMdatRegistPopupSaveRequest request) {
        if (request == null || request.getItems() == null) {
            return;
        }

        Long slsMstId = null;

        for (FeeMdatRegistPopupItemRequest item : request.getItems()) {
            if (slsMstId == null) {
                slsMstId = item.getSlsMstId();
            }

            if ("C".equals(item.getRowStatus())) {
                feeMdatRegistPopupMapper.insertFeeMdatRegist(item);
            } else if ("U".equals(item.getRowStatus())) {
                feeMdatRegistPopupMapper.updateFeeMdatRegist(item);
            } else if ("D".equals(item.getRowStatus())) {
                feeMdatRegistPopupMapper.deleteFeeMdatRegist(item);
            }
        }

    }

    /**
     * 수수료/조정 초기값 조회 (매출마스터 정보)
     */
    @Transactional(readOnly = true)
    public FeeMdatRegistPopupDefaultResponse selectFeeMdatRegistDefault(FeeMdatRegistPopupDefaultRequest request) {
        if (request == null || request.getSlsMstId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return feeMdatRegistPopupMapper.selectFeeMdatRegistDefault(request);
    }
}
