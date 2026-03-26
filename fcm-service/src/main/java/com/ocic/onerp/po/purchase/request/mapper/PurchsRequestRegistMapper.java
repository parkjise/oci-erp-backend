/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsRequestRegistMapper.java
 * 설명        : 구매요청등록 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.04 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.request.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestDetailSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestHeaderSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.request.PurchsRequestMatInfoSearchRequest;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestDetailResponse;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestExpPriceResponse;
import com.ocic.onerp.po.purchase.request.dto.response.PurchsRequestHeaderResponse;

/**
 * 구매요청등록 Mapper 인터페이스
 */
@Mapper
public interface PurchsRequestRegistMapper {

    /**
     * 구매요청 헤더 목록 조회
     *
     * @param request 검색 조건
     * @return 헤더 목록
     */
    List<PurchsRequestHeaderResponse> selectHeaderList(PurchsRequestHeaderSearchRequest request);

    /**
     * 구매요청 상세 목록 조회
     *
     * @param request 검색 조건 (헤더 ID)
     * @return 상세 목록
     */
    List<PurchsRequestDetailResponse> selectDetailList(PurchsRequestDetailSearchRequest request);

    /**
     * 구매요청 헤더 등록
     *
     * @param header 헤더 정보
     * @return 등록 건수
     */
    int insertHeader(PurchsRequestHeaderResponse header);

    /**
     * 구매요청 헤더 수정
     *
     * @param header 헤더 정보
     * @return 수정 건수
     */
    int updateHeader(PurchsRequestHeaderResponse header);

    /**
     * 구매요청 헤더 삭제
     *
     * @param purreqHId 헤더 ID
     * @return 삭제 건수
     */
    int deleteHeader(@Param("purreqHId") String purreqHId);

    /**
     * 구매요청 상세 등록
     *
     * @param detail 상세 정보
     * @return 등록 건수
     */
    int insertDetail(PurchsRequestDetailResponse detail);

    /**
     * 구매요청 상세 수정
     *
     * @param detail 상세 정보
     * @return 수정 건수
     */
    int updateDetail(PurchsRequestDetailResponse detail);

    /**
     * 구매요청 상세 삭제
     *
     * @param purreqDId 상세 ID
     * @return 삭제 건수
     */
    int deleteDetail(@Param("purreqDId") String purreqDId);

    /**
     * 구매요청 상세 전체 삭제 (헤더 삭제 시)
     *
     * @param purreqHId 헤더 ID
     * @return 삭제 건수
     */
    int deleteDetailAll(@Param("purreqHId") String purreqHId);

    /**
     * 최근 구매단가 조회
     *
     * @param request 검색 조건 (officeId, orgId, matcode)
     * @return 구매단가 정보
     */
    PurchsRequestExpPriceResponse selectExpPrice(PurchsRequestMatInfoSearchRequest request);

    /**
     * 다음 헤더 ID 조회 (시퀀스)
     *
     * @return 다음 헤더 ID
     */
    String selectNextHeaderId();

    /**
     * 다음 상세 ID 조회 (시퀀스)
     *
     * @return 다음 상세 ID
     */
    String selectNextDetailId();
}
