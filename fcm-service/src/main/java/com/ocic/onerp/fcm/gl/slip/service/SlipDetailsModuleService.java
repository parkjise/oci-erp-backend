package com.ocic.onerp.fcm.gl.slip.service;

import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsModuleRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsModuleResponse;
import com.ocic.onerp.fcm.gl.slip.mapper.SlipDetailsModuleMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SlipDetailsModuleService {
    private final SlipDetailsModuleMapper slipDetailsModuleMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 전표 상세(모듈별) 목록 조회
     */
    @Transactional(readOnly = true)
    public List<SlipDetailsModuleResponse> selectModuleList(SlipDetailsModuleRequest request) {
        log.info("전표 상세(모듈별) 조회 요청: {}", request);

        return slipDetailsModuleMapper.selectModuleList(request);
    }
}

