/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PoReceiptCnncPopupMapper.java (fcm-service)
 * 설명        : PO/입고 연결 팝업 Mapper Interface
 * 변경이력    :
 * - 2026.02.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.mapper;

import com.ocic.onerp.fcm.ap.expense.popup.dto.request.PoReceiptCnncPopupSearchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.PoReceiptCnncPopupResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface PoReceiptCnncPopupMapper {
    /**
     * 입고연결 목록 조회
     * 
     * @param request
     * @return List<PoReceiptCnncPopupResponse>
     */
    List<PoReceiptCnncPopupResponse> selectRcptCnncList(PoReceiptCnncPopupSearchRequest request);

    /**
     * PO연결 목록 조회
     * 
     * @param request
     * @return List<PoReceiptCnncPopupResponse>
     */
    List<PoReceiptCnncPopupResponse> selectPoCnncList(PoReceiptCnncPopupSearchRequest request);

    /**
     * 공사연결 목록 조회
     * 
     * @param request
     * @return List<PoReceiptCnncPopupResponse>
     */
    List<PoReceiptCnncPopupResponse> selectCnstrcCnncList(PoReceiptCnncPopupSearchRequest request);

    /**
     * 외주 여부 조회
     * 
     * @param request
     * @return String
     */
    String selectOutsourcingYn(PoReceiptCnncPopupSearchRequest request);

    /**
     * PO Match Type 조회
     * 
     * @param request
     * @return String
     */
    String selectPoType(PoReceiptCnncPopupSearchRequest request);
}
