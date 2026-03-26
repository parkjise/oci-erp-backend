package com.ocic.onerp.fcm.gl.slip.service;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipDetailsDrCrRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipDetailsDrCrResponse;
import com.ocic.onerp.fcm.gl.slip.mapper.SlipDetailsDrCrMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SlipDetailsDrCrService {
    private final SlipDetailsDrCrMapper slipDetailsDrCrMapper;

    /**
     * 전표 상세 차대불일치 조회
     */
    @Transactional(readOnly = true)
    public List<SlipDetailsDrCrResponse> selectDRCRList(SlipDetailsDrCrRequest request){
        log.info("전표 상세 차대불일치 조회 요청: {}", request);

        return slipDetailsDrCrMapper.selectDRCRList(request);
    }
}
