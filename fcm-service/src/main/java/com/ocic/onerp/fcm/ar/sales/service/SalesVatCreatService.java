/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesVatCreatService.java (fcm-service)
 * 설명        : 매출부가세 생성 서비스
 *               - 매출부가세 CRUD (헤더/상세)
 *               - 부가세 생성 (P_ACCT_ACVAT_AR 프로시저 → Java 변환)
 *               - 수정세금계산서 생성 (P_ACCT_ACVAT_AR_AMEND 프로시저 → Java 변환)
 *               - 전자발행/취소 (P_ACCT_UNITAX_PKG 프로시저 → Java 변환)
 * 변경이력    :
 * - 2026.02.23 : (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ar.sales.dto.request.*;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import com.ocic.onerp.fcm.ar.sales.mapper.SalesVatCreatMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.*;

/**
 * 매출부가세 생성 서비스
 *
 * <p>매출부가세의 목록/상세 조회, 헤더/상세 저장, 부가세 생성,
 * 수정세금계산서 생성, 전자발행/취소 등 19개 메서드를 제공한다.</p>
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SalesVatCreatService {

    private final SalesVatCreatMapper salesVatCreatMapper;
    private final SecurityContextUtils securityContextUtils;
    private final com.ocic.onerp.fcm.ar.sales.client.TaxBillApiClient taxBillApiClient;

    // ==========================================================================
    // 1~7. 조회 메서드
    // ==========================================================================

    /**
     * 1. 매출부가세 목록 조회
     *
     * @param request 검색 조건 (officeId 필수)
     * @return 매출부가세 목록
     */
    @Transactional(readOnly = true)
    public List<SalesVatResponse> selectList(SalesVatSearchRequest request) {
        if (request == null || !StringUtils.hasText(request.getOfficeId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return salesVatCreatMapper.selectList(request);
    }

    /**
     * 2. 매출부가세 상세(품목) 조회
     *
     * @param request 검색 조건 (vatNumber 필수)
     * @return 매출부가세 상세 목록
     */
    @Transactional(readOnly = true)
    public List<SalesVatItemResponse> selectItemList(SalesVatDetailSearchRequest request) {
        if (request == null || !StringUtils.hasText(request.getVatNumber())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        return salesVatCreatMapper.selectItemList(request);
    }

    /**
     * 3. 기존 부가세 건수 조회
     *
     * @param request 검색 조건
     * @return 기존 부가세 건수
     */
    @Transactional(readOnly = true)
    public int selectVatCount(SalesVatCountRequest request) {
        return salesVatCreatMapper.selectVatCount(request);
    }

    /**
     * 4. 신규 대상 건수 조회
     *
     * @param request 검색 조건
     * @return 신규 대상 건수
     */
    @Transactional(readOnly = true)
    public int selectVatCount1(SalesVatCountRequest request) {
        return salesVatCreatMapper.selectVatCount1(request);
    }

    /**
     * 5. 마이너스 부가세 건수 조회
     *
     * @param request 검색 조건
     * @return 마이너스 건수
     */
    @Transactional(readOnly = true)
    public int selectMinusVatcount(SalesVatCountRequest request) {
        return salesVatCreatMapper.selectMinusVatcount(request);
    }

    /**
     * 6. 정(+) 부가세 건수 조회
     *
     * @param request 검색 조건
     * @return 정(+) 건수
     */
    @Transactional(readOnly = true)
    public int selectRelvaluecount(SalesVatCountRequest request) {
        return salesVatCreatMapper.selectRelvaluecount(request);
    }

    /**
     * 7. 부가세 생성 팝업 조회
     *
     * @param request 임시 데이터 조건
     * @return 팝업 조회 결과
     */
    @Transactional(readOnly = true)
    public List<SalesVatPopupResponse> selectPopupList(SalesVatTempRequest request) {
        return salesVatCreatMapper.selectPopupList(request);
    }

    // ==========================================================================
    // 8~9. 매출부가세 헤더/상세 저장
    // ==========================================================================

    /**
     * 8. 매출부가세 헤더 저장 (C/U/D)
     *
     * @param request 헤더 저장 요청 (rowStatus별 C:등록, U:수정, D:삭제)
     */
    @Transactional
    public void saveVat(SalesVatSaveRequest request) {
        if (request == null || request.getHeaders() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        String currentUser = getCurrentUser();
        for (SalesVatSaveRequest.SalesVatHeaderRequest header : request.getHeaders()) {
            if (header == null) continue;
            header.setProgramId("FCM-SERVICE");
            header.setTerminalId("LOCAL");
            switch (header.getRowStatus()) {
                case "C":
                    header.setCreatedBy(currentUser);
                    header.setLastUpdatedBy(currentUser);
                    salesVatCreatMapper.insertVat(header);
                    break;
                case "U":
                    header.setLastUpdatedBy(currentUser);
                    salesVatCreatMapper.updateVat(header);
                    break;
                case "D":
                    salesVatCreatMapper.deleteVat(header.getVatNumber());
                    break;
                default:
                    log.warn("알 수 없는 rowStatus: {}", header.getRowStatus());
                    break;
            }
        }
    }

    /**
     * 9. 매출부가세 상세(품목) 저장 (C/U/D)
     *
     * @param request 상세 저장 요청 (rowStatus별 C:등록, U:수정, D:삭제)
     */
    @Transactional
    public void saveVatItem(SalesVatItemSaveRequest request) {
        if (request == null || request.getItems() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        String currentUser = getCurrentUser();
        for (SalesVatItemSaveRequest.SalesVatItemRequest item : request.getItems()) {
            if (item == null) continue;
            item.setProgramId("FCM-SERVICE");
            item.setTerminalId("LOCAL");
            switch (item.getRowStatus()) {
                case "C":
                    item.setCreatedBy(currentUser);
                    item.setLastUpdatedBy(currentUser);
                    salesVatCreatMapper.insertVatItem(item);
                    break;
                case "U":
                    item.setLastUpdatedBy(currentUser);
                    salesVatCreatMapper.updateVatItem(item);
                    break;
                case "D":
                    salesVatCreatMapper.deleteVatItem(item.getVatNumber());
                    break;
                default:
                    log.warn("알 수 없는 rowStatus: {}", item.getRowStatus());
                    break;
            }
        }
    }

    // ==========================================================================
    // 10. 부가세 생성 (P_ACCT_ACVAT_AR 프로시저 → Java 변환) ★핵심★
    // ==========================================================================

    /**
     * 10. 매출부가세 생성
     *
     * <p>AS-IS 프로시저 P_ACCT_ACVAT_AR의 Java 변환.
     * SASLSMST_ACVAT_TEMP에서 대상을 읽고, ACVAT_AR 헤더 + ACVAT_AR_ITEM 상세를 생성한다.</p>
     *
     * <pre>
     * 처리 흐름:
     * 1. 대상 데이터 조회 (커서 대체)
     * 2. 세액종류(dtiType) 및 전자여부(elecYn) 조회
     * 3. Remark 생성 (통화별)
     * 4. 공급자(자사) 정보 조회
     * 5. 공급받는자(거래처) 정보 조회
     * 6. VAT Number 채번
     * 7. ACVAT_AR 헤더 INSERT
     * 8. ACVAT_AR_ITEM INSERT (유형별)
     * 9. 원본 SASLSMST에 VAT_NUMBER 업데이트
     * </pre>
     *
     * @param request 부가세 생성 요청
     */
    @Transactional
    public void createVat(SalesVatCreateRequest request) {
        if (request == null || !StringUtils.hasText(request.getOfficeId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = StringUtils.hasText(request.getUserId()) ? request.getUserId() : getCurrentUser();
        String programId = StringUtils.hasText(request.getProgramId()) ? request.getProgramId() : "FCM-SERVICE";
        String terminalId = StringUtils.hasText(request.getTerminalId()) ? request.getTerminalId() : "LOCAL";

        // 0. 기존 미확정 데이터 삭제 (AS-IS P_ACCT_ACVAT_AR 동일: confirm_yn='N' 인 자동생성 자료 정리)
        String createType = StringUtils.hasText(request.getCreateType()) ? request.getCreateType() : "S";
        // 0-1. SASLSMST VAT_NUMBER 초기화 (미확정 부가세와 연결된 매출자료)
        salesVatCreatMapper.clearSaslsmstVatNumberForUnconfirmed(request);
        // 0-2. S타입(거래처별 Invoice 선택)인 경우 TEMP 테이블도 VAT_NUMBER 초기화
        if ("S".equals(createType)) {
            salesVatCreatMapper.clearTempVatNumberForUnconfirmed(request);
        }
        // 0-3. 미확정 ACVAT_AR_ITEM 삭제
        salesVatCreatMapper.deleteUnconfirmedAcvatArItem(request);
        // 0-4. 미확정 ACVAT_AR 삭제
        salesVatCreatMapper.deleteUnconfirmedAcvatAr(request);

        // 1. 대상 데이터 조회 (커서 대체 - createType별 분기)
        List<Map<String, Object>> targetList;
        if ("C".equals(createType)) {
            // C타입: SASLSMST에서 직접 조회 (거래처별 그룹)
            targetList = salesVatCreatMapper.selectSaslsmstTargetListByCust(request);
        } else if ("I".equals(createType)) {
            // I타입: SASLSMST에서 직접 조회 (Invoice별)
            targetList = salesVatCreatMapper.selectSaslsmstTargetListByInvoice(request);
        } else {
            // S타입: TEMP 테이블에서 조회 (거래처별 그룹)
            targetList = salesVatCreatMapper.selectTempTargetList(request);
        }
        if (targetList == null || targetList.isEmpty()) {
            return;
        }

        for (Map<String, Object> row : targetList) {
            String vatCode = (String) row.get("VAT_CODE");
            String billCustno = (String) row.get("BILL_CUSTNO");
            String disposalOrgId = (String) row.get("DISPOSAL_ORG_ID");
            String curr = (String) row.get("CURR");
            String slsMstId = (String) row.get("SLS_MST_ID");
            BigDecimal revenueAmtKr = toBigDecimal(row.get("REVENUE_AMT_KR"));
            BigDecimal vatAmtKr = toBigDecimal(row.get("VAT_AMT_KR"));
            BigDecimal revenueAmt = toBigDecimal(row.get("REVENUE_AMT"));
            BigDecimal vatAmt = toBigDecimal(row.get("VAT_AMT"));
            BigDecimal exRateVal = toBigDecimal(row.get("EX_RATE"));
            String channel = (String) row.get("CHANNEL");
            String taxDemandVal = (String) row.get("TAX_DEMAND");
            String description = (String) row.get("DESCRIPTION");

            // 2. 세액종류(dtiType) 및 전자여부(elecYn) 조회
            Map<String, Object> taxCodeParams = new HashMap<>();
            taxCodeParams.put("officeId", request.getOfficeId());
            taxCodeParams.put("vatCode", vatCode);
            Map<String, Object> taxCodeInfo = salesVatCreatMapper.selectTaxCodeInfo(taxCodeParams);
            String dtiType = taxCodeInfo != null ? (String) taxCodeInfo.get("dtiType") : "0101";
            String elecYn = taxCodeInfo != null ? (String) taxCodeInfo.get("elecYn") : "N";

            // 3. Remark 생성 (통화별)
            String remark1 = buildRemark(curr, description, revenueAmt, vatAmt, exRateVal);

            // 4. sls_mst_id 설정 (Invoice별 생성인 경우에만)
            String masterSlsMstId = "I".equals(request.getCreateType()) ? slsMstId : null;

            // 5. 공급자(자사) 정보 조회
            Map<String, Object> supplierParams = new HashMap<>();
            supplierParams.put("officeId", request.getOfficeId());
            supplierParams.put("orgId", disposalOrgId);
            supplierParams.put("userId", userId);
            Map<String, Object> supplierInfo = salesVatCreatMapper.selectSupplierInfo(supplierParams);

            // 6. 공급받는자(거래처) 정보 조회
            Map<String, Object> buyerInfo = null;
            if (StringUtils.hasText(billCustno)) {
                Map<String, Object> buyerParams = new HashMap<>();
                buyerParams.put("officeId", request.getOfficeId());
                buyerParams.put("custno", billCustno);
                buyerInfo = salesVatCreatMapper.selectBuyerInfo(buyerParams);
            }

            // 7. VAT Number 채번
            BigDecimal newVatNumber = salesVatCreatMapper.selectNextVatNumber();

            // 8. ACVAT_AR 헤더 INSERT
            Map<String, Object> insertParams = new HashMap<>();
            insertParams.put("vatNumber", newVatNumber);
            insertParams.put("officeId", request.getOfficeId());
            insertParams.put("orgId", disposalOrgId);
            insertParams.put("supbuyType", "AR");
            insertParams.put("confirmYn", "Y"); // AS-IS: 2016.08.11 shback - 부가세 생성시 확정 처리
            insertParams.put("elecYn", elecYn);
            insertParams.put("autoYn", "N");
            insertParams.put("aspCorp", null);
            insertParams.put("approveId", null);
            insertParams.put("direction", request.getReverseYn());
            insertParams.put("dtiWdate", request.getSaleDate());
            insertParams.put("dtiType", dtiType);
            insertParams.put("custno", billCustno);
            insertParams.put("vatCode", vatCode);
            insertParams.put("cashAmt", null);
            insertParams.put("checkAmt", null);
            insertParams.put("noteAmt", null);
            insertParams.put("receivableAmt",
                    revenueAmtKr != null && vatAmtKr != null ? revenueAmtKr.add(vatAmtKr) : BigDecimal.ZERO);
            insertParams.put("supAmt", revenueAmtKr);
            insertParams.put("taxAmt", vatAmtKr);
            insertParams.put("currency", curr);
            insertParams.put("exRate", exRateVal);
            insertParams.put("amendYn", "N");
            insertParams.put("amendCode", null);
            insertParams.put("remark1", remark1);
            insertParams.put("remark2", null);
            insertParams.put("remark3", null);
            insertParams.put("remark4", null);
            insertParams.put("taxDemand", taxDemandVal);
            insertParams.put("inputType", "A");
            insertParams.put("batchId", null);
            insertParams.put("channel", channel);
            insertParams.put("slsMstId", masterSlsMstId);
            insertParams.put("unitPriceYn", "Y");
            // 공급자(자사) 정보
            if (supplierInfo != null) {
                insertParams.put("supBizplaceCode", supplierInfo.get("supBizplaceCode"));
                insertParams.put("supComRegno", supplierInfo.get("supComRegno"));
                insertParams.put("supRepName", supplierInfo.get("supRepName"));
                insertParams.put("supComName", supplierInfo.get("supComName"));
                insertParams.put("supComType", supplierInfo.get("supComType"));
                insertParams.put("supComClassify", supplierInfo.get("supComClassify"));
                insertParams.put("supComAddr", supplierInfo.get("supComAddr"));
                insertParams.put("supDeptName", supplierInfo.get("supDeptName"));
                insertParams.put("supEmpName", supplierInfo.get("supEmpName"));
                insertParams.put("supTelNum", supplierInfo.get("supTelNum"));
                insertParams.put("supEmail", supplierInfo.get("supEmail"));
                insertParams.put("supComRegnoNo", supplierInfo.get("supComRegnoNo"));
            }
            // 공급받는자(거래처) 정보
            if (buyerInfo != null) {
                insertParams.put("byrBizplaceCode", buyerInfo.get("byrBizplaceCode"));
                insertParams.put("byrComRegno", buyerInfo.get("byrComRegno"));
                insertParams.put("byrRepName", buyerInfo.get("byrRepName"));
                insertParams.put("byrComName", buyerInfo.get("byrComName"));
                insertParams.put("byrComType", buyerInfo.get("byrComType"));
                insertParams.put("byrComClassify", buyerInfo.get("byrComClassify"));
                insertParams.put("byrComAddr", buyerInfo.get("byrComAddr"));
                insertParams.put("byrDeptName", buyerInfo.get("byrDeptName"));
                insertParams.put("byrEmpName", buyerInfo.get("byrEmpName"));
                insertParams.put("byrTelNum", buyerInfo.get("byrTelNum"));
                insertParams.put("byrEmail", buyerInfo.get("byrEmail"));
            }
            insertParams.put("createdBy", userId);
            insertParams.put("lastUpdatedBy", userId);
            insertParams.put("programId", programId);
            insertParams.put("terminalId", terminalId);
            salesVatCreatMapper.insertAcvatAr(insertParams);

            // 9. ACVAT_AR_ITEM INSERT (유형별)
            Map<String, Object> itemParams = new HashMap<>();
            itemParams.put("vatNumber", newVatNumber);
            itemParams.put("officeId", request.getOfficeId());
            itemParams.put("slsMstId", slsMstId);
            itemParams.put("billCustno", billCustno);
            itemParams.put("vatCode", vatCode);
            itemParams.put("currency", curr);
            itemParams.put("taxDemand", taxDemandVal);
            itemParams.put("disposalOrgId", disposalOrgId);
            itemParams.put("userId", userId);
            itemParams.put("createdBy", userId);
            itemParams.put("programId", programId);
            itemParams.put("terminalId", terminalId);
            itemParams.put("saleDate", request.getSaleDate()); // AS-IS: p_sale_date (세금계산서일자)
            itemParams.put("frDate", request.getFrDate());
            itemParams.put("toDate", request.getToDate());
            itemParams.put("deptCode", request.getDeptCode());
            itemParams.put("salesPerson", nullSafe(request.getSalesPerson(), "%"));
            itemParams.put("ordType", nullSafe(request.getOrdType(), "%"));
            itemParams.put("transType", nullSafe(request.getTransType(), "%"));
            if ("I".equals(createType)) {
                // I타입: Invoice별 (SASLSMST에서 직접)
                salesVatCreatMapper.insertAcvatArItemByInvoice(itemParams);
            } else if ("C".equals(createType)) {
                // C타입: 거래처별 (SASLSMST에서 직접)
                salesVatCreatMapper.insertAcvatArItemByCustFromSaslsmst(itemParams);
            } else {
                // S타입: 거래처별 (TEMP에서)
                itemParams.put("custno", billCustno);
                salesVatCreatMapper.insertAcvatArItemByCust(itemParams);
            }

            // 10. 원본 SASLSMST에 VAT_NUMBER 업데이트 (유형별)
            Map<String, Object> updateParams = new HashMap<>();
            updateParams.put("newVatNumber", newVatNumber);
            updateParams.put("officeId", request.getOfficeId());
            updateParams.put("slsMstId", slsMstId);
            updateParams.put("billCustno", billCustno);
            updateParams.put("vatCode", vatCode);
            updateParams.put("currency", curr);
            updateParams.put("taxDemand", taxDemandVal);
            updateParams.put("disposalOrgId", disposalOrgId);
            updateParams.put("userId", userId);
            updateParams.put("frDate", request.getFrDate());
            updateParams.put("toDate", request.getToDate());
            updateParams.put("deptCode", request.getDeptCode());
            updateParams.put("salesPerson", nullSafe(request.getSalesPerson(), "%"));
            updateParams.put("ordType", nullSafe(request.getOrdType(), "%"));
            updateParams.put("transType", nullSafe(request.getTransType(), "%"));
            if ("I".equals(createType)) {
                // I타입: SLS_MST_ID 기준
                salesVatCreatMapper.updateSaslsmstVatNumber(updateParams);
            } else if ("C".equals(createType)) {
                // C타입: 거래처 조건 기준
                salesVatCreatMapper.updateSaslsmstVatNumberByCust(updateParams);
            } else {
                // S타입: TEMP 기반
                salesVatCreatMapper.updateSaslsmstVatNumberByTemp(updateParams);
            }
        }
    }

    // ==========================================================================
    // 11~12. 임시 데이터 관리
    // ==========================================================================

    /**
     * 11. 임시 데이터 삭제
     *
     * @param request 삭제 대상 조건
     */
    @Transactional
    public void deleteVatTemp(SalesVatTempRequest request) {
        salesVatCreatMapper.deleteVatTemp(request);
    }

    /**
     * 12. 임시 데이터 생성 (PL/SQL → Java)
     *
     * <p>기존 사용자 데이터 삭제 후 SASLSMST → TEMP INSERT SELECT</p>
     *
     * @param request 임시 데이터 생성 조건
     */
    @Transactional
    public void insertVatTemp(SalesVatTempRequest request) {
        if (request == null || !StringUtils.hasText(request.getUserId())) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        // 1. 기존 사용자 데이터 삭제
        salesVatCreatMapper.deleteVatTempByUser(request.getUserId());
        // 2. SASLSMST → TEMP INSERT SELECT
        salesVatCreatMapper.insertVatTempFromSaslsmst(request);
    }

    // ==========================================================================
    // 13. 부가세 삭제 (PL/SQL → Java)
    // ==========================================================================

    /**
     * 13. 매출부가세 삭제
     *
     * <p>FK 관계를 고려하여 순서대로 삭제:
     * 1) SASLSMST VAT_NUMBER NULL
     * 2) ACVAT_AR_ITEM 삭제
     * 3) ACVAT_AR 삭제</p>
     *
     * @param vatNumber 삭제 대상 부가세번호
     */
    @Transactional
    public void deleteAcvat(String vatNumber) {
        if (!StringUtils.hasText(vatNumber)) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }
        // 순서 중요: FK 관계
        // 1. SASLSMST VAT_NUMBER NULL
        salesVatCreatMapper.updateSaslsmstClearVatNumber(vatNumber);
        // 2. ACVAT_AR_ITEM 삭제
        salesVatCreatMapper.deleteAcvatArItem(vatNumber);
        // 3. ACVAT_AR 삭제
        salesVatCreatMapper.deleteAcvatAr(vatNumber);
    }

    // ==========================================================================
    // 14. 수정세금계산서 생성 (P_ACCT_ACVAT_AR_AMEND → Java 변환)
    // ==========================================================================

    /**
     * 14. 수정세금계산서 생성
     *
     * <p>AS-IS 프로시저 P_ACCT_ACVAT_AR_AMEND의 Java 변환.
     * 원본 ACVAT_AR 기준으로 수정세금계산서 헤더/상세를 생성하고,
     * adjustType에 따라 금액을 부(-)/ 정(+) 처리한다.</p>
     *
     * <pre>
     * 처리 흐름:
     * 1. 대상 조회 (batch_id 기준)
     * 2. 국세청 승인번호 조회
     * 3. 신규 VAT Number 채번
     * 4. Master INSERT (adjustValue 적용)
     * 5. Detail INSERT (adjustValue 적용)
     * 6. SASLSMST 업데이트
     * </pre>
     *
     * @param request 수정세금계산서 생성 요청
     */
    @Transactional
    public void createAmendVat(SalesVatAmendRequest request) {
        if (request == null || request.getBatchId() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        String userId = StringUtils.hasText(request.getUserId()) ? request.getUserId() : getCurrentUser();
        int adjustValue = "-".equals(request.getAdjustType()) ? -1 : 1;

        // 1. 대상 조회 (batch_id 기준)
        List<Map<String, Object>> targetList = salesVatCreatMapper.selectAcvatArByBatchId(request.getBatchId());
        if (targetList == null || targetList.isEmpty()) {
            return;
        }

        for (Map<String, Object> row : targetList) {
            BigDecimal origVatNumber = toBigDecimal(row.get("VAT_NUMBER"));

            // 2. 국세청 승인번호 조회
            String approveId = (String) row.get("APPROVE_ID");
            String issueId = null;
            if (StringUtils.hasText(approveId)) {
                issueId = salesVatCreatMapper.selectIssueId(approveId);
            }

            // 3. 신규 VAT Number 채번
            BigDecimal newVatNumber = salesVatCreatMapper.selectNextVatNumber();

            // 4. Master INSERT (adjustValue 적용) - 수정세금계산서 전용 INSERT 사용
            Map<String, Object> insertParams = buildAmendInsertParams(row, newVatNumber, adjustValue, issueId, request, userId);
            salesVatCreatMapper.insertAcvatArAmend(insertParams);

            // 5. Detail INSERT (adjustValue 적용) - 원본 아이템 복사
            List<Map<String, Object>> itemList = salesVatCreatMapper.selectAcvatArItemList(origVatNumber);
            if (itemList != null) {
                int lineNum = 1;
                for (Map<String, Object> item : itemList) {
                    Map<String, Object> itemInsertParams = buildAmendItemInsertParams(item, newVatNumber, adjustValue, lineNum, userId, request);
                    salesVatCreatMapper.insertAcvatArItemDirect(itemInsertParams);
                    lineNum++;
                }
            }

            // 6. SASLSMST 업데이트
            if ("-".equals(request.getAdjustType())) {
                // 부(-): rel_value = vat_number, vat_number = null
                Map<String, Object> updateParams = new HashMap<>();
                updateParams.put("vatNumber", origVatNumber);
                salesVatCreatMapper.updateSaslsmstRelValue(updateParams);
            } else {
                // 정(+): vat_number = new, where rel_value = orig
                Map<String, Object> updateParams = new HashMap<>();
                updateParams.put("newVatNumber", newVatNumber);
                updateParams.put("vatNumber", origVatNumber);
                salesVatCreatMapper.updateSaslsmstVatNumberByRelValue(updateParams);
            }
        }
    }

    // ==========================================================================
    // 15~16. 전자발행 (P_ACCT_UNITAX_PKG → Java 변환)
    // ==========================================================================

    /**
     * 15. 전자발행 - 명세서 포함 (DTI_ARISSUE_DTI)
     *
     * @param request 전자발행 요청
     * @return 처리 결과
     */
    @Transactional
    public SalesVatProcedureResponse issueDtiWithDetail(SalesVatDtiRequest request) {
        return issueDtiInternal(request, true);
    }

    /**
     * 16. 전자발행 - 명세서 미포함 (DTI_ARISSUE_DTT)
     *
     * @param request 전자발행 요청
     * @return 처리 결과
     */
    @Transactional
    public SalesVatProcedureResponse issueDtiWithoutDetail(SalesVatDtiRequest request) {
        return issueDtiInternal(request, false);
    }

    /**
     * 전자발행 공통 내부 메서드
     *
     * <p>AS-IS 프로시저 P_ACCT_UNITAX_PKG의 DTI_ARISSUE_DTI / DTI_ARISSUE_DTT Java 변환.
     * CBOTAX 기존 데이터 삭제 후 HEAD/ITEM/STAT를 생성하고,
     * ACVAT_AR의 전자발행 상태를 업데이트한다.</p>
     *
     * @param request    전자발행 요청
     * @param withDetail 명세서 포함 여부
     * @return 처리 결과 (S:성공, F:실패)
     */
    private SalesVatProcedureResponse issueDtiInternal(SalesVatDtiRequest request, boolean withDetail) {
        try {
            BigDecimal batchId = request.getBatchId();
            String userId = StringUtils.hasText(request.getUserId()) ? request.getUserId() : getCurrentUser();

            // 1. 기존 CBOTAX 데이터 삭제 (순서: STAT → ITEM → HEAD)
            salesVatCreatMapper.deleteCbotaxArStat(batchId);
            salesVatCreatMapper.deleteCbotaxArItem(batchId);
            salesVatCreatMapper.deleteCbotaxArHead(batchId);

            // 2. ACVAT_AR 조회 (batch_id 기준)
            List<Map<String, Object>> vatList = salesVatCreatMapper.selectAcvatArByBatchId(batchId);
            if (vatList == null || vatList.isEmpty()) {
                return SalesVatProcedureResponse.fail("대상 데이터가 없습니다.");
            }

            for (Map<String, Object> vatRow : vatList) {
                String officeId = (String) vatRow.get("OFFICE_ID");
                String custno = (String) vatRow.get("CUSTNO");
                BigDecimal vatNumber = toBigDecimal(vatRow.get("VAT_NUMBER"));
                String dtiWdate = (String) vatRow.get("DTI_WDATE");
                String vatCode = (String) vatRow.get("VAT_CODE");
                String dtiType = (String) vatRow.get("DTI_TYPE");
                String amendYn = (String) vatRow.get("AMEND_YN");

                // a. 거래처 정보 조회
                Map<String, Object> custParams = new HashMap<>();
                custParams.put("officeId", officeId);
                custParams.put("custno", custno);
                Map<String, Object> custInfo = salesVatCreatMapper.selectCustomerForDti(custParams);

                // AS-IS: NO_DATA_FOUND → o_result := 'F', return
                if (custInfo == null) {
                    return SalesVatProcedureResponse.fail(
                            "There is no information of the customer -> CUSTNO : " + custno);
                }

                // b. 수정세금계산서 dti_type 변경
                if ("Y".equals(amendYn)) {
                    dtiType = getAmendDtiType(vatCode, dtiType);
                }

                // c. INV_SEQ = APPROVE_ID (AS-IS 2024.11.14 변경: conversationId 대신 approve_id 사용)
                //    APPROVE_ID가 없으면 ACVAT_CONVERSATION_ID_S.NEXTVAL로 fallback (AS-IS 원래 방식)
                String approveId = nullSafe(vatRow.get("APPROVE_ID"));
                if (approveId.isEmpty()) {
                    BigDecimal convId = salesVatCreatMapper.selectNextConversationId();
                    approveId = String.valueOf(convId);
                }

                // d. ZDTV3T_AR_HEAD INSERT
                Map<String, Object> headParams = buildCbotaxHeadParams(vatRow, custInfo, approveId, dtiType, withDetail, userId);
                headParams.put("interfaceNo", batchId); // AS-IS: INTERFACE_NO = p_batch_id
                salesVatCreatMapper.insertCbotaxArHead(headParams);

                // e. ZDTV3T_AR_ITEM INSERT (DTI/DTT 분기)
                if (withDetail) {
                    // DTT: 최대 4품목 표기 (AS-IS: P_ACCT_UNITAX_PKG.DTI_ARISSUE_DTT)
                    insertCbotaxDttItems(vatRow, vatNumber, officeId, approveId);
                } else {
                    // DTI: 대표 1품목만 표기 (AS-IS: P_ACCT_UNITAX_PKG.DTI_ARISSUE_DTI)
                    Map<String, Object> itemAgg = salesVatCreatMapper.selectAcvatArItemAgg(vatNumber);
                    if (itemAgg != null) {
                        Map<String, Object> cbotaxItemParams = buildCbotaxItemParams(vatRow, itemAgg, approveId);
                        salesVatCreatMapper.insertCbotaxArItem(cbotaxItemParams);
                    }
                }

                // f. ZDTV3T_AR_STAT INSERT
                Map<String, Object> statParams = new HashMap<>();
                statParams.put("bukrs", vatRow.get("OFFICE_ID"));
                statParams.put("bupla", vatRow.get("ORG_ID"));
                statParams.put("issueDate", vatRow.get("DTI_WDATE"));
                statParams.put("invSeq", approveId);
                statParams.put("userId", userId);
                salesVatCreatMapper.insertCbotaxArStat(statParams);

                // g. ACVAT_AR UPDATE (전자발행 상태)
                // AS-IS: remark1 = decode(attribute1, null, remark1, attribute1||' '||remark1)
                String attribute1 = (String) vatRow.get("ATTRIBUTE1");
                String origRemark1 = (String) vatRow.get("REMARK1");
                String updatedRemark1;
                if (attribute1 != null && !attribute1.isEmpty()) {
                    updatedRemark1 = attribute1 + " " + (origRemark1 != null ? origRemark1 : "");
                } else {
                    updatedRemark1 = origRemark1;
                }
                Map<String, Object> updateParams = new HashMap<>();
                updateParams.put("vatNumber", vatNumber);
                updateParams.put("dtiType", dtiType);
                updateParams.put("remark1", updatedRemark1);
                updateParams.put("approveId", approveId);
                updateParams.put("userId", userId);
                salesVatCreatMapper.updateAcvatArForDti(updateParams);

                // h. CAR_VAT_EMAIL_T UPSERT (거래처 이메일)
                // AS-IS: r_acvat.byr_email IS NOT NULL일 때 r_acvat.byr_email 저장
                String byrEmail = (String) vatRow.get("BYR_EMAIL");
                if (StringUtils.hasText(byrEmail)) {
                    Map<String, Object> emailParams = new HashMap<>();
                    emailParams.put("custno", custno);
                    emailParams.put("byrEmail", byrEmail);
                    emailParams.put("userId", userId);
                    salesVatCreatMapper.upsertCarVatEmail(emailParams);
                }
            }

            return SalesVatProcedureResponse.success();
        } catch (Exception e) {
            log.error("전자발행 처리 중 오류 발생: {}", e.getMessage(), e);
            return SalesVatProcedureResponse.fail(e.getMessage());
        }
    }

    // ==========================================================================
    // 17. 전자발행 취소 (PL/SQL → Java 변환)
    // ==========================================================================

    /**
     * 17. 전자발행 취소
     *
     * <p>CBOTAX 데이터를 삭제하고 HEAD STATUS를 '1121'(발행취소 성공)로 업데이트한다.</p>
     *
     * @param request 전자발행 취소 요청
     * @return 처리 결과 (S:성공, F:실패)
     */
    @Transactional
    public SalesVatProcedureResponse cancelDti(SalesVatDtiRequest request) {
        try {
            BigDecimal batchId = request.getBatchId();
            String userId = StringUtils.hasText(request.getUserId()) ? request.getUserId() : getCurrentUser();
            // AS-IS: DTI_STATUS_CHANGE → ZDTV3T_AR_HEAD의 INTERFACE_NO, AEUSN, AEDAT만 업데이트 (DELETE 없음)
            Map<String, Object> params = new HashMap<>();
            params.put("batchId", batchId);
            params.put("userId", userId);
            salesVatCreatMapper.updateCbotaxArHeadStatus(params);
            return SalesVatProcedureResponse.success();
        } catch (Exception e) {
            log.error("전자발행 취소 중 오류 발생: {}", e.getMessage(), e);
            return SalesVatProcedureResponse.fail(e.getMessage());
        }
    }

    // ==========================================================================
    // 18. 거래처 이메일 업데이트 (PL/SQL → Java 변환)
    // ==========================================================================

    /**
     * 18. 거래처 이메일 업데이트
     *
     * <p>기존 이메일이 없는 경우에만 업데이트한다.</p>
     *
     * @param custno   거래처코드
     * @param byrEmail 이메일 주소
     */
    @Transactional
    public void updateCustomerEmail(String custno, String byrEmail) {
        if (!StringUtils.hasText(custno) || !StringUtils.hasText(byrEmail)) {
            return;
        }
        // 기존 이메일이 없는 경우에만 업데이트
        String existingEmail = salesVatCreatMapper.selectCustomerEmail(custno);
        if (!StringUtils.hasText(existingEmail)) {
            Map<String, Object> params = new HashMap<>();
            params.put("custno", custno);
            params.put("email", byrEmail);
            salesVatCreatMapper.updateCustomerEmail(params);
        }
    }

    // ==========================================================================
    // 19. 전자발행 상태 업데이트
    // ==========================================================================

    /**
     * 19. 전자발행 상태(ATTRIBUTE10, AUTO_YN) 업데이트
     *
     * @param vatNumber   부가세번호
     * @param attribute10 전자발행 상태값
     * @param autoYn      자동발행여부
     */
    @Transactional
    public void updateAttribute(String vatNumber, String attribute10, String autoYn) {
        Map<String, Object> params = new HashMap<>();
        params.put("vatNumber", vatNumber);
        params.put("attribute10", attribute10);
        params.put("autoYn", autoYn);
        salesVatCreatMapper.updateAttribute(params);
    }

    // ==========================================================================
    // 20. Taxbill365 전자세금계산서 발행 (TAX_C001)
    // ==========================================================================

    /**
     * 20. Taxbill365 전자세금계산서 발행
     *
     * <p>프론트엔드에서 전달받은 vatNumber 목록을 기반으로
     * ACVAT_AR 데이터를 조회하여 Taxbill365 TAX_C001 API 요청을 구성하고,
     * 발행 결과(STAT_CODE, ISSU_ID)를 DB에 반영한다.</p>
     *
     * @param officeId 회사ID
     * @param batchId  배치ID (timestamp 15자리)
     * @param headers  발행 대상 목록 (vatNumber 포함)
     * @return Taxbill365 응답 결과 (STAT_CODE, ISSU_ID)
     */
    @Transactional
    @SuppressWarnings("unchecked")
    public Map<String, Object> issueTaxBill(String officeId, String batchId, String dttYn,
                                             List<Map<String, Object>> headers) {
        if (headers == null || headers.isEmpty()) {
            throw new OnerpBizException("발행 대상이 없습니다.");
        }

        // 1. 사업자등록번호 조회 (PF_OFFICE.CORP_NO) - 하이픈 제거하여 10자리로 변환
        String corpNo = salesVatCreatMapper.selectCorpNo(officeId);
        if (!StringUtils.hasText(corpNo)) {
            throw new OnerpBizException("사업자등록번호가 등록되지 않았습니다.");
        }
        corpNo = corpNo.replaceAll("[^0-9]", "");

        // 2. vatNumber 목록 추출
        List<String> vatNumbers = new ArrayList<>();
        for (Map<String, Object> header : headers) {
            vatNumbers.add(String.valueOf(header.get("vatNumber")));
        }

        // 3. 이전 발행 실패 시 잔여 CBOTAX 정리 (데이터 교착 방지)
        //    이전 batchId로 남아있는 CBOTAX 데이터를 삭제하고, ACVAT_AR 상태 초기화
        //    (재시도 시 "중복된 세금계산서" 에러 방지)
        BigDecimal batchIdBd = new BigDecimal(batchId);
        for (String vatNumber : vatNumbers) {
            // 이전 batchId가 있는 경우 해당 CBOTAX 삭제
            List<Map<String, Object>> existingAr = salesVatCreatMapper.selectAcvatArByVatNumbers(List.of(vatNumber));
            if (!existingAr.isEmpty()) {
                Map<String, Object> existing = existingAr.get(0);
                Object oldBatchId = existing.get("batchId");
                if (oldBatchId != null && StringUtils.hasText(String.valueOf(oldBatchId))) {
                    BigDecimal oldBatchIdBd = new BigDecimal(String.valueOf(oldBatchId));
                    salesVatCreatMapper.deleteCbotaxArStat(oldBatchIdBd);
                    salesVatCreatMapper.deleteCbotaxArItem(oldBatchIdBd);
                    salesVatCreatMapper.deleteCbotaxArHead(oldBatchIdBd);
                    log.info("이전 CBOTAX 잔여 데이터 삭제: vatNumber={}, oldBatchId={}", vatNumber, oldBatchId);
                }
            }
        }

        // 4. ACVAT_AR에 새 BATCH_ID 설정 (issueDtiInternal이 BATCH_ID로 조회하므로 먼저 설정)
        for (String vatNumber : vatNumbers) {
            Map<String, Object> batchParams = new HashMap<>();
            batchParams.put("vatNumber", vatNumber);
            batchParams.put("batchId", batchId);
            batchParams.put("attribute10", "");
            salesVatCreatMapper.updateVatForTaxBill(batchParams);
        }

        // 5. CBOTAX 데이터 삽입 + ACVAT_AR 전자발행 상태 업데이트
        //    AS-IS: P_ACCT_UNITAX_PKG.DTI_ARISSUE_DTI/DTT → CBOTAX HEAD/ITEM/STAT INSERT
        boolean withDetail = "Y".equals(dttYn);
        SalesVatDtiRequest dtiRequest = new SalesVatDtiRequest();
        dtiRequest.setBatchId(batchIdBd);
        dtiRequest.setDttYn(dttYn);
        dtiRequest.setUserId(getCurrentUser());
        SalesVatProcedureResponse dtiResult = issueDtiInternal(dtiRequest, withDetail);

        if (!"S".equals(dtiResult.getResult())) {
            return Map.of("error", dtiResult.getErrBuff() != null ? dtiResult.getErrBuff() : "CBOTAX 데이터 생성 실패");
        }

        // 6. ACVAT_AR 데이터로 Taxbill365 TAX_C001 API 호출 (전자세금계산서 발행)
        //    AS-IS: 프론트엔드 그리드(ACVAT_AR 데이터)에서 직접 TAX_C001 요청 구성
        //    TO-BE: 백엔드에서 ACVAT_AR 직접 조회 → TAX_C001 요청 구성 (CBOTAX 경유 안 함)
        log.info("Taxbill365 전자발행 - officeId={}, corpNo=[{}], vatNumbers={}", officeId, corpNo, vatNumbers);
        List<Map<String, Object>> resultRecords = new ArrayList<>();
        List<String> errorMessages = new ArrayList<>();
        boolean anySuccess = false;

        // ACVAT_AR 조회 (AS-IS 그리드 데이터 = ACVAT_AR + ACVAT_AR_ITEM 집계)
        List<Map<String, Object>> acvatArList = salesVatCreatMapper.selectAcvatArByVatNumbers(vatNumbers);

        for (Map<String, Object> ar : acvatArList) {
            String vatNumber = String.valueOf(ar.get("vatNumber"));
            // ISSU_SEQNO = VAT_NUMBER (AS-IS: dlt_detail.getCellData(i, "VAT_NUMBER").toString())
            String issuSeqno = vatNumber;

            // 이미 발행된 건 스킵 (AS-IS: ATTRIBUTE10 != "09")
            // → issueDtiInternal 이후이므로 여기서는 별도 체크 불필요

            try {
                // UNIT_PRICE 처리 (AS-IS: UNIT_PRICE_YN == "N"이면 빈값)
                String unitPriceYn = nullSafe(ar.get("unitPriceYn"));
                String unitPrice = "N".equals(unitPriceYn) ? "" : String.valueOf(ar.getOrDefault("unitPrice", ""));

                // TAX_DETAIL_REC 구성 (AS-IS: 1건, 그리드 행 레벨 금액 사용)
                Map<String, Object> dtl = new LinkedHashMap<>();
                dtl.put("SEQ_NO", String.valueOf(ar.getOrDefault("seq", "1")));
                dtl.put("BUY_DATE", nullSafe(ar.get("mdDate")));
                dtl.put("ITEM_CODE", "");
                dtl.put("ITEM_NM", nullSafe(ar.get("matName")));
                dtl.put("ITEM_INFM", "");
                dtl.put("ITEM_DESP", "");
                dtl.put("ITEM_QUNT", String.valueOf(ar.getOrDefault("itemQty", "")));
                dtl.put("UNIT_PRCE", unitPrice);
                dtl.put("ITEM_AMT", String.valueOf(ar.getOrDefault("supAmt", "0")));
                dtl.put("ITEM_TAX", String.valueOf(ar.getOrDefault("taxAmt", "0")));

                // TAX_MSTR_REQ_REC 구성 (AS-IS 프론트엔드 vatApprove 함수와 1:1 매핑)
                Map<String, Object> mstrRec = new LinkedHashMap<>();
                mstrRec.put("ISSU_SEQNO", issuSeqno);
                mstrRec.put("SELR_MGR_ID1", "");                  // 권번호
                mstrRec.put("SELR_MGR_ID2", "");                  // 호번호
                mstrRec.put("SELR_MGR_ID3", "");                  // 일련번호
                mstrRec.put("REGS_DATE", nullSafe(ar.get("dtiWdate"))); // 작성일자 (AS-IS: saleDate.getValue())
                mstrRec.put("TAX_TYPE", nullSafe(ar.get("dtiType")));   // 세금계산서종류
                mstrRec.put("POPS_CODE", nullSafe(ar.get("taxDemand"))); // 영수/청구 구분
                mstrRec.put("MODY_CODE", nullSafe(ar.get("amendCode"))); // 수정코드
                mstrRec.put("BFO_ISSU_SEQNO", "");                // 수정전 발행일련번호
                mstrRec.put("BFO_ISSU_ID", "");                   // 수정전 국세청전송일련번호
                mstrRec.put("NOTE1", nullSafe(ar.get("remark1")));
                mstrRec.put("NOTE2", nullSafe(ar.get("remark2")));
                mstrRec.put("NOTE3", nullSafe(ar.get("remark3")));
                // ===== 공급자 정보 (AS-IS: SUP_COM_REGNO → SELR_CORP_NO) =====
                mstrRec.put("SELR_CORP_NO", nullSafe(ar.get("supComRegno")));
                mstrRec.put("SELR_CODE", "");                      // 종사업장번호
                mstrRec.put("SELR_CORP_NM", nullSafe(ar.get("supComName")));
                mstrRec.put("SELR_CEO", nullSafe(ar.get("supRepName")));
                mstrRec.put("SELR_ADDR", nullSafe(ar.get("supComAddr")));
                mstrRec.put("SELR_BUSS_CONS", nullSafe(ar.get("supComType")));
                mstrRec.put("SELR_BUSS_TYPE", nullSafe(ar.get("supComClassify")));
                mstrRec.put("SELR_CHRG_POST", nullSafe(ar.get("supDeptName")));
                mstrRec.put("SELR_CHRG_NM", nullSafe(ar.get("supEmpName")));
                mstrRec.put("SELR_CHRG_TEL", nullSafe(ar.get("supTelNum")));
                mstrRec.put("SELR_CHRG_EMAIL", nullSafe(ar.get("supEmail")));
                mstrRec.put("SELR_CHRG_MOBL", "");
                mstrRec.put("SELR_CHRG_FAX", "");
                // ===== 공급받는자 정보 (AS-IS: BYR_COM_REGNO → BUYR_CORP_NO) =====
                mstrRec.put("BUYR_GB", "01");                      // 사업자등록번호
                mstrRec.put("BUYR_CORP_NO", nullSafe(ar.get("byrComRegno")));
                mstrRec.put("BUYR_CODE", nullSafe(ar.get("byrBizplaceCode")));
                mstrRec.put("BUYR_CORP_NM", nullSafe(ar.get("byrComName")));
                mstrRec.put("BUYR_CEO", nullSafe(ar.get("byrRepName")));
                mstrRec.put("BUYR_ADDR", nullSafe(ar.get("byrComAddr")));
                mstrRec.put("BUYR_BUSS_CONS", nullSafe(ar.get("byrComType")));
                mstrRec.put("BUYR_BUSS_TYPE", nullSafe(ar.get("byrComClassify")));
                mstrRec.put("BUYR_CHRG_FAX", "");
                mstrRec.put("BUYR_CHRG_POST1", nullSafe(ar.get("byrDeptName")));
                mstrRec.put("BUYR_CHRG_NM1", nullSafe(ar.get("byrEmpName")));
                mstrRec.put("BUYR_CHRG_TEL1", nullSafe(ar.get("byrTelNum")));
                mstrRec.put("BUYR_CHRG_EMAIL1", nullSafe(ar.get("byrEmail")));
                mstrRec.put("BUYR_CHRG_MOBL1", "");
                mstrRec.put("BUYR_CHRG_POST2", "");
                mstrRec.put("BUYR_CHRG_NM2", "");
                mstrRec.put("BUYR_CHRG_TEL2", "");
                mstrRec.put("BUYR_CHRG_EMAIL2", "");
                mstrRec.put("BUYR_CHRG_MOBL2", "");
                // ===== 수탁사업자 정보 =====
                mstrRec.put("BROK_CORP_NO", "");
                mstrRec.put("BROK_CODE", "");
                mstrRec.put("BROK_CORP_NM", "");
                mstrRec.put("BROK_CEO", "");
                mstrRec.put("BROK_ADDR", "");
                mstrRec.put("BROK_BUSS_CONS", "");
                mstrRec.put("BROK_BUSS_TYPE", "");
                mstrRec.put("BROK_CHRG_POST", "");
                mstrRec.put("BROK_CHRG_NM", "");
                mstrRec.put("BROK_CHRG_TEL", "");
                mstrRec.put("BROK_CHRG_EMAIL", "");
                // ===== 결제정보 =====
                mstrRec.put("PYMT_TYPE1", "");
                mstrRec.put("PAMT_AMT1", "");
                mstrRec.put("PYMT_TYPE2", "");
                mstrRec.put("PAMT_AMT2", "");
                mstrRec.put("PYMT_TYPE3", "");
                mstrRec.put("PAMT_AMT3", "");
                mstrRec.put("PYMT_TYPE4", "");
                mstrRec.put("PAMT_AMT4", "");
                // ===== 금액 (AS-IS: SUP_AMT → CHRG_AMT, TAX_AMT → TAX_AMT, RECEIVABLE_AMT → TOTL_AMT) =====
                mstrRec.put("CHRG_AMT", String.valueOf(ar.getOrDefault("supAmt", "0")));
                mstrRec.put("TAX_AMT", String.valueOf(ar.getOrDefault("taxAmt", "0")));
                mstrRec.put("TOTL_AMT", String.valueOf(ar.getOrDefault("receivableAmt", "0")));
                // ===== 요청 정보 =====
                mstrRec.put("REQ_STAT_CODE", "01");               // 요청상태코드 (01:신규, 06:수정, 08:역발행)
                String direction = nullSafe(ar.get("direction"));
                mstrRec.put("RECP_CD", direction.isEmpty() ? "1" : direction); // 역발행 구분 (1:정발행, 2:역발행)
                mstrRec.put("BILL_TYPE", "1");                     // 매출/매입구분 (1:매출계산서)
                mstrRec.put("SND_MAL_YN", "N");                    // Email 발행요청유무
                mstrRec.put("SND_SMS_YN", "N");                    // SMS 발행요청유무
                mstrRec.put("EMG_ISSU_YN", "N");                   // 즉시발행유무
                // ===== 품목 배열 (AS-IS: 1건) =====
                mstrRec.put("TAX_DETAIL_REC", List.of(dtl));

                // TAX_C001 API 호출 (전자세금계산서 발행)
                Map<String, Object> taxRequest = new LinkedHashMap<>();
                taxRequest.put("API_CRTS_KEY", taxBillApiClient.getApiKey());
                taxRequest.put("API_SVC_ID", "TAX_C001");
                taxRequest.put("CORP_NO", corpNo);
                taxRequest.put("REQ_CHNEL", taxBillApiClient.getReqChannel());
                taxRequest.put("REQ_DATA", Map.of("TAX_MSTR_REQ_REC", List.of(mstrRec)));

                log.info("TAX_C001 요청: vatNumber={}, ISSU_SEQNO={}", vatNumber, issuSeqno);
                Map<String, Object> taxResponse = taxBillApiClient.callTaxBillApi(taxRequest);

                if (taxResponse.isEmpty()) {
                    log.warn("TAX_C001 응답 비어있음: vatNumber={}", vatNumber);
                    errorMessages.add("TAX_C001 응답 없음 (VAT_NUMBER=" + vatNumber + ")");
                    continue;
                }

                String resCd = String.valueOf(taxResponse.getOrDefault("RES_CD", ""));
                if (!"000000".equals(resCd)) {
                    String errMsg = String.valueOf(taxResponse.getOrDefault("ERR_MSG",
                            taxResponse.getOrDefault("RES_MSG", "알 수 없는 오류")));
                    log.warn("TAX_C001 오류: vatNumber={}, RES_CD={}, ERR_MSG={}", vatNumber, resCd, errMsg);
                    errorMessages.add(errMsg + " (VAT_NUMBER=" + vatNumber + ")");
                    continue;
                }

                // RES_DATA.TAX_MSTR_RES_REC 파싱
                Map<String, Object> resData = (Map<String, Object>) taxResponse.get("RES_DATA");
                if (resData == null) continue;
                List<Map<String, Object>> resRecList = (List<Map<String, Object>>) resData.get("TAX_MSTR_RES_REC");
                if (resRecList == null || resRecList.isEmpty()) continue;

                Map<String, Object> resRec = resRecList.get(0);
                String errCd = String.valueOf(resRec.getOrDefault("ERR_CD", "000000"));
                String statCode = String.valueOf(resRec.getOrDefault("STAT_CODE", ""));
                String issuId = String.valueOf(resRec.getOrDefault("ISSU_ID", ""));

                log.info("TAX_C001 결과: vatNumber={}, ERR_CD={}, STAT_CODE={}, ISSU_ID={}",
                        vatNumber, errCd, statCode, issuId);

                if ("000000".equals(errCd)) {
                    // AS-IS: dlt_detail.setCellData(ll_MatchIndex[0], "ATTRIBUTE10", STAT_CODE)
                    // AS-IS: dlt_detail.setCellData(ll_MatchIndex[0], "APPROVE_ID", ISSU_ID)
                    String attribute10 = mapStatCodeToAttribute10(statCode);

                    Map<String, Object> updateParams = new HashMap<>();
                    updateParams.put("vatNumber", vatNumber);
                    updateParams.put("batchId", batchId);
                    updateParams.put("attribute10", attribute10);
                    updateParams.put("approveId",
                            StringUtils.hasText(issuId) && !"null".equals(issuId) ? issuId : null);
                    salesVatCreatMapper.updateVatForTaxBill(updateParams);

                    anySuccess = true;

                    Map<String, Object> rec = new HashMap<>();
                    rec.put("vatNumber", vatNumber);
                    rec.put("STAT_CODE", statCode);
                    rec.put("ISSU_ID", issuId);
                    rec.put("attribute10", attribute10);
                    rec.put("ERR_CD", errCd);
                    resultRecords.add(rec);
                } else {
                    String errMsg = String.valueOf(resRec.getOrDefault("ERR_MSG", ""));
                    errorMessages.add(errMsg + " (VAT_NUMBER=" + vatNumber + ")");
                    log.warn("TAX_C001 행 오류: vatNumber={}, ERR_CD={}, ERR_MSG={}", vatNumber, errCd, errMsg);
                }

            } catch (Exception e) {
                log.error("TAX_C001 호출 오류: vatNumber={}", vatNumber, e);
                errorMessages.add("TAX_C001 호출 실패: " + vatNumber);
            }
        }

        // 7. TAX_C001 전부 실패 시 CBOTAX 삭제 + ACVAT_AR 원복 (데이터 교착 방지)
        //    issueDtiInternal이 CBOTAX INSERT + ACVAT_AR 상태 변경을 했지만,
        //    TAX_C001이 실패하면 중간 상태에서 재시도도 취소도 불가능해지므로 원복
        if (!anySuccess && !errorMessages.isEmpty()) {
            log.info("TAX_C001 전부 실패 - CBOTAX 삭제 및 ACVAT_AR 원복 시작: batchId={}", batchId);
            try {
                // CBOTAX 삭제 (이 batchId로 생성된 데이터)
                salesVatCreatMapper.deleteCbotaxArStat(batchIdBd);
                salesVatCreatMapper.deleteCbotaxArItem(batchIdBd);
                salesVatCreatMapper.deleteCbotaxArHead(batchIdBd);

                // ACVAT_AR 원복 (BATCH_ID, ATTRIBUTE10 초기화, ELEC_YN/AUTO_YN/ASP_CORP 원복 불필요 - 재발행 시 덮어씀)
                for (String vatNumber : vatNumbers) {
                    Map<String, Object> resetParams = new HashMap<>();
                    resetParams.put("vatNumber", vatNumber);
                    resetParams.put("batchId", "");
                    resetParams.put("attribute10", "");
                    salesVatCreatMapper.updateVatForTaxBill(resetParams);
                }
                log.info("TAX_C001 실패 원복 완료: batchId={}", batchId);
            } catch (Exception e) {
                log.error("TAX_C001 실패 원복 중 오류: batchId={}", batchId, e);
            }
        }

        // 8. 프론트엔드 호환 응답 반환 (전체 행 결과 + 에러 메시지)
        Map<String, Object> result = new HashMap<>();
        result.put("RES_CD", "000000");
        result.put("records", resultRecords);
        result.put("errorMessages", errorMessages);
        return result;
    }

    // ==========================================================================
    // 21. 전자발행 상태 일괄 조회 (AS-IS: vatIssue → Taxbill TAX_R001)
    // ==========================================================================

    /**
     * 20. 전자발행 상태 일괄 조회
     *
     * <p>프론트엔드에서 조회 완료 후, DIRECTION="1" && ATTRIBUTE10!="00"인 행들의
     * 전자발행 상태를 Taxbill365 TAX_R001 API로 조회하여 ATTRIBUTE10, AUTO_YN을 업데이트한다.</p>
     *
     * @param officeId   회사ID
     * @param vatNumbers 부가세번호 목록
     * @return 부가세번호별 상태 목록
     */
    @Transactional
    public List<Map<String, Object>> querySalesVatIssueStatus(
            String officeId, List<String> vatNumbers) {

        List<Map<String, Object>> resultList = new ArrayList<>();
        if (vatNumbers == null || vatNumbers.isEmpty()) {
            return resultList;
        }

        // 1. 사업자등록번호 조회 (PF_OFFICE.CORP_NO) - 하이픈 제거하여 10자리로 변환
        String corpNo = salesVatCreatMapper.selectCorpNo(officeId);
        if (!StringUtils.hasText(corpNo)) {
            log.warn("사업자등록번호 미등록: officeId={}", officeId);
            return resultList;
        }
        corpNo = corpNo.replaceAll("[^0-9]", "");

        // 2. 각 vatNumber에 대해 Taxbill365 TAX_R001 API 호출
        //    AS-IS 동일: ISSU_SEQNO = vatNumber로 상태 조회
        for (String vatNumber : vatNumbers) {
            try {
                // TAX_R001 요청 구성 (AS-IS 동일 포맷: ISSU_SEQNO 사용)
                Map<String, Object> taxRequest = new LinkedHashMap<>();
                taxRequest.put("API_CRTS_KEY", taxBillApiClient.getApiKey());
                taxRequest.put("API_SVC_ID", "TAX_R001");
                taxRequest.put("CORP_NO", corpNo);
                taxRequest.put("REQ_CHNEL", taxBillApiClient.getReqChannel());
                Map<String, Object> reqData = new HashMap<>();
                List<Map<String, Object>> reqRecList = new ArrayList<>();
                reqRecList.add(Map.of("ISSU_SEQNO", vatNumber));
                reqData.put("TAX_MSTR_REQ_REC", reqRecList);
                taxRequest.put("REQ_DATA", reqData);

                // Taxbill365 API 호출
                Map<String, Object> taxResponse = taxBillApiClient.callTaxBillApi(taxRequest);

                String resCd = String.valueOf(taxResponse.getOrDefault("RES_CD", ""));
                if (!"000000".equals(resCd)) {
                    log.warn("TAX_R001 응답 오류: vatNumber={}, RES_CD={}", vatNumber, resCd);
                    continue;
                }

                // 응답에서 상태값 추출 (RES_DATA.TAX_MSTR_RES_REC[0])
                @SuppressWarnings("unchecked")
                Map<String, Object> resData = (Map<String, Object>) taxResponse.get("RES_DATA");
                if (resData == null) continue;
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> resRecList = (List<Map<String, Object>>) resData.get("TAX_MSTR_RES_REC");
                if (resRecList == null || resRecList.isEmpty()) continue;

                Map<String, Object> resRec = resRecList.get(0);
                String taxStatus = String.valueOf(resRec.getOrDefault("STAT_CODE", ""));
                String ntsSendStatus = String.valueOf(resRec.getOrDefault("NTS_SEND_STATUS", ""));

                // AUTO_YN 결정 (AS-IS 동일: NTS_SEND_STATUS 기반)
                String autoYn = "";
                if ("3".equals(ntsSendStatus) || "9".equals(ntsSendStatus)) {
                    autoYn = "Y";
                } else if (StringUtils.hasText(ntsSendStatus)) {
                    autoYn = "N";
                }

                // 4. DB 업데이트 (ATTRIBUTE10, AUTO_YN)
                Map<String, Object> updateParams = new HashMap<>();
                updateParams.put("vatNumber", vatNumber);
                updateParams.put("attribute10", taxStatus);
                updateParams.put("autoYn", autoYn);
                salesVatCreatMapper.updateAttribute(updateParams);

                // 5. 결과 수집
                Map<String, Object> result = new HashMap<>();
                result.put("vatNumber", vatNumber);
                result.put("attribute10", taxStatus);
                result.put("autoYn", autoYn);
                resultList.add(result);

            } catch (Exception e) {
                log.error("전자발행 상태 조회 오류: vatNumber={}", vatNumber, e);
            }
        }

        return resultList;
    }

    // ==========================================================================
    // Private Helper Methods
    // ==========================================================================

    /**
     * 현재 로그인 사용자 코드 반환
     *
     * @return 사원코드 (없으면 "SYSTEM")
     */
    private String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");
    }

    /**
     * Object → BigDecimal 변환 (null-safe)
     *
     * @param value 변환 대상
     * @return BigDecimal (null이면 ZERO)
     */
    private BigDecimal toBigDecimal(Object value) {
        if (value == null) return BigDecimal.ZERO;
        if (value instanceof BigDecimal) return (BigDecimal) value;
        if (value instanceof Number) return new BigDecimal(value.toString());
        try {
            return new BigDecimal(value.toString());
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }

    /**
     * 통화별 Remark 생성 (프로시저 변환)
     *
     * <p>KRW: description 그대로, USD: $금액 + 환율, JPY: ￥금액 + 환율, 기타: 통화코드+금액+환율</p>
     *
     * @param currency    통화코드
     * @param description 비고
     * @param revenueAmt  매출금액
     * @param vatAmt      부가세액
     * @param exRate      환율
     * @return Remark 문자열
     */
    private String buildRemark(String currency, String description, BigDecimal revenueAmt, BigDecimal vatAmt, BigDecimal exRate) {
        if ("KRW".equals(currency)) {
            return description;
        }
        BigDecimal totalAmt = (revenueAmt != null ? revenueAmt : BigDecimal.ZERO)
                .add(vatAmt != null ? vatAmt : BigDecimal.ZERO);
        BigDecimal exRateVal = exRate != null ? exRate : BigDecimal.ZERO;

        if ("USD".equals(currency)) {
            return "$" + formatAmount(totalAmt, "###,###,###.##") + ", 환율 : " + formatAmount(exRateVal, "#,###,###.##");
        } else if ("JPY".equals(currency)) {
            return "\u00a5" + formatAmount(revenueAmt, "###,###,###.####") + ", 환율 : " + formatAmount(exRateVal, "#,###,###.####");
        } else {
            return currency + formatAmount(revenueAmt, "###,###,###.####") + ", 환율 : " + formatAmount(exRateVal, "#,###,###.####");
        }
    }

    /**
     * 금액 포맷팅
     *
     * @param amount  금액
     * @param pattern DecimalFormat 패턴
     * @return 포맷팅된 문자열
     */
    private String formatAmount(BigDecimal amount, String pattern) {
        if (amount == null) return "0";
        DecimalFormat df = new DecimalFormat(pattern);
        return df.format(amount);
    }

    // ---- Taxbill365 전자발행 헬퍼 메서드 ----

    /**
     * TAX_C001 응답 STAT_CODE → ATTRIBUTE10 매핑
     *
     * @param statCode Taxbill365 STAT_CODE (APPROVE, DENY, WAIT)
     * @return ATTRIBUTE10 값
     */
    private String mapStatCodeToAttribute10(String statCode) {
        if (statCode == null) return "09";
        switch (statCode.toUpperCase()) {
            case "APPROVE": return "02"; // 전자발행 성공 (서명완료)
            case "DENY":    return "01"; // 전자발행 실패
            case "WAIT":    return "09"; // 발행대기
            default:        return "09"; // 기본값
        }
    }

    /**
     * null-safe 문자열 변환 (Map 값 추출용)
     *
     * @param value 대상 값
     * @return 문자열 (null/"null" → 빈 문자열)
     */
    private String nullSafe(Object value) {
        if (value == null) return "";
        String str = String.valueOf(value);
        return "null".equals(str) ? "" : str;
    }

    /**
     * null/빈 문자열을 기본값으로 변환 (LIKE 조건용)
     *
     * @param value        대상 값
     * @param defaultValue null/빈 문자열일 때 사용할 기본값
     * @return 문자열 (null/빈 문자열 → defaultValue)
     */
    private String nullSafe(Object value, String defaultValue) {
        if (value == null) return defaultValue;
        String str = String.valueOf(value);
        if ("null".equals(str) || str.isEmpty()) return defaultValue;
        return str;
    }

    /**
     * 수정세금계산서 INSERT 파라미터 빌드
     *
     * <p>원본 ACVAT_AR 데이터를 복사하고, adjustValue를 금액 필드에 적용한다.</p>
     *
     * @param row           원본 ACVAT_AR 행
     * @param newVatNumber  신규 부가세번호
     * @param adjustValue   수정 부호 (-1 또는 1)
     * @param issueId       국세청 승인번호
     * @param request       수정세금계산서 요청
     * @param userId        사용자ID
     * @return INSERT 파라미터 맵
     */
    private Map<String, Object> buildAmendInsertParams(Map<String, Object> row, BigDecimal newVatNumber,
                                                        int adjustValue, String issueId,
                                                        SalesVatAmendRequest request, String userId) {
        Map<String, Object> params = new HashMap<>();
        params.put("vatNumber", newVatNumber);
        params.put("officeId", row.get("OFFICE_ID"));
        params.put("orgId", row.get("ORG_ID"));
        params.put("supbuyType", row.get("SUPBUY_TYPE"));
        params.put("confirmYn", row.get("CONFIRM_YN"));
        params.put("elecYn", "N");
        params.put("autoYn", "N");
        params.put("aspCorp", null);
        params.put("approveId", null);
        params.put("direction", row.get("DIRECTION"));
        params.put("dtiWdate", row.get("DTI_WDATE"));
        params.put("dtiType", row.get("DTI_TYPE"));
        params.put("custno", row.get("CUSTNO"));
        params.put("vatCode", row.get("VAT_CODE"));
        params.put("cashAmt", row.get("CASH_AMT"));
        params.put("checkAmt", row.get("CHECK_AMT"));
        params.put("noteAmt", row.get("NOTE_AMT"));
        // 금액 필드 × adjustValue
        params.put("receivableAmt", toBigDecimal(row.get("RECEIVABLE_AMT")).multiply(BigDecimal.valueOf(adjustValue)));
        params.put("supAmt", toBigDecimal(row.get("SUP_AMT")).multiply(BigDecimal.valueOf(adjustValue)));
        params.put("taxAmt", toBigDecimal(row.get("TAX_AMT")).multiply(BigDecimal.valueOf(adjustValue)));
        params.put("currency", row.get("CURRENCY"));
        params.put("exRate", row.get("EX_RATE"));
        params.put("amendYn", "Y");
        params.put("amendCode", request.getAmendCode());
        params.put("remark1", row.get("REMARK1"));
        params.put("remark2", "당초 세금계산서 부가세번호 : " + row.get("VAT_NUMBER"));
        params.put("remark3", row.get("REMARK3"));
        params.put("remark4", issueId);
        params.put("taxDemand", row.get("TAX_DEMAND"));
        params.put("inputType", row.get("INPUT_TYPE"));
        params.put("batchId", null);
        params.put("channel", row.get("CHANNEL"));
        params.put("slsMstId", row.get("SLS_MST_ID"));
        // 공급자 정보 (원본 복사)
        params.put("supBizplaceCode", row.get("SUP_BIZPLACE_CODE"));
        params.put("supComRegno", row.get("SUP_COM_REGNO"));
        params.put("supRepName", row.get("SUP_REP_NAME"));
        params.put("supComName", row.get("SUP_COM_NAME"));
        params.put("supComType", row.get("SUP_COM_TYPE"));
        params.put("supComClassify", row.get("SUP_COM_CLASSIFY"));
        params.put("supComAddr", row.get("SUP_COM_ADDR"));
        params.put("supDeptName", row.get("SUP_DEPT_NAME"));
        params.put("supEmpName", row.get("SUP_EMP_NAME"));
        params.put("supTelNum", row.get("SUP_TEL_NUM"));
        params.put("supEmail", row.get("SUP_EMAIL"));
        // 공급받는자 정보 (원본 복사)
        params.put("byrBizplaceCode", row.get("BYR_BIZPLACE_CODE"));
        params.put("byrComRegno", row.get("BYR_COM_REGNO"));
        params.put("byrRepName", row.get("BYR_REP_NAME"));
        params.put("byrComName", row.get("BYR_COM_NAME"));
        params.put("byrComType", row.get("BYR_COM_TYPE"));
        params.put("byrComClassify", row.get("BYR_COM_CLASSIFY"));
        params.put("byrComAddr", row.get("BYR_COM_ADDR"));
        params.put("byrDeptName", row.get("BYR_DEPT_NAME"));
        params.put("byrEmpName", row.get("BYR_EMP_NAME"));
        params.put("byrTelNum", row.get("BYR_TEL_NUM"));
        params.put("byrEmail", row.get("BYR_EMAIL"));
        params.put("supComRegnoNo", row.get("SUP_COM_REGNO_NO"));
        params.put("unitPriceYn", row.get("UNIT_PRICE_YN"));
        params.put("createdBy", userId);
        params.put("lastUpdatedBy", userId);
        params.put("programId", request.getProgramId());
        params.put("terminalId", request.getTerminalId());
        return params;
    }

    /**
     * 수정세금계산서 아이템 INSERT 파라미터 빌드
     *
     * <p>원본 아이템을 복사하고 adjustValue를 수량/금액 필드에 적용한다.</p>
     *
     * @param item          원본 ACVAT_AR_ITEM 행
     * @param newVatNumber  신규 부가세번호
     * @param adjustValue   수정 부호 (-1 또는 1)
     * @param lineNum       라인번호
     * @param userId        사용자ID
     * @param request       수정세금계산서 요청
     * @return INSERT 파라미터 맵
     */
    private Map<String, Object> buildAmendItemInsertParams(Map<String, Object> item, BigDecimal newVatNumber,
                                                            int adjustValue, int lineNum,
                                                            String userId, SalesVatAmendRequest request) {
        Map<String, Object> params = new HashMap<>();
        params.put("vatNumber", newVatNumber);
        params.put("lineNum", lineNum);
        params.put("officeId", item.get("OFFICE_ID"));
        params.put("matCode", item.get("MAT_CODE"));
        params.put("matName", item.get("MAT_NAME"));
        params.put("matUom", item.get("MAT_UOM"));
        params.put("mdDate", item.get("MD_DATE"));
        params.put("unitPrice", item.get("UNIT_PRICE"));
        params.put("itemQty", toBigDecimal(item.get("ITEM_QTY")).multiply(BigDecimal.valueOf(adjustValue)));
        params.put("supAmt", toBigDecimal(item.get("SUP_AMT")).multiply(BigDecimal.valueOf(adjustValue)));
        params.put("vatAmt", toBigDecimal(item.get("VAT_AMT")).multiply(BigDecimal.valueOf(adjustValue)));
        params.put("currency", item.get("CURRENCY"));
        params.put("exRate", item.get("EX_RATE"));
        params.put("frSupAmt", item.get("FR_SUP_AMT"));
        params.put("remark", item.get("REMARK"));
        params.put("createdBy", userId);
        params.put("lastUpdatedBy", userId);
        params.put("programId", request.getProgramId());
        params.put("terminalId", request.getTerminalId());
        return params;
    }

    /**
     * 수정세금계산서 전자발행 DTI TYPE 변환
     *
     * <p>AS-IS: vat_code 기준으로 수정세금계산서 dti_type 결정:
     * vat_code IN ('11','21','22') → '0201', vat_code = '12' → '0202'</p>
     *
     * @param vatCode        부가세코드 (11,12,21,22)
     * @param currentDtiType 현재 dtiType (매칭되지 않을 경우 유지)
     * @return 수정세금계산서 dtiType
     */
    private String getAmendDtiType(String vatCode, String currentDtiType) {
        // AS-IS: IF vat_code IN ('11','21','22') THEN dti_type := '0201'
        if ("11".equals(vatCode) || "21".equals(vatCode) || "22".equals(vatCode)) return "0201";
        // AS-IS: IF vat_code = '12' THEN dti_type := '0202'
        if ("12".equals(vatCode)) return "0202";
        return currentDtiType;
    }

    /**
     * CBOTAX HEAD INSERT 파라미터 빌드
     *
     * @param vatRow         ACVAT_AR 행
     * @param custInfo       거래처 정보
     * @param approveId APPROVE_ID (AS-IS 2024.11.14: INV_SEQ로 사용)
     * @param dtiType        세액종류
     * @param withDetail     명세서 포함 여부
     * @param userId         사용자ID
     * @return INSERT 파라미터 맵
     */
    /**
     * CBOTAX HEAD INSERT 파라미터 빌드
     *
     * <p>AS-IS: P_ACCT_UNITAX_PKG 프로시저의 ZDTV3T_AR_HEAD INSERT 로직 변환.
     * 키 이름은 Mapper XML(insertCbotaxArHead)의 #{...} 바인딩 변수와 일치해야 한다.</p>
     *
     * @reference AS-IS: 프로시저_P_ACCT_UNITAX_PKG.md (라인 90~241)
     */
    private Map<String, Object> buildCbotaxHeadParams(Map<String, Object> vatRow, Map<String, Object> custInfo,
                                                       String approveId, String dtiType,
                                                       boolean withDetail, String userId) {
        Map<String, Object> params = new HashMap<>();

        // 기본 정보 → Mapper: #{bukrs}, #{bupla}, #{issueDate}, #{invSeq}
        // AS-IS 2024.11.14: INV_SEQ = approve_id (conversationId 미사용)
        params.put("bukrs", vatRow.get("OFFICE_ID"));
        params.put("bupla", vatRow.get("ORG_ID"));
        params.put("issueDate", vatRow.get("DTI_WDATE"));
        params.put("invSeq", approveId);

        // 세금계산서 구분 → Mapper: #{typeCode}, #{purpCode}, #{amendCode}
        params.put("typeCode", dtiType);
        params.put("purpCode", vatRow.get("TAX_DEMAND"));
        params.put("amendCode", vatRow.get("AMEND_CODE"));

        // 비고 → AS-IS: decode(attribute1, null, remark1, attribute1||' '||remark1)
        String attribute1 = (String) vatRow.get("ATTRIBUTE1");
        String remark1 = (String) vatRow.get("REMARK1");
        String descText1;
        if (attribute1 != null && !attribute1.isEmpty()) {
            descText1 = attribute1 + " " + (remark1 != null ? remark1 : "");
        } else {
            descText1 = remark1;
        }
        params.put("descText1", descText1);

        // 공급자 정보 → Mapper: #{suId}, #{suMin}, #{suName}, ...
        String supComRegno = (String) vatRow.get("SUP_COM_REGNO");
        params.put("suId", supComRegno != null ? supComRegno : "999");
        params.put("suMin", vatRow.get("SUP_BIZPLACE_CODE"));
        params.put("suName", vatRow.get("SUP_COM_NAME"));
        params.put("suRepres", vatRow.get("SUP_REP_NAME"));
        params.put("suAddr", vatRow.get("SUP_COM_ADDR"));
        params.put("suBustype", vatRow.get("SUP_COM_TYPE"));
        params.put("suIndtype", vatRow.get("SUP_COM_CLASSIFY"));
        params.put("suDeptname", vatRow.get("SUP_DEPT_NAME"));
        params.put("suPersname", vatRow.get("SUP_EMP_NAME"));
        params.put("suTelno", vatRow.get("SUP_TEL_NUM"));
        params.put("suEmail", vatRow.get("SUP_EMAIL"));

        // 공급받는자 유형코드 → AS-IS: decode(length(sup_com_regno),10,'01',13,'02','01')
        String suIdForType = supComRegno != null ? supComRegno : "999";
        String ipTypecode;
        if (suIdForType.length() == 13) {
            ipTypecode = "02";
        } else {
            ipTypecode = "01";
        }
        params.put("ipTypecode", ipTypecode);

        // 공급받는자 정보 → AS-IS: NVL(acvat_ar.byr_xxx, cd_customer.xxx)
        if (custInfo != null) {
            String regtno = (String) custInfo.get("regtno");
            String cleanRegtno = regtno != null ? regtno.replace("-", "") : "";
            params.put("ipId", nvlStr((String) vatRow.get("BYR_COM_REGNO"), cleanRegtno));
            params.put("ipMin", vatRow.get("BYR_BIZPLACE_CODE"));
            params.put("ipName", nvlStr((String) vatRow.get("BYR_COM_NAME"), (String) custInfo.get("custname")));
            params.put("ipRepres", nvlStr((String) vatRow.get("BYR_REP_NAME"), (String) custInfo.get("pname")));
            params.put("ipAddr", nvlStr((String) vatRow.get("BYR_COM_ADDR"), (String) custInfo.get("addr")));
            params.put("ipBustype", nvlStr((String) vatRow.get("BYR_COM_TYPE"), (String) custInfo.get("uptae")));
            params.put("ipIndtype", nvlStr((String) vatRow.get("BYR_COM_CLASSIFY"), (String) custInfo.get("jong")));
            params.put("ipDeptname1", nvlStr((String) vatRow.get("BYR_DEPT_NAME"), (String) custInfo.get("custname")));
            params.put("ipPersname1", nvlStr((String) vatRow.get("BYR_EMP_NAME"), (String) custInfo.get("charger")));
            params.put("ipTelno1", nvlStr((String) vatRow.get("BYR_TEL_NUM"), (String) custInfo.get("tel")));
            params.put("ipEmail1", nvlStr((String) vatRow.get("BYR_EMAIL"), (String) custInfo.get("emailId")));
        } else {
            params.put("ipId", vatRow.get("BYR_COM_REGNO"));
            params.put("ipMin", vatRow.get("BYR_BIZPLACE_CODE"));
            params.put("ipName", vatRow.get("BYR_COM_NAME"));
            params.put("ipRepres", vatRow.get("BYR_REP_NAME"));
            params.put("ipAddr", vatRow.get("BYR_COM_ADDR"));
            params.put("ipBustype", vatRow.get("BYR_COM_TYPE"));
            params.put("ipIndtype", vatRow.get("BYR_COM_CLASSIFY"));
            params.put("ipDeptname1", vatRow.get("BYR_DEPT_NAME"));
            params.put("ipPersname1", vatRow.get("BYR_EMP_NAME"));
            params.put("ipTelno1", vatRow.get("BYR_TEL_NUM"));
            params.put("ipEmail1", vatRow.get("BYR_EMAIL"));
        }

        // 금액 → Mapper: #{chargetotal}, #{taxtotal}
        params.put("chargetotal", vatRow.get("SUP_AMT"));
        params.put("taxtotal", vatRow.get("TAX_AMT"));

        // 수정세금계산서 원본 승인번호 → AS-IS: decode(nvl(amend_code,'X'),'X','',remark4)
        String amendCode = (String) vatRow.get("AMEND_CODE");
        String issueIdOld = "";
        if (amendCode != null && !amendCode.isEmpty()) {
            issueIdOld = (String) vatRow.get("REMARK4");
        }
        params.put("issueIdOld", issueIdOld);

        // INTERFACE_NO는 호출부에서 batchId로 설정 (AS-IS: p_batch_id)

        params.put("userId", userId);
        return params;
    }

    /** NVL 유틸: 첫 번째 값이 null/빈문자면 두 번째 값 반환 */
    private String nvlStr(String val1, String val2) {
        return (val1 != null && !val1.isEmpty()) ? val1 : val2;
    }

    /**
     * CBOTAX ITEM INSERT 파라미터 빌드
     *
     * <p>AS-IS: P_ACCT_UNITAX_PKG 프로시저의 ZDTV3T_AR_ITEM INSERT 로직 변환.
     * 키 이름은 Mapper XML(insertCbotaxArItem)의 #{...} 바인딩 변수와 일치해야 한다.</p>
     *
     * @reference AS-IS: 프로시저_P_ACCT_UNITAX_PKG.md (라인 323~340)
     */
    private Map<String, Object> buildCbotaxItemParams(Map<String, Object> vatRow, Map<String, Object> itemAgg,
                                                       String approveId) {
        Map<String, Object> params = new HashMap<>();

        // 기본 정보 → Mapper: #{bukrs}, #{bupla}, #{issueDate}, #{invSeq}
        // AS-IS 2024.11.14: INV_SEQ = approve_id
        params.put("bukrs", vatRow.get("OFFICE_ID"));
        params.put("bupla", vatRow.get("ORG_ID"));
        params.put("issueDate", vatRow.get("DTI_WDATE"));
        params.put("invSeq", approveId);

        // 품목순번 → DTI: 항상 1 (대표 1품목)
        params.put("goodSeq", 1);

        // 품목일자 → AS-IS: r_acvat.dti_wdate
        params.put("goodDate", vatRow.get("DTI_WDATE"));

        // 품목명 → AS-IS: mat_name || case when l_mat_count > 1 then ' 외' else '' end
        String firstMatName = (String) itemAgg.get("firstMatName");
        int matCount = toBigDecimal(itemAgg.get("matCount")).intValue();
        String goodName;
        if (matCount > 1) {
            goodName = (firstMatName != null ? firstMatName : "") + " 외";
        } else {
            goodName = firstMatName;
        }
        params.put("goodName", goodName);

        // 품목코드
        params.put("goodInfo", itemAgg.get("firstMatCode"));

        // 수량, 단가, 공급가액, 세액
        params.put("goodQuan", itemAgg.get("totalItemQty"));
        params.put("goodUniamount", itemAgg.get("avgUnitPrice"));
        params.put("goodInvamount", itemAgg.get("totalSupAmt"));
        params.put("goodTaxamount", itemAgg.get("totalVatAmt"));

        return params;
    }

    /**
     * DTT 방식 CBOTAX ITEM INSERT (최대 4품목 표기)
     *
     * <p>AS-IS: P_ACCT_UNITAX_PKG.DTI_ARISSUE_DTT 프로시저 변환.
     * 품목코드(mat_code) 기준 그룹핑하여 상위 3개는 개별 INSERT,
     * 4번째 이후는 합산하여 1건으로 INSERT (총 최대 4건).</p>
     */
    private void insertCbotaxDttItems(Map<String, Object> vatRow, BigDecimal vatNumber,
                                       String officeId, String approveId) {
        String dtiWdate = (String) vatRow.get("DTI_WDATE");
        String orgId = (String) vatRow.get("ORG_ID");

        // 1. 품목코드별 그룹 데이터 조회
        Map<String, Object> dttParams = new HashMap<>();
        dttParams.put("vatNumber", vatNumber);
        dttParams.put("officeId", officeId);
        dttParams.put("orgId", orgId);
        List<Map<String, Object>> dttItems = salesVatCreatMapper.selectDttGroupedItems(dttParams);
        if (dttItems == null || dttItems.isEmpty()) return;

        // 2. 전체 distinct mat_code 수
        int matCount = salesVatCreatMapper.selectDttMatCount(vatNumber);

        // 3. 첫 3개 그룹 INSERT (rank < 4)
        for (Map<String, Object> item : dttItems) {
            int rank = toBigDecimal(item.get("matRank")).intValue();
            if (rank >= 4) break;

            Map<String, Object> itemParams = new HashMap<>();
            itemParams.put("bukrs", officeId);
            itemParams.put("bupla", orgId);
            itemParams.put("issueDate", dtiWdate);
            itemParams.put("invSeq", approveId);
            itemParams.put("goodSeq", rank);
            itemParams.put("goodDate", dtiWdate);
            itemParams.put("goodName", item.get("matName"));
            itemParams.put("goodInfo", item.get("matCode"));
            itemParams.put("goodQuan", item.get("totalQty"));
            itemParams.put("goodUniamount", item.get("unitPrice"));
            itemParams.put("goodInvamount", item.get("totalSupAmt"));
            itemParams.put("goodTaxamount", item.get("totalVatAmt"));
            salesVatCreatMapper.insertCbotaxArItem(itemParams);
        }

        // 4. 4번째 그룹 INSERT (rank >= 4 합산) - AS-IS: mat_count >= 4일 때만
        if (matCount >= 4) {
            BigDecimal totalQty4th = BigDecimal.ZERO;
            BigDecimal unitPrice4th = BigDecimal.ZERO;
            BigDecimal totalSupAmt4th = BigDecimal.ZERO;
            BigDecimal totalVatAmt4th = BigDecimal.ZERO;
            String matCode4th = "";
            String matName4th = "";

            for (Map<String, Object> item : dttItems) {
                int rank = toBigDecimal(item.get("matRank")).intValue();
                if (rank < 4) continue;

                // 4번째 품목 정보 (최초 1회만)
                if (rank == 4 && matCode4th.isEmpty()) {
                    matCode4th = nullSafe(item.get("matCode"));
                    matName4th = nullSafe(item.get("matName"));
                    // AS-IS: mat_count > 4이면 " 외" 추가
                    if (matCount > 4) {
                        matName4th = matName4th + " 외";
                    }
                }

                totalSupAmt4th = totalSupAmt4th.add(toBigDecimal(item.get("totalSupAmt")));
                totalVatAmt4th = totalVatAmt4th.add(toBigDecimal(item.get("totalVatAmt")));
                // AS-IS: mat_count > 4이면 수량/단가는 0
                if (matCount <= 4) {
                    totalQty4th = totalQty4th.add(toBigDecimal(item.get("totalQty")));
                    unitPrice4th = toBigDecimal(item.get("unitPrice"));
                }
            }

            Map<String, Object> item4thParams = new HashMap<>();
            item4thParams.put("bukrs", officeId);
            item4thParams.put("bupla", orgId);
            item4thParams.put("issueDate", dtiWdate);
            item4thParams.put("invSeq", approveId);
            item4thParams.put("goodSeq", 4);
            item4thParams.put("goodDate", dtiWdate);
            item4thParams.put("goodName", matName4th);
            item4thParams.put("goodInfo", matCode4th);
            item4thParams.put("goodQuan", matCount > 4 ? BigDecimal.ZERO : totalQty4th);
            item4thParams.put("goodUniamount", matCount > 4 ? BigDecimal.ZERO : unitPrice4th);
            item4thParams.put("goodInvamount", totalSupAmt4th);
            item4thParams.put("goodTaxamount", totalVatAmt4th);
            salesVatCreatMapper.insertCbotaxArItem(item4thParams);
        }
    }

}
