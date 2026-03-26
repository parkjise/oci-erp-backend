package com.ocic.onerp.fcm.gl.slip.service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipSummaryRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipSummaryResponse;
import com.ocic.onerp.fcm.gl.slip.mapper.SlipSummaryMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SlipSummaryService {
    private final SlipSummaryMapper slipSummaryMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 전표 요약 목록 조회
     */
    @Transactional(readOnly = true)
    public List<SlipSummaryResponse> selectStatementInfo(SlipSummaryRequest request) {
        log.info("전표 요약 조회 요청: {}", request);

        return slipSummaryMapper.selectStatementInfo(request);
    }
}
