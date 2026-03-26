/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatRegistMapper.java (fcm-service)
 * 설명        : 매출부가세 등록 MyBatis Mapper Interface
 * 변경이력    :
 * - 2026.02.25 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.mapper;

import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface SalesVatRegistMapper {

    // ===== 조회 =====

    /** 매출부가세 등록 헤더 목록 조회 */
    List<SalesVatRegistHeaderResponse> selectHeaderList(SalesVatRegistSearchRequest request);

    /** 매출부가세 등록 상세(품목) 목록 조회 */
    List<SalesVatRegistDetailResponse> selectDetailList(SalesVatRegistDetailSearchRequest request);

    /** 사업장 정보 조회 */
    SalesVatRegistOrgInfoResponse selectOrgInfo(SalesVatRegistOrgInfoRequest request);

    /** 세율 조회 */
    SalesVatRegistTaxRateResponse selectTaxRate(SalesVatRegistTaxRateRequest request);

    /** 세금코드 정보 조회 (DTI_TYPE, ELEC_YN) */
    SalesVatRegistTaxCodeResponse selectTaxCode(SalesVatRegistTaxCodeRequest request);

    /** 부가세 시퀀스 번호 조회 */
    SalesVatRegistSeqResponse selectVatSeq();

    /** 매출 연결 가능 건수 조회 */
    SalesVatRegistConnectCntResponse selectVatConnectCnt(SalesVatRegistConnectCntRequest request);

    // ===== PL/SQL 분리 쿼리 =====

    /** 매출 임시 테이블 삭제 (사용자별) */
    void deleteSalesTemp(@Param("userId") String userId);

    /** 매출 임시 테이블 INSERT */
    void insertSalesTemp(SalesVatRegistTempRequest request);

    /** 공급금액/부가세 합계 조회 */
    SalesVatRegistSupVatAmtResponse selectSupVatAmt(@Param("userId") String userId);

    /** 매출마스터 VAT_NUMBER 업데이트 */
    void updateVatNumber(@Param("vatNumber") String vatNumber, @Param("userId") String userId);

    /** 연결된 매출 건수 조회 (deleteHeader PL/SQL 분리) */
    int countLinkedSales(@Param("vatNumber") String vatNumber);

    /** 매출 VAT_NUMBER 초기화 (deleteHeader PL/SQL 분리) */
    void clearSalesVatNumber(@Param("vatNumber") String vatNumber);

    // ===== CRUD =====

    /** 헤더 등록 */
    void insertHeader(SalesVatRegistHeaderResponse header);

    /** 헤더 수정 */
    void updateHeader(SalesVatRegistHeaderResponse header);

    /** 헤더 삭제 */
    void deleteHeader(@Param("vatNumber") String vatNumber);

    /** 상세 등록 */
    void insertDetail(SalesVatRegistDetailResponse detail);

    /** 상세 수정 */
    void updateDetail(SalesVatRegistDetailResponse detail);

    /** 상세 삭제 (개별) */
    void deleteDetail(@Param("vatNumber") String vatNumber, @Param("lineNum") int lineNum);

    /** 상세 전체 삭제 */
    void deleteDetailAll(@Param("vatNumber") String vatNumber);

    // ===== 매출연결 팝업 =====

    /** 매출연결 팝업 - 임시테이블 매출 목록 조회 */
    List<SalesConnectPopupResponse> selectSalesConnectList(SalesConnectPopupSearchRequest request);

    /** 매출연결 팝업 - 미선택 항목 임시테이블에서 삭제 */
    void deleteSalesConnectTemp(SalesConnectPopupDeleteRequest request);
}
