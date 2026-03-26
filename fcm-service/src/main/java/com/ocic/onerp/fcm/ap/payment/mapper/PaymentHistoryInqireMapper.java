/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentHistoryInqireMapper.java (fcm-service)
 * 설명        : 지급내역조회 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.09 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentHistoryInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentHistoryInqireResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface PaymentHistoryInqireMapper {

    /**
     * <pre>
     * 1. MethodName : selectHeaderList
     * 2. Description: 지급내역조회 헤더 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 조건
     * @return 지급내역조회 헤더 목록
     */
    List<PaymentHistoryInqireResponse> selectHeaderList(PaymentHistoryInqireRequest request);

    /**
     * <pre>
     * 1. MethodName : selectDetailList
     * 2. Description: 지급내역조회 상세 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 조건
     * @return 지급내역조회 상세 목록
     */
    List<PaymentHistoryInqireResponse> selectDetailList(PaymentHistoryInqireRequest request);
}

