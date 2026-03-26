/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnSettleAmountSearchPopupMapper.java (fcm-service)
 * 설명        : 미정산금액찾기 팝업 MyBatis 매퍼 인터페이스
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.fcm.ap.payment.popup.dto.request.UnSettleAmountSearchPopupSrchRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.UnSettleAmountSearchPopupListResponse;

@Mapper
public interface UnSettleAmountSearchPopupMapper {

    /**
     * 미정산금액찾기 팝업 목록 조회
     */
    List<UnSettleAmountSearchPopupListResponse> selectUnSettleAmountSearchPopupList(
            UnSettleAmountSearchPopupSrchRequest request);
}
