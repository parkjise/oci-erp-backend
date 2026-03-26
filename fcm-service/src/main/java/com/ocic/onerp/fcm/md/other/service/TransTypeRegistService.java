/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransTypeRegistService.java
 * 설명        : 거래유형 등록 Service
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.TransTypeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.TransTypeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.TransTypeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.TransTypeRegistResponse;
import com.ocic.onerp.fcm.md.other.mapper.TransTypeRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TransTypeRegistService {

    private final TransTypeRegistMapper transTypeRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 거래유형 등록 목록 조회
     * AS-IS: ARAA101E0Service.selectListHeader
     */
    @Transactional(readOnly = true)
    public List<TransTypeRegistResponse> selectListHeader(TransTypeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return transTypeRegistMapper.selectListHeader(request);
    }

    /**
     * 거래유형 등록 저장 (C/U/D)
     * AS-IS: ARAA101E0Service.saveHeader
     */
    @Transactional
    public void saveHeader(
            HttpServletRequest req,
            TransTypeRegistSaveRequest request) {
        if (request == null || request.getData() == null || request.getData().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (TransTypeRegistData data : request.getData()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                transTypeRegistMapper.insertHeader(data);
            } else if ("U".equals(rowStatus)) {
                transTypeRegistMapper.updateHeader(data);
            } else if ("D".equals(rowStatus)) {
                transTypeRegistMapper.deleteHeader(data);
            }
        }
    }
}

