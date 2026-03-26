/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistService.java
 * 설명        : 예산통제 등록 Service
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.ma.budget.master.dto.request.*;
import com.ocic.onerp.ma.budget.master.dto.response.*;
import com.ocic.onerp.ma.budget.master.mapper.BudgetCtrlRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BudgetCtrlRegistService {

    private final BudgetCtrlRegistMapper budgetCtrlRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 부서 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCtrlRegistHierResponse> selectDeptHier(BudgetCtrlRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCtrlRegistMapper.selectDeptHier(request);
    }

    /**
     * 계정 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCtrlRegistHierResponse> selectAcctHier(BudgetCtrlRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCtrlRegistMapper.selectAcctHier(request);
    }

    /**
     * 프로젝트 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCtrlRegistHierResponse> selectProjectHier(BudgetCtrlRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCtrlRegistMapper.selectProjectHier(request);
    }

    /**
     * 기간 계층 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCtrlRegistHierResponse> selectPeriodHier(BudgetCtrlRegistHierSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCtrlRegistMapper.selectPeriodHier(request);
    }

    /**
     * 예산통제 목록 조회
     */
    @Transactional(readOnly = true)
    public List<BudgetCtrlRegistListResponse> selectListHeader(BudgetCtrlRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return budgetCtrlRegistMapper.selectListHeader(request);
    }

    /**
     * 예산통제 저장 (C/U/D)
     */
    @Transactional
    public void saveHeader(
            HttpServletRequest req,
            BudgetCtrlRegistSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (BudgetCtrlRegistData data : request.getList()) {
            // 공통 필드 설정
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                budgetCtrlRegistMapper.insertHeader(data);
            } else if ("U".equals(rowStatus)) {
                budgetCtrlRegistMapper.updateHeader(data);
            } else if ("D".equals(rowStatus)) {
                budgetCtrlRegistMapper.deleteHeader(data);
            }
        }
    }

    /**
     * 예산통제 단건 저장 (Update Only)
     */
    @Transactional
    public int saveOne(
            HttpServletRequest req,
            BudgetCtrlRegistData data) {
        if (data == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        data.setLastUpdatedBy(userId);
        data.setTerminalId(terminalId);
        data.setProgramId(programId);

        budgetCtrlRegistMapper.updateHeader(data);
        return 1;
    }

    /**
     * 예산통제 시작 (프로시저 호출)
     */
    @Transactional
    public BudgetCtrlRegistStartCtlResponse startControl(BudgetCtrlRegistStartCtlRequest request) {
        if (request == null || request.getAsBgCodeId() == null || request.getAsBgCodeId().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        Long ctlId;
        try {
            ctlId = Long.parseLong(request.getAsBgCodeId());
        } catch (NumberFormatException e) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Invalid Budget Code ID format");
        }

        try {
            // 01. Getting BG Control Informs
            BudgetCtrlRegistBgCodeResponse bgCode = budgetCtrlRegistMapper.selectBgCode(ctlId);
            if (bgCode == null) {
                // Procedure logic: returns 'NOT OK!' if not exist
                return BudgetCtrlRegistStartCtlResponse.builder()
                        .pResult("NOT OK!")
                        .pErrBuff("BG Code not found for id: " + ctlId)
                        .build();
            }

            // Update bg_detail orphans
            budgetCtrlRegistMapper.updateBgDetail();

            // 02. Delete exist datas
            // Delete orphans first
            budgetCtrlRegistMapper.deleteBgSummaryOrphans();
            budgetCtrlRegistMapper.deleteBgHistoryOrphans();

            // Delete specifically for this ctlId
            budgetCtrlRegistMapper.deleteBgSummaryByCtlId(ctlId);
            budgetCtrlRegistMapper.deleteBgHistoryByCtlId(ctlId);

            // 03. Creating Budget Summary
            budgetCtrlRegistMapper.insertBgSummary(ctlId);

            // 04, 05, etc. Creating history of Budget from various views
            String[] views = {
                    "bg_all_org_v1", // Expense + Investment
                    "bg_all_org_v2", // Approved PO
                    "bg_all_org_v31", // Approved AP
                    "bg_all_org_v32", // Transfered to GL from AP
                    "bg_all_org_v33", // Transfered to AP from Biz
                    "bg_all_org_v39", // Store OutPut
                    "bg_all_org_v35" // Store OutPut_minus, Actual Cost
            };

            for (String view : views) {
                // log.debug("Inserting history from view: {}", view);
                budgetCtrlRegistMapper.insertBgHistoryFromView(BudgetCtrlRegistHistorySaveRequest.builder()
                        .viewName(view)
                        .ctlId(ctlId)
                        .build());
            }

            // 06. Updating status
            budgetCtrlRegistMapper.updateBgCodeStatus(ctlId);

            return BudgetCtrlRegistStartCtlResponse.builder()
                    .pResult("OK") // Procedure set v_result := 'OK'; (implicit)
                    .pErrBuff(null)
                    .build();

        } catch (Exception e) {
            e.printStackTrace();
            // Mimic exception handling of the procedure
            // v_err_buff := r_bg_code.bg_code||'-'||sqlerrm;
            // p_result := 'NOT OK!';
            return BudgetCtrlRegistStartCtlResponse.builder()
                    .pResult("NOT OK!")
                    .pErrBuff(e.getMessage())
                    .build();
        }
    }
}
