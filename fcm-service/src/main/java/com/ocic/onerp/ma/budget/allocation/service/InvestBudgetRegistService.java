/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestBudgetRegistService.java
 * 설명        : 투자예산 등록 Service
 */
package com.ocic.onerp.ma.budget.allocation.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistBgCodeIdRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistControlCodeRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistData;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistInitRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistSaveRequest;
import com.ocic.onerp.ma.budget.allocation.dto.request.InvestBudgetRegistSrchRequest;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistBgCodeIdResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistControlCodeResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistInitResponse;
import com.ocic.onerp.ma.budget.allocation.dto.response.InvestBudgetRegistListResponse;
import com.ocic.onerp.ma.budget.allocation.mapper.InvestBudgetRegistMapper;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class InvestBudgetRegistService {

    private final InvestBudgetRegistMapper investBudgetRegistMapper;
    private final SecurityContextUtils securityContextUtils;

    @Transactional(readOnly = true)
    public InvestBudgetRegistInitResponse init(InvestBudgetRegistInitRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return investBudgetRegistMapper.init(request);
    }

    @Transactional(readOnly = true)
    public InvestBudgetRegistBgCodeIdResponse selectBgCodeId(InvestBudgetRegistBgCodeIdRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return investBudgetRegistMapper.selectBgCodeId(request);
    }

    @Transactional(readOnly = true)
    public List<InvestBudgetRegistListResponse> selectListHeader(InvestBudgetRegistSrchRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return investBudgetRegistMapper.selectListHeader(request);
    }

    @Transactional(readOnly = true)
    public List<InvestBudgetRegistControlCodeResponse> selectControlCodeList(
            InvestBudgetRegistControlCodeRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return investBudgetRegistMapper.selectControlCodeList(request);
    }

    @Transactional
    public void saveHeader(HttpServletRequest req, InvestBudgetRegistSaveRequest request) {
        if (request == null || request.getList() == null || request.getList().isEmpty()) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = securityContextUtils.getCurrentUserIdOrSystem();
        String terminalId = IpUtil.getPublicIp(req);
        String programId = "FCM-SERVICE";

        for (InvestBudgetRegistData data : request.getList()) {
            data.setLastUpdatedBy(userId);
            data.setTerminalId(terminalId);
            data.setProgramId(programId);

            String rowStatus = data.getRowStatus();
            if ("C".equals(rowStatus)) {
                investBudgetRegistMapper.insertHeader(data);
            } else if ("U".equals(rowStatus)) {
                investBudgetRegistMapper.updateHeader(data);
            } else if ("D".equals(rowStatus)) {
                investBudgetRegistMapper.backupBeforeDelete(data);
                investBudgetRegistMapper.deleteHeader(data);
            }
        }
    }
}
