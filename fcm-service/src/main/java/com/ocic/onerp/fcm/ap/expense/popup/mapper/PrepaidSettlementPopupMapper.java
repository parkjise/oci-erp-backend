/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidSettlementPopupMapper.java (fcm-service)
 * 설명        : 선급금정산 팝업 Mapper Interface
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.mapper;

import com.ocic.onerp.fcm.ap.expense.popup.dto.request.PrepaidSettlementPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.PrepaidSettlementPopupResponse;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PrepaidSettlementPopupMapper {

    /**
     * 선급금정산 대상 목록 조회
     *
     * @param request 검색 요청 DTO
     * @return 선급금정산 대상 목록
     */
    List<PrepaidSettlementPopupResponse> selectPrepaidSettlementPopupList(PrepaidSettlementPopupSearchRequest request);
}
