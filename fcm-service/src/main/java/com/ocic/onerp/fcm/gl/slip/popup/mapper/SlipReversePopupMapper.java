package com.ocic.onerp.fcm.gl.slip.popup.mapper;

import org.apache.ibatis.annotations.Mapper;
import java.util.Map;

@Mapper
public interface SlipReversePopupMapper {
    // 헤더 복사 (역분개)
    void copyHeader(Map<String, Object> params);

    // 상세 복사 (역분개)
    void copyDetail(Map<String, Object> params);

    // 다음 전표 헤더 ID 조회
    long selectNextSlpHeaderId();

    // 다음 전표 일련번호 조회
    String selectNextSer(String newGlDate);

    // 원천 전표 역분개 정보 업데이트
    void updateSourceSlipReversed(Map<String, Object> params);
}
