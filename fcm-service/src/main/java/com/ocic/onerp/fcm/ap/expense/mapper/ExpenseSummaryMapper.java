/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvoiceSummaryMapper.java (fcm-service)
 * 설명        : 지출결의 요약 조회를 위한 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.05 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.expense.mapper;

import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSummaryRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSummaryResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface ExpenseSummaryMapper {

    /**
     * <pre>
     * 1. MethodName : selectStatementInfo
     * 2. Description: 지출결의 요약 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO
     * @return 지출결의 요약 목록
     */
    List<ExpenseSummaryResponse> selectStatementInfo(ExpenseSummaryRequest request);
}

