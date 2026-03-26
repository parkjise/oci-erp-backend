package com.ocic.onerp.appr.main.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.appr.main.dto.ErpApprovalStatRow;
import com.ocic.onerp.appr.main.mapper.ErpApprovalSummaryMapper;
import com.ocic.onerp.common.security.SecurityContextUtils;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ErpApprovalSummaryService {

    private final ErpApprovalSummaryMapper erpApprovalSummaryMapper;
    private final SecurityContextUtils securityContextUtils;

    @Transactional(readOnly = true)
    public List<ErpApprovalStatRow> getSummary() {
        String officeId = securityContextUtils.getCurrentOfficeId().orElse("OSE");
        String writerGuid = securityContextUtils.getCurrentUserIdOrSystem();
        return erpApprovalSummaryMapper.selectErpApprovalSummary(officeId, writerGuid);
    }
}
