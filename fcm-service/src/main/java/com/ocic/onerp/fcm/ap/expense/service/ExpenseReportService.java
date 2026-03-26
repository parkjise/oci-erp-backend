package com.ocic.onerp.fcm.ap.expense.service;

import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseReportRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseReportResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.ExpenseReportMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExpenseReportService {
    private final ExpenseReportMapper expenseReportMapper;

    /**
     * 비용내역 마스터 조회
     */
    @Transactional(readOnly = true)
    public List<ExpenseReportResponse.Master> selectCostMasterList(ExpenseReportRequest request) {
        log.info("비용내역 마스터 조회 요청: {}", request);
        preprocessRequest(request);
        
        expenseReportMapper.selectCostMasterList(request);
        
        return convertToMasterResponse(request.getResult());
    }

    /**
     * 비용내역 상세 조회
     */
    @Transactional(readOnly = true)
    public List<ExpenseReportResponse.Detail> selectCostDetailList(ExpenseReportRequest request) {
        log.info("비용내역 상세 조회 요청: {}", request);
        preprocessRequest(request);
        
        expenseReportMapper.selectCostDetailList(request);
        
        return convertToDetailResponse(request.getResult());
    }

    /**
     * 비용내역 월별 조회
     */
    @Transactional(readOnly = true)
    public List<ExpenseReportResponse.Month> selectCostMonthList(ExpenseReportRequest request) {
        log.info("비용내역 월별 조회 요청: {}", request);
        preprocessRequest(request);
        
        expenseReportMapper.selectCostMonthList(request);
        
        return convertToMonthResponse(request.getResult());
    }

    /**
     * 비용내역 공정별 조회
     */
    @Transactional(readOnly = true)
    public List<ExpenseReportResponse.Process> selectCostProcessList(ExpenseReportRequest request) {
        log.info("비용내역 공정별 조회 요청: {}", request);
        preprocessRequest(request);
        
        expenseReportMapper.selectCostProcessList(request);
        
        return convertToProcessResponse(request.getResult());
    }

    /**
     * Request 파라미터 전처리
     * - 'all' 또는 빈 값을 '%'로 변환
     */
    private void preprocessRequest(ExpenseReportRequest request) {
        // dvs: 'all'이면 '%', 그 외는 그대로
        if (!StringUtils.hasText(request.getDvs()) || "all".equalsIgnoreCase(request.getDvs())) {
            request.setDvs("%");
        }

        // pssnDept: null/empty면 '%'
        if (!StringUtils.hasText(request.getPssnDept())) {
            request.setPssnDept("%");
        }

        // reqPer: null/empty면 '%'
        if (!StringUtils.hasText(request.getReqPer())) {
            request.setReqPer("%");
        }

        // accCdeFrom: null/empty면 '%'
        if (!StringUtils.hasText(request.getAccCdeFrom())) {
            request.setAccCdeFrom("%");
        }

        // accCdeTo: null/empty면 '%'
        if (!StringUtils.hasText(request.getAccCdeTo())) {
            request.setAccCdeTo("%");
        }

        // purType: 'all'이면 '%', 그 외는 그대로
        if (!StringUtils.hasText(request.getPurType()) || "all".equalsIgnoreCase(request.getPurType())) {
            request.setPurType("%");
        }

        // approved: null/empty면 '%'
        if (!StringUtils.hasText(request.getApproved())) {
            request.setApproved("%");
        }

        // result 필드 초기화
        request.setResult(null);

        log.debug("전처리 완료된 요청: {}", request);
    }

    /**
     * HashMap 결과를 Master DTO로 변환
     */
    private List<ExpenseReportResponse.Master> convertToMasterResponse(List<Map<String, Object>> resultList) {
        if (resultList == null) {
            return new ArrayList<>();
        }

        List<ExpenseReportResponse.Master> responses = new ArrayList<>();
        for (Map<String, Object> row : resultList) {
            ExpenseReportResponse.Master response = new ExpenseReportResponse.Master();
            response.setLvl1(getString(row, "LVL_1"));
            response.setLvl1Nme(getString(row, "LVL_1_NME"));
            response.setLvl2(getString(row, "LVL_2"));
            response.setLvl3(getString(row, "LVL_3"));
            response.setLvl4(getString(row, "LVL_4"));
            response.setLvl5(getString(row, "LVL_5"));
            response.setCurr(getString(row, "CURR"));
            response.setAmt(getBigDecimal(row, "AMT"));
            response.setECurrFormat(getString(row, "E_CURR_FORMAT"));
            responses.add(response);
        }
        return responses;
    }

    /**
     * HashMap 결과를 Detail DTO로 변환
     */
    private List<ExpenseReportResponse.Detail> convertToDetailResponse(List<Map<String, Object>> resultList) {
        if (resultList == null) {
            return new ArrayList<>();
        }

        List<ExpenseReportResponse.Detail> responses = new ArrayList<>();
        for (Map<String, Object> row : resultList) {
            ExpenseReportResponse.Detail response = new ExpenseReportResponse.Detail();
            response.setLvl1(getString(row, "LVL_1"));
            response.setLvl2(getString(row, "LVL_2"));
            response.setLvl3(getString(row, "LVL_3"));
            response.setLvl4(getString(row, "LVL_4"));
            response.setLvl5(getString(row, "LVL_5"));
            response.setLvl1Nme(getString(row, "LVL_1_NME"));
            response.setLvl2Nme(getString(row, "LVL_2_NME"));
            response.setLvl3Nme(getString(row, "LVL_3_NME"));
            response.setLvl4Nme(getString(row, "LVL_4_NME"));
            response.setLvl5Nme(getString(row, "LVL_5_NME"));
            response.setSrcKey(getString(row, "SRC_KEY"));
            response.setSeq(getString(row, "SEQ"));
            response.setDescription(getString(row, "DESCRIPTION"));
            response.setCurr(getString(row, "CURR"));
            response.setDrAmt(getBigDecimal(row, "DR_AMT"));
            response.setCrAmt(getBigDecimal(row, "CR_AMT"));
            response.setGlKey(getString(row, "GL_KEY"));
            response.setAccCde(getString(row, "ACC_CDE"));
            response.setAccNme(getString(row, "ACC_NME"));
            response.setPssnDept(getString(row, "PSSN_DEPT"));
            response.setPssnDeptNme(getString(row, "PSSN_DEPT_NME"));
            response.setProject(getString(row, "PROJECT"));
            response.setProjectNme(getString(row, "PROJECT_NME"));
            response.setAccMgmtNbr1Nme(getString(row, "ACC_MGMT_NBR1_NME"));
            response.setECurrFormat(getString(row, "E_CURR_FORMAT"));
            responses.add(response);
        }
        return responses;
    }

    /**
     * HashMap 결과를 Month DTO로 변환
     */
    private List<ExpenseReportResponse.Month> convertToMonthResponse(List<Map<String, Object>> resultList) {
        if (resultList == null) {
            return new ArrayList<>();
        }

        List<ExpenseReportResponse.Month> responses = new ArrayList<>();
        for (Map<String, Object> row : resultList) {
            ExpenseReportResponse.Month response = new ExpenseReportResponse.Month();
            response.setLvl1(getString(row, "LVL_1"));
            response.setLvl2(getString(row, "LVL_2"));
            response.setLvl3(getString(row, "LVL_3"));
            response.setLvl4(getString(row, "LVL_4"));
            response.setLvl5(getString(row, "LVL_5"));
            response.setLvl1Nme(getString(row, "LVL_1_NME"));
            response.setLvl2Nme(getString(row, "LVL_2_NME"));
            response.setLvl3Nme(getString(row, "LVL_3_NME"));
            response.setLvl4Nme(getString(row, "LVL_4_NME"));
            response.setLvl5Nme(getString(row, "LVL_5_NME"));
            response.setCurr(getString(row, "CURR"));
            response.setECurrFormat(getString(row, "E_CURR_FORMAT"));
            response.setYyyymm(getString(row, "YYYYMM"));
            response.setAmt(getBigDecimal(row, "AMT"));
            response.setUser(getString(row, "USER"));
            responses.add(response);
        }
        return responses;
    }

    /**
     * HashMap 결과를 Process DTO로 변환
     */
    private List<ExpenseReportResponse.Process> convertToProcessResponse(List<Map<String, Object>> resultList) {
        if (resultList == null) {
            return new ArrayList<>();
        }

        List<ExpenseReportResponse.Process> responses = new ArrayList<>();
        for (Map<String, Object> row : resultList) {
            ExpenseReportResponse.Process response = new ExpenseReportResponse.Process();
            response.setLvl1(getString(row, "LVL_1"));
            response.setLvl2(getString(row, "LVL_2"));
            response.setLvl3(getString(row, "LVL_3"));
            response.setLvl4(getString(row, "LVL_4"));
            response.setLvl5(getString(row, "LVL_5"));
            response.setLvl1Nme(getString(row, "LVL_1_NME"));
            response.setLvl2Nme(getString(row, "LVL_2_NME"));
            response.setLvl3Nme(getString(row, "LVL_3_NME"));
            response.setLvl4Nme(getString(row, "LVL_4_NME"));
            response.setLvl5Nme(getString(row, "LVL_5_NME"));
            response.setCurr(getString(row, "CURR"));
            response.setECurrFormat(getString(row, "E_CURR_FORMAT"));
            response.setYyyymm(getString(row, "YYYYMM"));
            response.setCstCde(getString(row, "CST_CDE"));
            response.setCstNme(getString(row, "CST_NME"));
            response.setAmt(getBigDecimal(row, "AMT"));
            response.setUserId(getString(row, "USER"));
            responses.add(response);
        }
        return responses;
    }

    /**
     * Map에서 String 값 추출
     */
    private String getString(Map<String, Object> row, String key) {
        Object value = row.get(key);
        return value != null ? value.toString() : null;
    }

    /**
     * Map에서 BigDecimal 값 추출
     */
    private BigDecimal getBigDecimal(Map<String, Object> row, String key) {
        Object value = row.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }
        if (value instanceof Number) {
            return BigDecimal.valueOf(((Number) value).doubleValue());
        }
        try {
            return new BigDecimal(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
