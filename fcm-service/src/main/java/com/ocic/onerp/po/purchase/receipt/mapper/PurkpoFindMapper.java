/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurkpoFindMapper.java
 * 설명        : 구매결의 검색 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.13 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.po.purchase.receipt.dto.request.PurkpoFindRequest;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurkpoFindResponse;

/**
 * 구매결의 검색 팝업 Mapper 인터페이스
 */
@Mapper
public interface PurkpoFindMapper {

    /**
     * 구매결의(내자) 검색 목록 조회
     * <p>
     * 구매결의 상태 완료 건 중 잔량이 있는 데이터 조회
     *
     * @param request 검색 조건
     * @return 구매결의 목록
     */
    List<PurkpoFindResponse> selectPurkpoFind(PurkpoFindRequest request);

    /**
     * 선적(외자) 검색 목록 조회
     * <p>
     * 수입선적 데이터 중 잔량이 있는 데이터 조회
     *
     * @param request 검색 조건
     * @return 선적 목록
     */
    List<PurkpoFindResponse> selectPurkpoBlFind(PurkpoFindRequest request);
}
