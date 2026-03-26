/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExcclcCanclPopupMapper.java (fcm-service)
 * 설명        : 정산취소 팝업 매퍼 인터페이스
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.mapper;

import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.PossibleGlDateResponse;

@Mapper
public interface ExcclcCanclPopupMapper {

    /**
     * 가능한 회계일자 조회
     */
    PossibleGlDateResponse selectPossibleGlDate(Map<String, Object> params);

}
