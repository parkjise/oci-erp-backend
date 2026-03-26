/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CditPrecdntExcclcPopupMapper.java (fcm-service)
 * 설명        : 채권선수금정산 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.mapper;

import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.CditPrecdntExcclcPopupSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.CditPrecdntExcclcPopupResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CditPrecdntExcclcPopupMapper {
    /**
     * <pre>
     * 1. MethodName : selectCditPrecdntExcclcList
     * 2. Description: 채권선수금정산 목록을 조회합니다.
     * </pre>
     * 
     * @param request 검색 조건
     * @return 정산 대상 목록
     */
    List<CditPrecdntExcclcPopupResponse> selectCditPrecdntExcclcList(CditPrecdntExcclcPopupSearchRequest request);
}
