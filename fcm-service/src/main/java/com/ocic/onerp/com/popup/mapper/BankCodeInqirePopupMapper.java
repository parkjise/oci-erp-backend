/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankCodeInqirePopupMapper.java (fcm-service)
 * 설명        : BankCode 조회 팝업 MyBatis 매퍼 인터페이스
 * 변경이력    :
 * - 2025.12.22 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.com.popup.dto.request.BankCodeInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.BankCodeInqirePopupListResponse;

@Mapper
public interface BankCodeInqirePopupMapper {

    /**
     * BankCode 조회 팝업 목록 조회
     *
     * @param request BankCode 조회 팝업 검색 요청 DTO
     * @return BankCode 조회 팝업 목록 응답 DTO 리스트
     */
    List<BankCodeInqirePopupListResponse> selectBankCodeInqirePopupList(BankCodeInqirePopupSrchRequest request);
}
