/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeRegistMapper.java
 * 설명        : 거래유형 등록 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.TransTypeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.TransTypeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.TransTypeRegistResponse;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface TransTypeRegistMapper {

    /**
     * 거래유형 등록 목록 조회
     * AS-IS: ARAA101E0Mapper.selectListHeader
     */
    List<TransTypeRegistResponse> selectListHeader(TransTypeRegistSrchRequest request);

    /**
     * 거래유형 등록 추가
     */
    void insertHeader(TransTypeRegistData data);

    /**
     * 거래유형 등록 수정
     */
    void updateHeader(TransTypeRegistData data);

    /**
     * 거래유형 등록 삭제
     */
    void deleteHeader(TransTypeRegistData data);
}

