/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TaxCalculationService.java (fcm-service)
 * 설명        : 세금 계산 서비스 (Tax Calculation Service)
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.service;

import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistCalTaxRequest;
import com.ocic.onerp.fcm.ap.expense.mapper.TaxCalculationMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

@Slf4j
@Service
@RequiredArgsConstructor
public class TaxCalculationService {

    private final TaxCalculationMapper taxCalculationMapper;

    /**
     * 세금 재계산 (P_AP_INV_CAL_TAX)
     * <p>
     * 지출결의 내역에 대한 세금을 계산하고, 지출결의 상세(ACPAYCTFD) 및 부가세(ACVAT) 테이블에 데이터를 생성합니다.
     * 
     * @param params 세금 계산 파라미터 (OFFICE_ID, USER_ID, G_CURR 등)
     */
    @Transactional
    public void calculateTax(ExpenseRegistCalTaxRequest request) {
        Map<String, Object> params = new HashMap<>();

        // DTO 데이터를 Map으로 변환 (MyBatis 연동을 위함)
        params.put("mkOfficeId", request.getMkOfficeId());
        params.put("mkDept", request.getMkDept());
        params.put("mkDate", request.getMkDate());
        params.put("mkSer", request.getMkSer());
        params.put("gCurr", request.getGCurr());
        params.put("userId", request.getUserId());

        // 1. 초기 정보 조회 (최대 순번, 소수점 자리수) - Get Initial Info
        Map<String, Object> seqInfo = taxCalculationMapper.selectMaxSeqAndPrecision(params);
        int maxSeq = seqInfo.get("MAX_SEQ") != null ? ((Number) seqInfo.get("MAX_SEQ")).intValue() : 0;
        int orgCnt = seqInfo.get("ORG_CNT") != null ? ((Number) seqInfo.get("ORG_CNT")).intValue() : 0;
        int gCurrDeci = seqInfo.get("G_CURR_DECI") != null ? ((Number) seqInfo.get("G_CURR_DECI")).intValue() : 0;

        String gCurr = request.getGCurr();

        // 2. 세금 계산 대상 조회 (Select Candidates)
        List<Map<String, Object>> candidates = taxCalculationMapper.selectTaxCalcCandidates(params);

        for (Map<String, Object> row : candidates) {
            maxSeq++;

            BigDecimal occurAmt = (BigDecimal) row.get("OCCUR_AMT");
            BigDecimal frgnCurrAmt = (BigDecimal) row.get("FRGN_CURR_AMT");
            BigDecimal taxRate = (BigDecimal) row.get("TAX_RATE");
            String currUnit = (String) row.get("CURR_UNIT");
            int eCurrDeci = row.get("E_CURR_DECI") != null ? ((Number) row.get("E_CURR_DECI")).intValue() : 0;

            BigDecimal vTaxAmtFr;
            BigDecimal vTaxAmt;

            // 세액 계산 (Calculate Tax)
            if (currUnit != null && currUnit.equals(gCurr)) {
                vTaxAmtFr = null;
                vTaxAmt = occurAmt.multiply(taxRate).multiply(new BigDecimal("0.01"))
                        .setScale(gCurrDeci, java.math.RoundingMode.DOWN); // 절사
            } else {
                vTaxAmtFr = frgnCurrAmt.multiply(taxRate).multiply(new BigDecimal("0.01"))
                        .setScale(eCurrDeci, java.math.RoundingMode.HALF_UP); // 반올림
                vTaxAmt = occurAmt.multiply(taxRate).multiply(new BigDecimal("0.01"))
                        .setScale(gCurrDeci, java.math.RoundingMode.DOWN); // 절사
            }

            // 귀속 부서 결정 (Determine PSSN_DEPT)
            String pssnDept;
            if (orgCnt == 1) {
                pssnDept = (String) row.get("PSSN_DEPT_H");
            } else {
                // Legacy: f_get_vat_dept_org 로직 참조
                // 현재는 조회된 PSSN_DEPT를 사용
                pssnDept = (String) row.get("PSSN_DEPT");
            }

            params.put("pssnDept", pssnDept);
            String taxOrg = taxCalculationMapper.getOrgCode(params);

            row.put("vTaxOrg", taxOrg);
            row.put("vPssnDept", pssnDept);

            params.put("taxOrg", taxOrg);
            String orgName = taxCalculationMapper.getOrgName(params);
            params.put("taxType", row.get("TAX_TYPE"));
            String vatRemark = taxCalculationMapper.getVatRemark(params);

            Long invoiceLineId = taxCalculationMapper.getInvoiceLineId();
            String glDate = taxCalculationMapper.getGlDate(params);

            String taxAccCode;
            String rem;
            String nonDeduct = (String) row.get("NON_DEDUCT");

            if ("Y".equals(nonDeduct)) {
                taxAccCode = (String) row.get("REL_ACC_CDE");
                params.put("accCode", taxAccCode);
                String accName = taxCalculationMapper.getAccName(params);
                rem = accName + "_" + orgName + "_" + vatRemark;
            } else {
                taxAccCode = (String) row.get("TAX_ACC_CDE");
                rem = row.get("H_REM") + " AP TAX_" + orgName + "_" + vatRemark;
            }

            // ACPAYCTFD 입력 파라미터 준비 (Prepare Insert Params)
            Map<String, Object> insertParams = new HashMap<>(params);
            insertParams.put("seqPayCertf", maxSeq);
            insertParams.put("accCode", taxAccCode);
            insertParams.put("exRate", row.get("EX_RATE"));
            insertParams.put("frgnCurrAmt", vTaxAmtFr);
            insertParams.put("occurAmt", vTaxAmt);
            insertParams.put("rem", rem);
            insertParams.put("orgId", taxOrg);
            insertParams.put("glDate", glDate);
            insertParams.put("relAccCde", row.get("REL_ACC_CDE"));
            insertParams.put("taxType", row.get("TAX_TYPE"));
            insertParams.put("dvs", taxOrg); // v_tax_dvs = v_tax_org
            insertParams.put("pssnDept", pssnDept);
            insertParams.put("invoiceId", row.get("INVOICE_ID"));
            insertParams.put("invoiceLineId", invoiceLineId);
            insertParams.put("currency", row.get("CURR_UNIT"));
            insertParams.put("costCode", row.get("COST_CODE"));
            insertParams.put("entExpnYn", row.get("ENT_EXPN_YN"));
            insertParams.put("expEvd", row.get("EXP_EVD"));

            insertParams.put("accMgmtNbr1Type", row.get("ACC_MGMT_NBR1_TYPE"));
            insertParams.put("accMgmtNbr1", row.get("ACC_MGMT_NBR1"));
            insertParams.put("accMgmtNbr2Type", row.get("ACC_MGMT_NBR2_TYPE"));
            insertParams.put("accMgmtNbr2", row.get("ACC_MGMT_NBR2"));
            insertParams.put("accMgmtNbr3", row.get("ACC_MGMT_NBR3"));

            // 프로젝트 코드 확인 (Project check)
            String projectCode = null;
            if ("05".equals(row.get("ACC_MGMT_NBR1_TYPE"))) {
                projectCode = (String) row.get("ACC_MGMT_NBR1");
            }
            insertParams.put("projectCode", projectCode);

            taxCalculationMapper.insertAcpayctfd(insertParams);

            // ACVAT 입력 파라미터 준비 (Prepare Insert Params for ACVAT)
            Map<String, Object> vatParams = new HashMap<>(params);
            vatParams.put("seqPayCertf", maxSeq);
            vatParams.put("relAccCode", taxAccCode);
            vatParams.put("relAccSubCode", row.get("REL_ACC_CDE"));
            vatParams.put("relValue", row.get("OCCUR_AMT"));
            vatParams.put("vat", vTaxAmt);
            vatParams.put("billPssnDept", params.get("mkDept"));
            vatParams.put("custNo", row.get("CUS_CDE"));
            vatParams.put("coId", row.get("REGTNO"));
            vatParams.put("firmName", row.get("CUSTNAME"));
            vatParams.put("glDate", glDate);
            vatParams.put("taxType", row.get("TAX_TYPE"));
            vatParams.put("orgId", taxOrg);
            vatParams.put("elecYn", row.get("DEF_ELEC_YN"));
            vatParams.put("assetYn", row.get("ASSET_YN"));
            vatParams.put("invoiceId", row.get("INVOICE_ID"));
            vatParams.put("invoiceLineId", invoiceLineId);

            taxCalculationMapper.insertAcvat(vatParams);

            // OPT_NUM (계산 여부) 업데이트
            taxCalculationMapper.updateAcpayctfdStatus(insertParams); // Use same params map if keys match
        }

        // 3. 헤더 합계 갱신 (Update Header Totals)
        taxCalculationMapper.updateHeaderTotals(params);
    }
}
