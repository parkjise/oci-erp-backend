/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VendorLedgerInqireMapper.java (fcm-service)
 * 설명        : 매입처원장 조회 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.24 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.VendorLedgerInqireRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.VendorLedgerInqireResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface VendorLedgerInqireMapper {

    /**
     * <pre>
     * 1. MethodName : procCapCustLedger
     * 2. Description: 매입처원장 데이터 생성 프로시저를 호출합니다.
     * </pre>
     *
     * @param request 검색 조건
     */
    void procCapCustLedger(VendorLedgerInqireRequest request);

    /**
     * <pre>
     * 1. MethodName : selectHeaderList
     * 2. Description: 매입처원장 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 조건
     * @return 매입처원장 목록
     */
    List<VendorLedgerInqireResponse> selectHeaderList(VendorLedgerInqireRequest request);
}
