/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardRegistService.java
 * 설명        :
 * 변경이력    :
 * - 2026-01-06 : Admin (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;

import com.ocic.onerp.fcm.md.other.dto.request.CorpCardRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.CorpCardRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.CorpCardRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.CorpCardRegistListResponse;
import com.ocic.onerp.fcm.md.other.mapper.CorpCardRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CorpCardRegistService {

    private final CorpCardRegistMapper CorpCardRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 법인카드 목록 조회
     */
    @Transactional(readOnly = true)
    public List<CorpCardRegistListResponse> selectCorpCardList(CorpCardRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        // asOfficeId 없으면 기본값 설정
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
            request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
        }
        return CorpCardRegistMapper.selectCorpCardList(request);
    }

    /**
     * 법인카드 중복체크
     */
    @Transactional(readOnly = true)
    public int checkDuplication(CorpCardRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        // officeId 기본값(조회랑 동일하게)
        if (request.getAsOfficeId() == null || request.getAsOfficeId().isBlank()) {
            request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
        }

        // 카드번호 필수 (중복체크 자체가 이 값 없으면 의미없음)
        if (request.getAsCardNbr() == null || request.getAsCardNbr().isBlank()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        // 카드번호 정규화(공백 제거 + 하이픈 제거)
        request.setAsCardNbr(request.getAsCardNbr().trim());

        return CorpCardRegistMapper.checkDuplication(request);

    }

    /**
     * 법인카드 저장(생성/수정/삭제)
     */
    @Transactional(readOnly = false)
    public void saveCorpCard(
            HttpServletRequest req,
            CorpCardRegistSaveRequest request) {

        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        String user = getCurrentUser();
        String ip = IpUtil.getPublicIp(req);

        for (CorpCardRegistData data : request.getData()) {
            data.setLastUpdatedBy(user);
            data.setTerminalId(ip);

            switch (data.getRowStatus()) {
                case "C":
                    CorpCardRegistMapper.insertCorpCard(data);
                    break;
                case "U":
                    CorpCardRegistMapper.updateCorpCard(data);
                    break;
                case "D":
                    CorpCardRegistMapper.deleteCorpCard(data);
                    break;
                default:
                    throw new OnerpBizException(ErrorCode.INVALID_INPUT);
            }
        }
    }

    protected String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode()
                .orElse("SYSTEM");
    }
}