package com.ocic.onerp.fcm.ap.expense.service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSummaryRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSummaryResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.ExpenseSummaryMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Slf4j
@Service
@RequiredArgsConstructor
public class ExpenseSummaryService {
    private final ExpenseSummaryMapper invoiceSummaryMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 지출결의 요약 목록 조회
     */
    @Transactional(readOnly = true)
    public List<ExpenseSummaryResponse> selectStatementInfo(ExpenseSummaryRequest request) {
        log.info("지출결의 요약 조회 요청: {}", request);

        return invoiceSummaryMapper.selectStatementInfo(request);
    }
}

