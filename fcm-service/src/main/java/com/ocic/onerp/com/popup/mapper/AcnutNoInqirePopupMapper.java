/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcnutNoInqirePopupMapper.java (fcm-service)
 * 설명        : 계좌번호 조회 팝업 MyBatis 매퍼 인터페이스
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.com.popup.dto.request.AcnutNoInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.AcnutNoInqirePopupListResponse;

@Mapper
public interface AcnutNoInqirePopupMapper {

    /**
     * 1. MethodName : selectAcnutNoInqirePopupList
     * 2. ClassName : AcnutNoInqirePopupMapper
     * 3. Comment : 계좌번호 조회 팝업 목록 조회
     * 4. 작성자 : LeeSangChan
     * 5. 작성일 : 2025.12.22
     */
    List<AcnutNoInqirePopupListResponse> selectAcnutNoInqirePopupList(AcnutNoInqirePopupSrchRequest searchRequest);

    /**
     * 지급 계좌번호 조회 팝업 목록 조회
     */
    List<AcnutNoInqirePopupListResponse> selectPaymentBankAcctList(AcnutNoInqirePopupSrchRequest searchRequest);
}
