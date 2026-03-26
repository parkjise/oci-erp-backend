package com.ocic.onerp.fcm.gl.slip.service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsResponse;
import com.ocic.onerp.fcm.gl.slip.mapper.SlipDetailsMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SlipDetailsService {
    private final SlipDetailsMapper slipDetailsMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 전표 상세 목록 조회
     */
    @Transactional(readOnly = true)
    public List<SlipDetailsResponse> selectDetailList(SlipDetailsRequest request) {
        log.info("전표 상세 조회 요청: {}", request);

        return slipDetailsMapper.selectDetailList(request);
    }
}
