package com.ocic.onerp.fcm.ap.expense.mapper;

import com.ocic.onerp.fcm.ap.expense.dto.request.AdvancePaymentSettlementRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.AdvancePaymentSettlementResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface AdvancePaymentSettlementMapper {

    /**
     * <pre>
     * 1. MethodName : selectHeaderList
     * 2. Description: 선급정산 헤더 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 조건
     * @return 선급정산 헤더 목록
     */
    List<AdvancePaymentSettlementResponse> selectHeaderList(AdvancePaymentSettlementRequest request);

    /**
     * <pre>
     * 1. MethodName : selectDetailList
     * 2. Description: 선급정산 상세 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 조건
     * @return 선급정산 상세 목록
     */
    List<AdvancePaymentSettlementResponse> selectDetailList(AdvancePaymentSettlementRequest request);
}

