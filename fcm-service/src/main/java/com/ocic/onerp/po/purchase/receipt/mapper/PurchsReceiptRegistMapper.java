/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchsReceiptRegistMapper.java
 * 설명        : 구매입고등록 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.06 : (최초 작성)
 */
package com.ocic.onerp.po.purchase.receipt.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptDetailSearchRequest;
import com.ocic.onerp.po.purchase.receipt.dto.request.PurchsReceiptHeaderSearchRequest;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptDetailResponse;
import com.ocic.onerp.po.purchase.receipt.dto.response.PurchsReceiptHeaderResponse;

/**
 * 구매입고등록 Mapper 인터페이스
 */
@Mapper
public interface PurchsReceiptRegistMapper {

    /**
     * 구매입고 헤더 목록 조회
     *
     * @param request 검색 조건
     * @return 헤더 목록
     */
    List<PurchsReceiptHeaderResponse> selectHeaderList(PurchsReceiptHeaderSearchRequest request);

    /**
     * 구매입고 상세 목록 조회
     *
     * @param request 검색 조건 (헤더 ID)
     * @return 상세 목록
     */
    List<PurchsReceiptDetailResponse> selectDetailList(PurchsReceiptDetailSearchRequest request);

    /**
     * 구매입고 헤더 등록
     *
     * @param header 헤더 정보
     * @return 등록 건수
     */
    int insertHeader(PurchsReceiptHeaderResponse header);

    /**
     * 구매입고 헤더 수정
     *
     * @param header 헤더 정보
     * @return 수정 건수
     */
    int updateHeader(PurchsReceiptHeaderResponse header);

    /**
     * 구매입고 헤더 삭제
     *
     * @param inputSheetHId 헤더 ID
     * @return 삭제 건수
     */
    int deleteHeader(@Param("inputSheetHId") String inputSheetHId);

    /**
     * 구매입고 상세 등록
     *
     * @param detail 상세 정보
     * @return 등록 건수
     */
    int insertDetail(PurchsReceiptDetailResponse detail);

    /**
     * 구매입고 상세 수정
     *
     * @param detail 상세 정보
     * @return 수정 건수
     */
    int updateDetail(PurchsReceiptDetailResponse detail);

    /**
     * 구매입고 상세 삭제
     *
     * @param inputSheetDId 상세 ID
     * @return 삭제 건수
     */
    int deleteDetail(@Param("inputSheetDId") String inputSheetDId);

    /**
     * 구매입고 상세 전체 삭제 (헤더 삭제 시)
     *
     * @param inputSheetHId 헤더 ID
     * @return 삭제 건수
     */
    int deleteDetailAll(@Param("inputSheetHId") String inputSheetHId);

    /**
     * 구매입고 상세 단건 조회 (ID 기준)
     *
     * @param inputSheetDId 상세 ID
     * @return 상세 정보
     */
    PurchsReceiptDetailResponse selectDetailById(@Param("inputSheetDId") String inputSheetDId);
}
