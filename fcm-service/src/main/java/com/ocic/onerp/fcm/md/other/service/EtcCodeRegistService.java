/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EtcCodeRegistService.java
 * 설명        : 기타코드등록 Service
 * 변경이력    :
 * - 2026.01.21 : TO-BE 생성
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.EtcCodeRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.EtcCodeRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.EtcCodeRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.EtcCodeRegistListResponse;
import com.ocic.onerp.fcm.md.other.mapper.EtcCodeRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EtcCodeRegistService {

    private final EtcCodeRegistMapper etcCodeRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 기타코드등록 목록 조회
     */
    @Transactional(readOnly = true)
    public List<EtcCodeRegistListResponse> selectEtcCodeRegistList(EtcCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return etcCodeRegistMapper.selectEtcCodeRegistList(request);
    }

    /**
     * 기타코드등록 저장 (C/U/D)
     */
    @Transactional
    public void saveEtcCodeRegist(
            HttpServletRequest req,
            EtcCodeRegistSaveRequest request) {

        if (request == null || request.getData() == null || request.getData().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String user = getCurrentUser();
        String ip = IpUtil.getPublicIp(req);

        for (EtcCodeRegistData data : request.getData()) {
            if (data == null || data.getRowStatus() == null) {
                throw new OnerpBizException(ErrorCode.INVALID_INPUT);
            }

            data.setLastUpdatedBy(user);
            data.setTerminalId(ip);

            switch (data.getRowStatus()) {
                case "C":
                    // 신규 등록 시 OFFICE_ID 설정
                    if (data.getOfficeId() == null || data.getOfficeId().isEmpty()) {
                        throw new OnerpBizException(ErrorCode.INVALID_INPUT, "사업장ID는 필수입니다.");
                    }
                    etcCodeRegistMapper.insertEtcCodeRegist(data);
                    break;
                case "U":
                    etcCodeRegistMapper.updateEtcCodeRegist(data);
                    break;
                case "D":
                    etcCodeRegistMapper.deleteEtcCodeRegist(data);
                    break;
                default:
                    throw new OnerpBizException(ErrorCode.INVALID_INPUT, "잘못된 rowStatus입니다.");
            }
        }
    }

    protected String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode()
                .orElse("SYSTEM");
    }
}
