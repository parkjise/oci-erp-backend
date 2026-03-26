/*
 * 프로젝트 명  : ONERP
 * 파일 명      : SelngInqireMapper.java (fcm-service)
 * 설명        : 매출내역 조회 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.15 : 고은서 (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.mapper;

import com.ocic.onerp.fcm.ar.sales.dto.request.SelngInqireSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngInqireListResponse;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngInqireDetailResponse;
import com.ocic.onerp.fcm.ar.sales.dto.request.SelngInqireDetailSrchRequest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface SelngInqireMapper {

    /**
     * 매출내역 목록 조회
     * 
     * @param request 검색 조건
     * @return 매출내역 목록
     */
    List<SelngInqireListResponse> selectSelngInqireList(SelngInqireSrchRequest request);

    /**
     * 매출내역 상세 조회
     * 
     * @param request 검색 조건
     * @return 매출내역 상세
     */
    List<SelngInqireDetailResponse> selectSelngInqireDetail(SelngInqireDetailSrchRequest request);
}
