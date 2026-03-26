package com.ocic.onerp.fcm.ap.expense.service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseDetailsRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseDetailsResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.ExpenseDetailsMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Slf4j
@Service
@RequiredArgsConstructor
public class ExpenseDetailsService {
    private final ExpenseDetailsMapper expenseDetailsMapper;
    private final SecurityContextUtils securityContextUtils;

    //지출결의 상세 조회
    @Transactional(readOnly = true)
    public List<ExpenseDetailsResponse> selectFdList(ExpenseDetailsRequest request) {
        log.info("지출결의 상세 조회 요청: {}", request);

        return expenseDetailsMapper.selectFdList(request);
    }
}
