/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetControlService.java (fcm-service)
 * 설명        : 예산 통제 서비스 (Budget Control Service)
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.service;

import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseBudgetCheckRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseBudgetCheckResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.BudgetControlMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class BudgetControlService {

    private final BudgetControlMapper budgetControlMapper;

    /**
     * 예산 가용 확인 (P_CHK_BG_AMT_PB2)
     * <p>
     * 지출결의 등록 시 선택한 부서/계정/프로젝트에 대한 예산 가용 여부를 확인합니다.
     * 
     * @param request 예산 확인 파라미터 (officeId, dept, accCode, projectCode 등)
     * @return 예산 잔액 및 통제 유형 정보 (bgAmt, rmAmt, bgCtrlType)
     */
    @Transactional
    public ExpenseBudgetCheckResponse checkBudget(ExpenseBudgetCheckRequest request) {
        Map<String, Object> params = new HashMap<>();

        // DTO 데이터를 Map으로 변환 (MyBatis 연동을 위함)
        params.put("officeId", request.getOfficeId());
        params.put("dept", request.getDept());
        params.put("accCode", request.getAccCode());
        params.put("projectCode", request.getProjectCode());
        params.put("glDate", request.getGlDate());
        params.put("amount", request.getAmount());

        // GL_DATE 설정 (파라미터로 넘어오지 않는 경우 현재 날짜 사용)
        if (params.get("glDate") == null) {
            String glDate = java.time.LocalDate.now().format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd"));
            params.put("glDate", glDate);
        }

        // 1. 예산 그룹 확인 (Check Budget Group)
        Map<String, Object> groupCheck = budgetControlMapper.checkBudgetGroup(params);
        if (groupCheck == null || ((Number) groupCheck.get("v_cnt")).intValue() == 0) {
            // 예산 통제 대상이 아님
            return null;
        }
        if (((Number) groupCheck.get("v_cnt")).intValue() > 1) {
            throw new RuntimeException("예산 Summary에 중복 데이터가 존재합니다.");
        }

        // 후속 쿼리를 위해 그룹 정보를 파라미터에 병합
        params.putAll(groupCheck);
        params.put("bgCode", groupCheck.get("BG_CODE"));
        params.put("bgDeptP", groupCheck.get("BG_DEPT_P"));
        params.put("bgAcctP", groupCheck.get("BG_ACCT_P"));
        params.put("bgProjP", groupCheck.get("BG_PROJ_P"));
        params.put("expenseYn", groupCheck.get("EXPENSE_YN"));
        params.put("investYn", groupCheck.get("INVEST_YN"));
        params.put("bgYear", groupCheck.get("BG_YEAR"));

        // 2. 예산 통제 정보 조회 (Get Budget Control Info)
        Map<String, Object> bgCodeInfo = budgetControlMapper.getBudgetControlInfo(params);
        if (bgCodeInfo == null) {
            return null;
        }

        String bgControl = (String) bgCodeInfo.get("BG_CONTROL");

        if (bgControl == null || (!"A".equals(bgControl) && !"1".equals(bgControl) && !"2".equals(bgControl))) {
            return null; // 통제 안함 (Active Control 아님)
        }

        String status = (String) bgCodeInfo.get("STATUS");
        if (!"Completed".equals(status)) {
            if ("New".equals(status))
                throw new RuntimeException("예산집행이 실행되지 않았습니다.");
            if ("Processing".equals(status))
                throw new RuntimeException("예산집행이 실행중입니다.");
            if ("Saved".equals(status))
                throw new RuntimeException("예산통제 하지 않는 부서 계정입니다.");
            return null;
        }

        params.put("bgPeriod", bgCodeInfo.get("BG_PERIOD"));
        params.put("forwardYn", bgCodeInfo.get("FORWARD_YN"));
        params.put("bgDept", bgCodeInfo.get("BG_DEPT"));
        params.put("bgAcct", bgCodeInfo.get("BG_ACCT"));
        params.put("bgProject", bgCodeInfo.get("BG_PROJECT"));

        // 3. 예산 기간 조회 (Get Budget Period)
        Map<String, Object> periodInfo = budgetControlMapper.getBudgetPeriod(params);
        if (periodInfo != null) {
            params.put("parentCode", periodInfo.get("PARENT_CODE"));
        }

        // 4. 예산 금액 조회 (Get Amounts)
        // 예산 통제 유형에 따른 파라미터 설정
        params.put("bgDeptType", bgCodeInfo.get("BG_DEPT"));
        params.put("bgAcctType", bgCodeInfo.get("BG_ACCT"));
        params.put("bgProjectType", bgCodeInfo.get("BG_PROJECT"));

        Map<String, Object> amounts = budgetControlMapper.getBudgetAmounts(params);
        BigDecimal budgetAmt = (BigDecimal) defaults(amounts.get("BUDGET_AMT"), BigDecimal.ZERO);
        BigDecimal actualAmt = (BigDecimal) defaults(amounts.get("ACTUAL_AMT"), BigDecimal.ZERO);

        // 잔액 계산 (지출결의 AP 유형 로직)
        // Legacy: remain = budget - actual
        BigDecimal remainAmt = budgetAmt.subtract(actualAmt);

        // Frontend expects '1' (Warn) or '2' (Error). Map 'A' to '2'.
        String ctrlType = (String) bgCodeInfo.get("BG_CONTROL");
        if ("A".equals(ctrlType)) {
            ctrlType = "2";
        }
        // Check if DB has BG_CONTROL_TYPE name? Legacy passes LS_BG_CTRL_TYPE.
        // In some systems '1'=Warn, '2'=Error.
        // We need to return this so frontend can alert.

        return ExpenseBudgetCheckResponse.builder()
                .bgAmt(budgetAmt)
                .rmAmt(remainAmt)
                .bgCtrlType(ctrlType)
                .build();
    }

    private Object defaults(Object val, Object def) {
        return val == null ? def : val;
    }
}
