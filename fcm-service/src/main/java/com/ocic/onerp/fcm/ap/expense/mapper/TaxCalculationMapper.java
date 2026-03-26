/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TaxCalculationMapper.java (fcm-service)
 * 설명        : 세금 계산 매퍼 (Tax Calculation Mapper)
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.mapper;

import org.apache.ibatis.annotations.Mapper;
import java.util.Map;
import java.util.List;

@Mapper
public interface TaxCalculationMapper {
    /**
     * 세금 계산 대상 조회
     * 
     * @param params 조회 파라미터
     * @return 세금 계산 대상 목록
     */
    List<Map<String, Object>> selectTaxCalcCandidates(Map<String, Object> params);

    /**
     * 순번 채번 및 통화 정밀도 조회
     * 
     * @param params 조회 파라미터
     * @return 최대 순번 및 통화 정밀도 정보
     */
    Map<String, Object> selectMaxSeqAndPrecision(Map<String, Object> params);

    /**
     * 조직 코드 조회
     * 
     * @param params 조회 파라미터
     * @return 조직 코드
     */
    String getOrgCode(Map<String, Object> params);

    /**
     * 조직명 조회
     * 
     * @param params 조회 파라미터
     * @return 조직명
     */
    String getOrgName(Map<String, Object> params);

    /**
     * 부가세 적요 조회
     * 
     * @param params 조회 파라미터
     * @return 부가세 적요
     */
    String getVatRemark(Map<String, Object> params);

    /**
     * 송장 라인 ID 채번
     * 
     * @return 송장 라인 ID (Sequence)
     */
    Long getInvoiceLineId();

    /**
     * 계정명 조회
     * 
     * @param params 조회 파라미터
     * @return 계정명
     */
    String getAccName(Map<String, Object> params);

    /**
     * 전표 일자 조회
     * 
     * @param params 조회 파라미터
     * @return 전표 일자
     */
    String getGlDate(Map<String, Object> params);

    /**
     * 지출결의 상세(ACPAYCTFD) 입력 (VAT Line)
     * 
     * @param params 입력 파라미터
     */
    void insertAcpayctfd(Map<String, Object> params);

    /**
     * 부가세(ACVAT) 입력
     * 
     * @param params 입력 파라미터
     */
    void insertAcvat(Map<String, Object> params);

    /**
     * 지출결의 상세(ACPAYCTFD) 상태 업데이트 (계산여부)
     * 
     * @param params 업데이트 파라미터
     */
    void updateAcpayctfdStatus(Map<String, Object> params);

    /**
     * 헤더 금액 업데이트
     * 
     * @param params 업데이트 파라미터
     */
    void updateHeaderTotals(Map<String, Object> params);
}
