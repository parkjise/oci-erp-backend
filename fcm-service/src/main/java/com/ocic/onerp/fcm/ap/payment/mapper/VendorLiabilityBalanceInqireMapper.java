/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLiabilityBalanceInqireMapper.java (fcm-service)
 * 설명        : 거래처별 채무잔액 조회 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.26 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.VendorLiabilityBalanceInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.VendorLiabilityBalanceInqireResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface VendorLiabilityBalanceInqireMapper {

    /**
     * <pre>
     * 1. MethodName : selectHeaderList
     * 2. Description: 거래처별 채무잔액 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 조건
     * @return 거래처별 채무잔액 목록
     */
    List<VendorLiabilityBalanceInqireResponse> selectHeaderList(VendorLiabilityBalanceInqireRequest request);
}
