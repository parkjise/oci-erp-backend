/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistService.java
 * 설명        : 코드등록 Service
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.ARCodeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.ARCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.ARCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.request.ArCodeInqirePopupSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.ARCodeRegistDetailResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ARCodeRegistHeaderResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ArCodeInqirePopupListResponse;
import com.ocic.onerp.fcm.md.other.mapper.ARCodeRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ARCodeRegistService {

    private final ARCodeRegistMapper arCodeRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 코드등록 헤더 목록 조회
     */
    @Transactional(readOnly = true)
    public List<ARCodeRegistHeaderResponse> selectListHeader(ARCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return arCodeRegistMapper.selectListHeader(request);
    }

    /**
     * 코드등록 상세 목록 조회
     */
    @Transactional(readOnly = true)
    public List<ARCodeRegistDetailResponse> selectListDetail(ARCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return arCodeRegistMapper.selectListDetail(request);
    }

    /**
     * 코드등록 저장 (C/U/D)
     */
    @Transactional
    public void saveHeader(
            HttpServletRequest req,
            ARCodeRegistSaveRequest request) {
        if (request == null || request.getData() == null || request.getData().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (ARCodeRegistData data : request.getData()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                arCodeRegistMapper.insertHeader(data);
            } else if ("U".equals(rowStatus)) {
                arCodeRegistMapper.updateHeader(data);
            } else if ("D".equals(rowStatus)) {
                arCodeRegistMapper.deleteHeader(data);
            }
        }
    }

    /**
     * AR 코드 조회 팝업 목록 조회
     * AS-IS: FcmPopService.selectArEtcList
     */
    @Transactional(readOnly = true)
    public List<ArCodeInqirePopupListResponse> selectArCodeInqirePopupList(ArCodeInqirePopupSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return arCodeRegistMapper.selectArCodeInqirePopupList(request);
    }
}

