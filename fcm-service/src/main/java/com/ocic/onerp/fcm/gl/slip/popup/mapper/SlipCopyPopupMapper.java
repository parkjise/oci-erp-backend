package com.ocic.onerp.fcm.gl.slip.popup.mapper;

import org.apache.ibatis.annotations.Mapper;
import java.util.Map;

@Mapper
public interface SlipCopyPopupMapper {
    // 헤더 복사
    void copyHeader(Map<String, Object> params);

    // 상세 복사
    void copyDetail(Map<String, Object> params);

    // 다음 전표 헤더 ID 조회
    long selectNextSlpHeaderId();

    // 다음 전표 일련번호 조회
    String selectNextSer(String newGlDate);
}
