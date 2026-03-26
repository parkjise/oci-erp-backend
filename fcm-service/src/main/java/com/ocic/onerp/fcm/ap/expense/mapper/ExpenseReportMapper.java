package com.ocic.onerp.fcm.ap.expense.mapper;

import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseReportRequest;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface ExpenseReportMapper {

    /**
     * <pre>
     * 1. MethodName : selectCostMasterList
     * 2. Description: 비용내역 마스터를 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO (결과는 request.result에 저장됨)
     */
    void selectCostMasterList(ExpenseReportRequest request);

    /**
     * <pre>
     * 1. MethodName : selectCostDetailList
     * 2. Description: 비용내역 상세를 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO (결과는 request.result에 저장됨)
     */
    void selectCostDetailList(ExpenseReportRequest request);

    /**
     * <pre>
     * 1. MethodName : selectCostMonthList
     * 2. Description: 비용내역 월별을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO (결과는 request.result에 저장됨)
     */
    void selectCostMonthList(ExpenseReportRequest request);

    /**
     * <pre>
     * 1. MethodName : selectCostProcessList
     * 2. Description: 비용내역 공정별을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO (결과는 request.result에 저장됨)
     */
    void selectCostProcessList(ExpenseReportRequest request);
}
