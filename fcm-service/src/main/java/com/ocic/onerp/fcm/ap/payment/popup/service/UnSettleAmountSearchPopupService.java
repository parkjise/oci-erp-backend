/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnSettleAmountSearchPopupService.java (fcm-service)
 * 설명        : 미정산금액찾기 팝업 서비스 클래스
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.fcm.ap.payment.popup.dto.request.UnSettleAmountSearchPopupSrchRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.UnSettleAmountSearchPopupListResponse;
import com.ocic.onerp.fcm.ap.payment.popup.mapper.UnSettleAmountSearchPopupMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UnSettleAmountSearchPopupService {

    private final UnSettleAmountSearchPopupMapper unsettleAmountSearchPopupMapper;

    /**
     * 미정산금액찾기 팝업 목록 조회
     */
    public List<UnSettleAmountSearchPopupListResponse> selectUnSettleAmountSearchPopupList(
            UnSettleAmountSearchPopupSrchRequest request) {
        return unsettleAmountSearchPopupMapper.selectUnSettleAmountSearchPopupList(request);
    }
}
