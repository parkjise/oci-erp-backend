/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistService.java
 * 설명        : 프로젝트 등록 Service
 * AS-IS      : ACAC108E0ServiceImpl
 * 변경이력    :
 * - 2026.02.11 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistCostCodeSrchRequest;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistData;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistSaveRequest;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistSrchRequest;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistCostCodeListResponse;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistListResponse;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistTreeResponse;
import com.ocic.onerp.ma.budget.master.mapper.ProjectRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectRegistService {

    private final ProjectRegistMapper projectRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 프로젝트 트리 조회
     */
    @Transactional(readOnly = true)
    public List<ProjectRegistTreeResponse> selectListTree(ProjectRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return projectRegistMapper.selectListTree(request);
    }

    /**
     * 프로젝트 목록 조회
     */
    @Transactional(readOnly = true)
    public List<ProjectRegistListResponse> selectListHeader(ProjectRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return projectRegistMapper.selectListHeader(request);
    }

    /**
     * 공정코드 목록 조회
     */
    @Transactional(readOnly = true)
    public List<ProjectRegistCostCodeListResponse> selectCostCodeList(ProjectRegistCostCodeSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return projectRegistMapper.selectCostCodeList(request);
    }

    /**
     * 프로젝트 저장 (C/U/D)
     */
    @Transactional
    public void saveHeader(
            HttpServletRequest req,
            ProjectRegistSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (ProjectRegistData data : request.getList()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                projectRegistMapper.insertHeader(data);
            } else if ("U".equals(rowStatus)) {
                projectRegistMapper.updateHeader(data);
            } else if ("D".equals(rowStatus)) {
                projectRegistMapper.deleteHeader(data);
            }
        }
    }
}

