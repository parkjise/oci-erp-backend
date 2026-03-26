/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistService.java
 * 설명        : 예산코드 등록 Service
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.ma.budget.master.dto.request.*;
import com.ocic.onerp.ma.budget.master.dto.response.*;
import com.ocic.onerp.ma.budget.master.mapper.BudgetCodeRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BudgetCodeRegistService {

    private final BudgetCodeRegistMapper budgetCodeRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 부서 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistHierResponse> selectDeptHier(BudgetCodeRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectDeptHier(request);
    }

    /**
     * 계정 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistHierResponse> selectAcctHier(BudgetCodeRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectAcctHier(request);
    }

    /**
     * 프로젝트 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistHierResponse> selectProjectHier(BudgetCodeRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectProjectHier(request);
    }

    /**
     * 기간 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistHierResponse> selectPeriodHier(BudgetCodeRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectPeriodHier(request);
    }

    /**
     * 부서 탭 목록 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistDeptListResponse> selectListTabDept(BudgetCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectListTabDept(request);
    }

    /**
     * 계정 탭 목록 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistAccountListResponse> selectListTabAccount(BudgetCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectListTabAccount(request);
    }

    /**
     * 프로젝트 탭 목록 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistProjectListResponse> selectListTabProject(BudgetCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectListTabProject(request);
    }

    /**
     * 기간 탭 목록 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistPeriodListResponse> selectListTabPeriod(BudgetCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectListTabPeriod(request);
    }

    /**
     * 미할당부서 탭 목록 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCodeRegistUnassignedListResponse> selectListTabUnassigned(BudgetCodeRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCodeRegistMapper.selectListTabUnassigned(request);
    }

    /**
     * 부서 저장 (C/U/D)
     */
    @Transactional
    public void saveDeptHeader(
            HttpServletRequest req,
            BudgetCodeRegistDeptSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (BudgetCodeRegistDeptData data : request.getList()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                budgetCodeRegistMapper.insertDeptHeader(data);
            } else if ("U".equals(rowStatus)) {
                budgetCodeRegistMapper.updateDeptHeader(data);
            } else if ("D".equals(rowStatus)) {
                budgetCodeRegistMapper.deleteDeptHeader(data);
            }
        }
    }

    /**
     * 계정 저장 (C/U/D)
     */
    @Transactional
    public void saveAccountHeader(
            HttpServletRequest req,
            BudgetCodeRegistAccountSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (BudgetCodeRegistAccountData data : request.getList()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                budgetCodeRegistMapper.insertAccountHeader(data);
            } else if ("U".equals(rowStatus)) {
                budgetCodeRegistMapper.updateAccountHeader(data);
            } else if ("D".equals(rowStatus)) {
                budgetCodeRegistMapper.deleteAccountHeader(data);
            }
        }
    }

    /**
     * 프로젝트 저장 (C/U/D)
     */
    @Transactional
    public void saveProjectHeader(
            HttpServletRequest req,
            BudgetCodeRegistProjectSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (BudgetCodeRegistProjectData data : request.getList()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                budgetCodeRegistMapper.insertProjectHeader(data);
            } else if ("U".equals(rowStatus)) {
                budgetCodeRegistMapper.updateProjectHeader(data);
            } else if ("D".equals(rowStatus)) {
                budgetCodeRegistMapper.deleteProjectHeader(data);
            }
        }
    }

    /**
     * 기간 저장 (C/U/D)
     */
    @Transactional
    public void savePeriodHeader(
            HttpServletRequest req,
            BudgetCodeRegistPeriodSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (BudgetCodeRegistPeriodData data : request.getList()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                budgetCodeRegistMapper.insertPeriodHeader(data);
            } else if ("U".equals(rowStatus)) {
                budgetCodeRegistMapper.updatePeriodHeader(data);
            } else if ("D".equals(rowStatus)) {
                budgetCodeRegistMapper.deletePeriodHeader(data);
            }
        }
    }
}

