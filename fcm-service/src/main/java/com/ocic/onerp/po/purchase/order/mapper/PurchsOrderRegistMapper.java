/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsOrderRegistMapper.java
 * 설명        : 구매결의등록 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.order.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderDetailSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderExchgSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderHeaderSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurchsOrderTaxRateSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.request.PurreqFindSearchRequest;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderDetailResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderExchgResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderHeaderResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurchsOrderTaxRateResponse;
import com.ocic.onerp.po.purchase.order.dto.response.PurreqFindResponse;

/**
 * 구매결의등록 Mapper 인터페이스
 */
@Mapper
public interface PurchsOrderRegistMapper {

    /**
     * 구매결의 헤더 목록 조회
     *
     * @param request 검색 조건
     * @return 헤더 목록
     */
    List<PurchsOrderHeaderResponse> selectHeaderList(PurchsOrderHeaderSearchRequest request);

    /**
     * 구매결의 상세 목록 조회
     *
     * @param request 검색 조건 (헤더 ID)
     * @return 상세 목록
     */
    List<PurchsOrderDetailResponse> selectDetailList(PurchsOrderDetailSearchRequest request);

    /**
     * 구매결의 헤더 등록
     *
     * @param header 헤더 정보
     * @return 등록 건수
     */
    int insertHeader(PurchsOrderHeaderResponse header);

    /**
     * 구매결의 헤더 수정
     *
     * @param header 헤더 정보
     * @return 수정 건수
     */
    int updateHeader(PurchsOrderHeaderResponse header);

    /**
     * 구매결의 헤더 삭제
     *
     * @param purkpoHId 헤더 ID
     * @return 삭제 건수
     */
    int deleteHeader(@Param("purkpoHId") String purkpoHId);

    /**
     * 구매결의 상세 등록
     *
     * @param detail 상세 정보
     * @return 등록 건수
     */
    int insertDetail(PurchsOrderDetailResponse detail);

    /**
     * 구매결의 상세 수정
     *
     * @param detail 상세 정보
     * @return 수정 건수
     */
    int updateDetail(PurchsOrderDetailResponse detail);

    /**
     * 구매결의 상세 삭제
     *
     * @param purkpoDId 상세 ID
     * @return 삭제 건수
     */
    int deleteDetail(@Param("purkpoDId") String purkpoDId);

    /**
     * 구매결의 상세 전체 삭제 (헤더 삭제 시)
     *
     * @param purkpoHId 헤더 ID
     * @return 삭제 건수
     */
    int deleteDetailAll(@Param("purkpoHId") String purkpoHId);

    /**
     * 부가세율 조회
     *
     * @param request 검색 조건 (officeId, vatType)
     * @return 부가세율
     */
    PurchsOrderTaxRateResponse selectTaxRate(PurchsOrderTaxRateSearchRequest request);

    /**
     * 환율 조회
     *
     * @param request 검색 조건 (curDate, currency)
     * @return 환율
     */
    PurchsOrderExchgResponse selectExchgRate(PurchsOrderExchgSearchRequest request);

    /**
     * 구매요청 검색 팝업 목록 조회
     *
     * @param request 검색 조건
     * @return 구매요청 목록 (잔량 != 0)
     */
    List<PurreqFindResponse> selectPurreqFindList(PurreqFindSearchRequest request);
}
