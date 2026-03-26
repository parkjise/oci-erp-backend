/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CredtcardInqirePopupMapper.java (fcm-service)
 * 설명        : 신용카드 조회 팝업 MyBatis 매퍼 인터페이스
 * 변경이력    :
 * - 2026.02.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.popup.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.com.popup.dto.request.CredtcardInqirePopupSrchRequest;
import com.ocic.onerp.com.popup.dto.response.CredtcardInqirePopupListResponse;

@Mapper
public interface CredtcardInqirePopupMapper {

    /**
     * 신용카드 조회 팝업 목록 조회
     *
     * @param request 검색 요청 DTO
     * @return 신용카드 목록
     */
    List<CredtcardInqirePopupListResponse> selectCredtcardInqirePopupList(CredtcardInqirePopupSrchRequest request);
}
