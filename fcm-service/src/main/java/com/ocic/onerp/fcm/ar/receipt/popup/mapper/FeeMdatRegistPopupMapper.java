/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FeeMdatRegistPopupMapper.java (fcm-service)
 * 설명        : 수수료/조정 등록 팝업 매퍼 인터페이스
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupSearchRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.FeeMdatRegistPopupResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupItemRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.FeeMdatRegistPopupDefaultRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.FeeMdatRegistPopupDefaultResponse;

@Mapper
public interface FeeMdatRegistPopupMapper {

    /**
     * 수수료/조정 목록 조회
     */
    List<FeeMdatRegistPopupResponse> selectFeeMdatRegistList(FeeMdatRegistPopupSearchRequest request);

    /**
     * 수수료/조정 등록
     */
    int insertFeeMdatRegist(FeeMdatRegistPopupItemRequest item);

    /**
     * 수수료/조정 수정
     */
    int updateFeeMdatRegist(FeeMdatRegistPopupItemRequest item);

    /**
     * 수수료/조정 삭제
     */
    int deleteFeeMdatRegist(FeeMdatRegistPopupItemRequest item);

    /**
     * 수수료/조정 초기값 조회
     */
    FeeMdatRegistPopupDefaultResponse selectFeeMdatRegistDefault(FeeMdatRegistPopupDefaultRequest request);

}
