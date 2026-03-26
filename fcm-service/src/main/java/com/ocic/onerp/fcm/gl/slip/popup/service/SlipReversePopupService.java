package com.ocic.onerp.fcm.gl.slip.popup.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipReversePopupRequest;
import com.ocic.onerp.fcm.gl.slip.popup.dto.SlipReversePopupResponse;
import com.ocic.onerp.fcm.gl.slip.popup.mapper.SlipReversePopupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class SlipReversePopupService {

    private final SlipReversePopupMapper slipReversePopupMapper;
    private final SecurityContextUtils securityContextUtils;

    @Transactional
    public SlipReversePopupResponse reverseSlip(SlipReversePopupRequest request) {
        // 1. 입력 검증
        if (!StringUtils.hasText(request.getSourceSlpHeaderId())) {
            throw new OnerpBizException("원본 전표 ID가 없습니다.");
        }
        if (!StringUtils.hasText(request.getNewGlDate())) {
            throw new OnerpBizException("회계 일자가 없습니다.");
        }
        if (!StringUtils.hasText(request.getNewDept())) {
            throw new OnerpBizException("작성 부서가 없습니다.");
        }
        if (!StringUtils.hasText(request.getNewDescription())) {
            throw new OnerpBizException("적요가 없습니다.");
        }
        if (!StringUtils.hasText(request.getReverseType())) {
            throw new OnerpBizException("역분개 유형이 선택되지 않았습니다.");
        }

        // 2. 새 ID 생성 (시퀀스 사용)
        String newSlpHeaderId = String.valueOf(slipReversePopupMapper.selectNextSlpHeaderId());

        // 3. 새 일련번호 생성
        String newSerAckSlp = slipReversePopupMapper.selectNextSer(request.getNewGlDate());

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
        params.put("reverseType", request.getReverseType());
        params.put("userId", getCurrentUser());
        params.put("terminalId", "IP_ADDRESS"); // TODO: 실제 IP 연동 필요시 수정

        // 5. 헤더 복사 (역분개)
        slipReversePopupMapper.copyHeader(params);

        // 6. 상세 복사 (역분개)
        slipReversePopupMapper.copyDetail(params);

        // 6-1. 원천 전표 역분개 정보 업데이트
        slipReversePopupMapper.updateSourceSlipReversed(params);

        // 7. 응답 생성
        SlipReversePopupResponse response = new SlipReversePopupResponse();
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
