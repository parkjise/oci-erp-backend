/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseApprovalMapper.java (fcm-service)
 * 설명        : 지출결의 승인 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseApprovalSrchRequest;

import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseApprovalListResponse;

@Mapper
public interface ExpenseApprovalMapper {
    /**
     * 지출결의 승인 목록 조회
     */
    List<ExpenseApprovalListResponse> selectExpenseApprovalList(ExpenseApprovalSrchRequest request);

    /**
     * 지출결의 헤더 정보 수정
     */
    int updateExpenseApprovalHder(ExpenseApprovalListResponse header);
}
