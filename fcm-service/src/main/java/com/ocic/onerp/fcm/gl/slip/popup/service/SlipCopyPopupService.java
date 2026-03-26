package com.ocic.onerp.fcm.gl.slip.popup.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipCopyPopupRequest;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipCopyPopupResponse;
import com.ocic.onerp.fcm.gl.slip.popup.mapper.SlipCopyPopupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SlipCopyPopupService {

    private final SlipCopyPopupMapper slipCopyPopupMapper;
    private final SecurityContextUtils securityContextUtils;

    @Transactional
    public SlipCopyPopupResponse copySlip(SlipCopyPopupRequest request) {
        // 1. 입력 검증
        if (!StringUtils.hasText(request.getSourceSlpHeaderId())) {
            throw new OnerpBizException("원본 전표 ID가 없습니다.");
        }
        if (!StringUtils.hasText(request.getNewGlDate())) {
            throw new OnerpBizException("회계 일자가 없습니다.");
        }
        if (!StringUtils.hasText(request.getNewDept())) {
            throw new OnerpBizException("작성 부서가 없습니다."); // 또는 기본값 설정?
        }
        if (!StringUtils.hasText(request.getNewDescription())) {
            throw new OnerpBizException("적요가 없습니다.");
        }

        // 2. 새 ID 생성 (시퀀스 사용)
        String newSlpHeaderId = String.valueOf(slipCopyPopupMapper.selectNextSlpHeaderId());

        // 3. 새 일련번호 생성
        String newSerAckSlp = slipCopyPopupMapper.selectNextSer(request.getNewGlDate());

        // 4. 파라미터 맵 구성
        Map<String, Object> params = new HashMap<>();
        params.put("sourceSlpHeaderId", request.getSourceSlpHeaderId());
        params.put("newSlpHeaderId", newSlpHeaderId);
        params.put("newGlDate", request.getNewGlDate());
        params.put("newDept", request.getNewDept());
        params.put("newSerAckSlp", newSerAckSlp);
        params.put("newDescription", request.getNewDescription());
        params.put("changeFrom", request.getChangeFrom());
        params.put("changeTo", request.getChangeTo());
        params.put("userId", getCurrentUser());

        // Terminal ID 등을 가져와야 하지만 여기서는 하드코딩 또는 생략 (Mapper에서 처리)
        params.put("terminalId", "IP_ADDRESS"); // 임시

        // 5. 헤더 복사
        slipCopyPopupMapper.copyHeader(params);

        // 6. 상세 복사
        slipCopyPopupMapper.copyDetail(params);

        // 7. 응답 생성
        SlipCopyPopupResponse response = new SlipCopyPopupResponse();
        response.setNewSlpHeaderId(newSlpHeaderId);
        // 전표 번호 포맷: 부서-일자-순번
        String slpNumber = request.getNewDept() + "-" + request.getNewGlDate() + "-" + newSerAckSlp;
        response.setNewSlpNumber(slpNumber);

        return response;
    }

    private String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode()
                .orElse("SYSTEM");
    }
}
