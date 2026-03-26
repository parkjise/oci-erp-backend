/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistMapper.java
 * 설명        : 코드등록 MyBatis Mapper
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.ARCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.request.ARCodeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.ArCodeInqirePopupSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.ARCodeRegistHeaderResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ARCodeRegistDetailResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ArCodeInqirePopupListResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 코드등록 MyBatis Mapper
 */
@Mapper
public interface ARCodeRegistMapper {

    /**
     * 코드등록 헤더 목록 조회
     *
     * @param request 조회 조건
     * @return 헤더 목록
     */
    List<ARCodeRegistHeaderResponse> selectListHeader(ARCodeRegistSrchRequest request);

    /**
     * 코드등록 상세 목록 조회
     *
     * @param request 조회 조건
     * @return 상세 목록
     */
    List<ARCodeRegistDetailResponse> selectListDetail(ARCodeRegistSrchRequest request);

    /**
     * 코드등록 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertHeader(@Param("data") ARCodeRegistData data);

    /**
     * 코드등록 수정
     *
     * @param data 수정 데이터
     */
    void updateHeader(@Param("data") ARCodeRegistData data);

    /**
     * 코드등록 삭제
     *
     * @param data 삭제 데이터
     */
    void deleteHeader(ARCodeRegistData data);

    /**
     * AR 코드 조회 팝업 목록 조회
     * AS-IS: FcmPopDao.selectArEtcList
     *
     * @param request 조회 조건
     * @return AR 코드 목록
     */
    List<ArCodeInqirePopupListResponse> selectArCodeInqirePopupList(ArCodeInqirePopupSrchRequest request);
}

