package com.ocic.onerp.fcm.ap.expense.mapper;

import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseDetailsRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseDetailsResponse;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Mapper
@Repository
public interface ExpenseDetailsMapper {

    /**
     * <pre>
     * 1. MethodName : selectFdList
     * 2. Description: 지출결의 상세 목록을 조회합니다.
     * </pre>
     *
     * @param request 검색 요청 DTO
     * @return 지출결의 상세 목록
     */
     List<ExpenseDetailsResponse> selectFdList(ExpenseDetailsRequest request);
}
