/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseRegistService.java (fcm-service)
 * 설명        : 지출결의 등록 서비스
 * 변경이력    :
 * - 2026.01.21 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSaveRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistSummaryRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseRegistConfmRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistHderResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistDetailResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistVatResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseRegistListResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseCheckCancelResponse;

import com.ocic.onerp.fcm.ap.expense.mapper.ExpenseRegistMapper;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.service.EmailService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExpenseRegistService {

    private final ExpenseRegistMapper expenseRegistMapper;
    private final EmailService emailService;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 지출결의 등록 목록 조회
     * 
     * @param request 지출결의 요약 검색 조건
     * @return 지출결의 등록 요약 목록
     */
    public List<ExpenseRegistListResponse> selectExpenseRegistList(ExpenseRegistSummaryRequest request) {
        return expenseRegistMapper.selectExpenseRegistList(request);
    }

    /**
     * 지출결의 등록 헤더 조회
     * 
     * @param request 지출결의 검색 조건
     * @return 지출결의 등록 헤더 정보
     */
    public ExpenseRegistHderResponse selectExpenseRegistHder(ExpenseRegistSrchRequest request) {
        // 통화 파라미터 설정 (기본값: KRW)
        setCurrencyParams(request);
        return expenseRegistMapper.selectExpenseRegistHder(request);
    }

    /**
     * 지출결의 등록 상세 목록 조회
     * 
     * @param request 지출결의 검색 조건
     * @return 지출결의 등록 상세 목록
     */
    public List<ExpenseRegistDetailResponse> selectExpenseRegistDetailList(ExpenseRegistSrchRequest request) {
        // 통화 파라미터 설정 (기본값: KRW)
        setCurrencyParams(request);
        return expenseRegistMapper.selectExpenseRegistDetailList(request);
    }

    /**
     * 지출결의 등록 저장
     * <p>
     * 지출결의 헤더, 상세, 부가세 정보를 저장합니다.
     * rowStatus에 따라 C(생성), U(수정), D(삭제), E(연동해제)를 처리하며,
     * 매칭 옵션(IN_CODE)에 따라 외부 테이블 연동 처리를 수행합니다.
     * 
     * @param request 지출결의 등록 저장 요청 데이터 (헤더, 상세, 부가세 포함)
     */
    @Transactional
    public void saveExpenseRegist(ExpenseRegistSaveRequest request) {
        ExpenseRegistHderResponse header = request.getHeader();
        List<ExpenseRegistDetailResponse> details = request.getDetails();
        List<ExpenseRegistVatResponse> vats = request.getVats();

        // 0. 유효성 검증
        validateSaveRequest(request);

        // 1. 헤더 처리 (rowStatus 기반)
        String headerRowStatus = header.getRowStatus();
        if ("C".equals(headerRowStatus)) {
            // 신규 생성: INVOICE_ID 자동 발번
            int invoiceId = expenseRegistMapper.selectInvoiceId();
            header.setInvoiceId(String.valueOf(invoiceId));

            // SER_PAY_CERTF 자동 발번
            java.util.Map<String, Object> seqParams = new java.util.HashMap<>();
            seqParams.put("mkOfficeId", header.getMkOfficeId());
            seqParams.put("mkDeptPayCertf", header.getMkDeptPayCertf());
            seqParams.put("mkDatePayCertf", header.getMkDatePayCertf());
            String nextSer = expenseRegistMapper.selectNextSerPayCertf(seqParams);
            header.setSerPayCertf(nextSer);

            expenseRegistMapper.insertExpenseRegistHder(header);
        } else if ("U".equals(headerRowStatus)) {
            // 수정
            expenseRegistMapper.updateExpenseRegistHder(header);
        } else if ("D".equals(headerRowStatus)) {
            // [수정] 헤더 삭제인 경우 전체 삭제 프로세스 수행 (PO/입고 연결 해제 포함)
            ExpenseRegistSrchRequest srch = new ExpenseRegistSrchRequest();
            srch.setOfficeId(header.getMkOfficeId());
            srch.setDeptPayCertf(header.getMkDeptPayCertf());
            srch.setDatePayCertf(header.getMkDatePayCertf());
            srch.setSerPayCertf(header.getSerPayCertf());
            deleteExpenseRegist(srch);
            return;
        }

        // 2. 상세 처리 (rowStatus 기반)
        java.util.Map<Integer, String> seqToLineIdMap = new java.util.HashMap<>();
        if (details != null) {
            for (ExpenseRegistDetailResponse detail : details) {
                String detailRowStatus = detail.getRowStatus();
                detail.setInvoiceId(header.getInvoiceId());
                detail.setSerPayCertf(header.getSerPayCertf());

                if ("C".equals(detailRowStatus)) {
                    // 신규 생성: INVOICE_LINE_ID 자동 발번
                    if (detail.getInvoiceLineId() == null || detail.getInvoiceLineId().isEmpty()) {
                        detail.setInvoiceLineId(String.valueOf(expenseRegistMapper.selectInvoiceLineId()));
                    }
                    expenseRegistMapper.insertExpenseRegistDetail(detail);

                    // 매칭 옵션 처리 (연결)
                    processMatchingOptionCreate(detail, header);

                } else if ("U".equals(detailRowStatus)) {
                    // 수정
                    expenseRegistMapper.updateExpenseRegistDetail(detail);

                } else if ("D".equals(detailRowStatus)) {
                    // [수정] 삭제 전 외부 연동(PO/입고 등) 해제 처리
                    processMatchingOptionUnlink(detail, header);
                    // 삭제
                    expenseRegistMapper.deleteExpenseRegistDetailByLine(detail);

                } else if ("E".equals(detailRowStatus)) {
                    // 연동 해제 (라인은 유지, 외부 연동만 해제)
                    processMatchingOptionUnlink(detail, header);
                }

                // 부가세 연결을 위해 매핑 정보 저장 (삭제된 경우 제외)
                if (!"D".equals(detailRowStatus)) {
                    seqToLineIdMap.put(detail.getSeqPayCertf(), detail.getInvoiceLineId());
                }
            }
        }

        // 3. 부가세 처리 (rowStatus 기반)
        if (vats != null) {
            for (ExpenseRegistVatResponse vat : vats) {
                String vatRowStatus = vat.getRowStatus();
                vat.setInvoiceId(header.getInvoiceId());
                vat.setSerPayCertf(header.getSerPayCertf());

                if ("C".equals(vatRowStatus)) {
                    // 신규 생성
                    // 상세 row와 연결된 InvoiceLineId 설정
                    if (vat.getInvoiceLineId() == null || vat.getInvoiceLineId().isEmpty()) {
                        String lineId = seqToLineIdMap.get(vat.getSeqPayCertf());
                        if (lineId != null) {
                            vat.setInvoiceLineId(lineId);
                        }
                    }

                    expenseRegistMapper.insertExpenseRegistVat(vat);
                } else if ("U".equals(vatRowStatus)) {
                    // 수정
                    expenseRegistMapper.updateExpenseRegistVat(vat);
                } else if ("D".equals(vatRowStatus)) {
                    // 삭제
                    expenseRegistMapper.deleteExpenseRegistVatByLine(vat);
                }
            }
        }

        // 4. 헤더 금액 재계산 (상세 저장 후)
        ExpenseRegistSrchRequest srch = new ExpenseRegistSrchRequest();
        srch.setOfficeId(header.getMkOfficeId());
        srch.setDeptPayCertf(header.getMkDeptPayCertf());
        srch.setDatePayCertf(header.getMkDatePayCertf());
        srch.setSerPayCertf(header.getSerPayCertf());
        expenseRegistMapper.updateExpenseRegistHderAmt(srch);
    }

    /**
     * 매칭 옵션 처리 - 연결 (rowStatus = 'C')
     * <p>
     * 지출결의 상세 라인이 외부 전표(발주, 입고 등)와 연결될 때 호출됩니다.
     * 연동 대상 테이블에 지출결의 정보를 기록하고 매칭 수량을 증가시킵니다.
     * 
     * @param detail 지출결의 상세 정보
     * @param header 지출결의 헤더 정보
     */
    private void processMatchingOptionCreate(ExpenseRegistDetailResponse detail, ExpenseRegistHderResponse header) {
        String matchOption = detail.getInCode();
        if (matchOption == null || matchOption.isEmpty()) {
            return;
        }

        java.util.Map<String, Object> paramData = new java.util.HashMap<>();
        paramData.put("MK_OFFICE_ID", header.getMkOfficeId());
        paramData.put("MK_DEPT_PAY_CERTF", header.getMkDeptPayCertf());
        paramData.put("MK_DATE_PAY_CERTF", header.getMkDatePayCertf());
        paramData.put("SER_PAY_CERTF", header.getSerPayCertf());
        paramData.put("SEQ_PAY_CERTF", detail.getSeqPayCertf());
        paramData.put("INVOICE_ID", header.getInvoiceId());
        paramData.put("INVOICE_LINE_ID", detail.getInvoiceLineId());
        paramData.put("INVOICE_QTY", detail.getInvoiceQty());
        paramData.put("VNDR_DEPT", matchOption);

        switch (matchOption) {
            case "PO MATCH":
                // 입고 데이터 업데이트 (LOAD_SHIP_D)
                paramData.put("LOAD_SHIP_D_ID", detail.getSerRfndSlp());
                expenseRegistMapper.updateLoadShipDCreate(paramData);
                expenseRegistMapper.updateAcPayCtFhMatchOption(paramData);
                break;

            case "RC MATCH":
                // 입고전표 + 발주 업데이트
                paramData.put("INPUT_SHEET_D_ID", detail.getSerRfndSlp());
                paramData.put("PURKPO_D_ID", detail.getSeqRfndSlp());
                expenseRegistMapper.updateInputSheetDCreate(paramData);
                expenseRegistMapper.updatePurkpoDCreate(paramData);
                expenseRegistMapper.updateAcPayCtFhMatchOption(paramData);
                break;

            case "CN MATCH":
                // 외주가공 발주 업데이트
                paramData.put("PURKPO_D_ID", detail.getSeqRfndSlp());
                expenseRegistMapper.updatePurkpoDCreate(paramData);
                expenseRegistMapper.updateAcPayCtFhMatchOption(paramData);
                break;

            case "POEXPENSE":
                // 경비발주 업데이트
                paramData.put("EXPENSE_HEADER_ID", detail.getInSeq());
                expenseRegistMapper.updateExpenseHeadersCreate(paramData);
                expenseRegistMapper.updateAcPayCtFhMatchOption(paramData);
                break;

            case "APPLY":
                // 선급금 정산 처리
                processPrePaymentApply(detail, header, paramData);
                expenseRegistMapper.updateAcPayCtFhMatchOption(paramData);
                break;

            case "CC MATCH":
                // 법인카드 연동
                paramData.put("CC_INTERFACE_ID", detail.getCcInterfaceId());
                paramData.put("SEND_YN", "Y");
                expenseRegistMapper.updateCocardAqTempCreate(paramData);
                expenseRegistMapper.updateAcPayCtFhMatchOption(paramData);
                break;

            default:
                // 매칭 옵션이 없거나 알 수 없는 경우
                break;
        }
    }

    /**
     * 매칭 옵션 처리 - 연동 해제 (rowStatus = 'E')
     * <p>
     * 지출결의 상세 라인의 외부 전표 연동을 해제할 때 호출됩니다.
     * 연동 대상 테이블에서 지출결의 정보를 제거하고 매칭 수량을 감소시킵니다.
     * 
     * @param detail 지출결의 상세 정보
     * @param header 지출결의 헤더 정보
     */
    private void processMatchingOptionUnlink(ExpenseRegistDetailResponse detail, ExpenseRegistHderResponse header) {
        String matchOption = detail.getInCode();
        if (matchOption == null || matchOption.isEmpty()) {
            return;
        }

        java.util.Map<String, Object> paramData = new java.util.HashMap<>();
        paramData.put("SEQ_RFND_SLP", detail.getSerRfndSlp());
        paramData.put("INVOICE_LINE_ID", detail.getInvoiceLineId());
        paramData.put("INVOICE_QTY", detail.getInvoiceQty());

        switch (matchOption) {
            case "PO MATCH":
                // 입고 데이터 연동 해제
                paramData.put("LOAD_SHIP_D_ID", detail.getSerRfndSlp());
                expenseRegistMapper.updateLoadShipDUnlink(paramData);
                break;

            case "RC MATCH":
                // 입고전표 + 발주 연동 해제
                paramData.put("INPUT_SHEET_D_ID", detail.getSerRfndSlp());
                paramData.put("PURKPO_D_ID", detail.getSeqRfndSlp());
                expenseRegistMapper.updateInputSheetDUnlink(paramData);
                expenseRegistMapper.updatePurkpoDUnlink(paramData);
                break;

            case "CN MATCH":
                // 외주가공 발주 연동 해제
                paramData.put("PURKPO_D_ID", detail.getSeqRfndSlp());
                expenseRegistMapper.updatePurkpoDUnlink(paramData);
                break;

            case "POEXPENSE":
                // 경비발주 연동 해제 (NULL 처리)
                paramData.put("EXPENSE_HEADER_ID", detail.getInSeq());
                expenseRegistMapper.updateExpenseHeadersUnlink(paramData);
                break;

            case "APPLY":
                // 선급금 정산 해제
                processPrePaymentCancel(detail, header, paramData);
                break;

            case "CC MATCH":
                // 법인카드 연동 해제
                paramData.put("CC_INTERFACE_ID", detail.getCcInterfaceId());
                expenseRegistMapper.updateCocardAqTempUnlink(paramData);
                break;

            default:
                break;
        }
    }

    /**
     * 선급금 정산 처리 (rowStatus = 'C', DR_CR_TYPE = 'C')
     * <p>
     * 선급금 정산 내역을 생성하고 선급금 헤더/라인의 정산 금액을 갱신합니다.
     * 
     * @param detail    지출결의 상세 정보
     * @param header    지출결의 헤더 정보
     * @param paramData 파라미터 맵
     */
    private void processPrePaymentApply(ExpenseRegistDetailResponse detail, ExpenseRegistHderResponse header,
            java.util.Map<String, Object> paramData) {

        String drCrType = detail.getDrCrType();

        // 대변(Credit)인 경우만 처리 (선급금 정산)
        if ("C".equals(drCrType)) {
            // 1. 정산 일련번호 조회
            java.util.Map<String, Object> applyParams = new java.util.HashMap<>();
            applyParams.put("MK_OFFICE_ID", detail.getBltOfficeIdTrr());
            applyParams.put("MK_DEPT_PAY_CERTF", detail.getBltDeptTrrSlp());
            applyParams.put("MK_DATE_PAY_CERTF", detail.getBltDateTrrSlp());
            applyParams.put("SER_PAY_CERTF", detail.getSerTrrSlp());
            applyParams.put("SEQ_PAY_CERTF", detail.getSeqTrrSlp());

            int applySeq = expenseRegistMapper.selectPrePayApplySeq(applyParams);

            // 2. 정산 정보 INSERT (ACPREPAY_APPLY)
            applyParams.put("APPLY_SEQ", applySeq);
            applyParams.put("APPLY_OFFICE_ID", detail.getMkOfficeId());
            applyParams.put("APPLY_DEPT_PAY_CERTF", detail.getMkDeptPayCertf());
            applyParams.put("APPLY_DATE_PAY_CERTF", detail.getMkDatePayCertf());
            applyParams.put("APPLY_SER_PAY_CERTF", detail.getSerPayCertf());
            applyParams.put("APPLY_SEQ_PAY_CERTF", detail.getSeqPayCertf());
            applyParams.put("APPLIED_AMOUNT", detail.getOccurAmt());
            applyParams.put("APPLIED_FRGN_AMOUNT", detail.getFrgnCurrAmt());
            applyParams.put("EXCHG_RATE", header.getExchangeRate());
            applyParams.put("CURR_UNIT", header.getCurrUnit());
            applyParams.put("REQ_PER", header.getReqPer());
            applyParams.put("PAY_HOPE_MTHD", header.getPayTerm());
            applyParams.put("CST_PAY_MTHD", header.getCstPayMthd());
            applyParams.put("CUSTNO", header.getCustNo());
            applyParams.put("ACC_CODE", detail.getAccCode());
            applyParams.put("DVS", detail.getDvs());
            applyParams.put("COST_CODE", detail.getCostCode());

            expenseRegistMapper.insertPrePayApply(applyParams);

            // 3. 선급금 헤더의 총 정산 금액 조회
            java.util.Map<String, Object> prepayParams = new java.util.HashMap<>();
            prepayParams.put("MK_OFFICE_ID", detail.getBltOfficeIdTrr());
            prepayParams.put("MK_DEPT_PAY_CERTF", detail.getBltDeptTrrSlp());
            prepayParams.put("MK_DATE_PAY_CERTF", detail.getBltDateTrrSlp());
            prepayParams.put("SER_PAY_CERTF", detail.getSerTrrSlp());

            java.util.Map<String, Object> prepayInfo = expenseRegistMapper.selectPrePayTotalApplied(prepayParams);

            java.math.BigDecimal totalAppliedAmt = (java.math.BigDecimal) prepayInfo.get("TOTAL_APPLIED_AMT");
            java.math.BigDecimal totalAppliedFrgnAmt = (java.math.BigDecimal) prepayInfo.get("TOTAL_APPLIED_FRGN_AMT");
            java.math.BigDecimal reqAmt = (java.math.BigDecimal) prepayInfo.get("REQ_AMT");
            java.math.BigDecimal frgnCurrAmt = (java.math.BigDecimal) prepayInfo.get("FRGN_CURR_AMT");
            String currUnit = (String) prepayInfo.get("CURR_UNIT");

            // 4. 정산 완료 여부 판단
            String prepayComplete = "N";
            java.math.BigDecimal janAmt = java.math.BigDecimal.ZERO;

            if (currUnit != null && currUnit.equals(header.getCurrUnit())) {
                janAmt = reqAmt.subtract(totalAppliedAmt);
            } else {
                janAmt = frgnCurrAmt.subtract(totalAppliedFrgnAmt);
            }

            if (janAmt.compareTo(java.math.BigDecimal.ZERO) == 0) {
                prepayComplete = "Y";
            }

            // 5. 선급금 헤더 업데이트 (총 정산 금액, 정산 완료 상태)
            prepayParams.put("APPLIED_AMOUNT", totalAppliedAmt);
            prepayParams.put("APPLIED_FRGN_AMOUNT", totalAppliedFrgnAmt);
            prepayParams.put("PREPAY_COMPLETE", prepayComplete);
            prepayParams.put("VNDR_DEPT", detail.getInCode());

            expenseRegistMapper.updatePrePayHderApplied(prepayParams);

            // 6. 선급금 라인 업데이트 (정산 금액)
            prepayParams.put("SEQ_PAY_CERTF", detail.getSeqTrrSlp());
            prepayParams.put("APPLIED_AMT", detail.getOccurAmt());
            prepayParams.put("APPLIED_FRGN_AMT", detail.getFrgnCurrAmt());

            expenseRegistMapper.updatePrePayDetailApplied(prepayParams);

            // 7. 지출결의 헤더 업데이트 (총 정산 금액)
            java.util.Map<String, Object> invoiceParams = new java.util.HashMap<>();
            invoiceParams.put("MK_OFFICE_ID", detail.getMkOfficeId());
            invoiceParams.put("MK_DEPT_PAY_CERTF", detail.getMkDeptPayCertf());
            invoiceParams.put("MK_DATE_PAY_CERTF", detail.getMkDatePayCertf());
            invoiceParams.put("SER_PAY_CERTF", detail.getSerPayCertf());

            java.util.Map<String, Object> invoiceInfo = expenseRegistMapper.selectInvoiceTotalApplied(invoiceParams);

            java.math.BigDecimal invoiceAppliedAmt = (java.math.BigDecimal) invoiceInfo.get("TOTAL_APPLIED_AMT");
            java.math.BigDecimal invoiceAppliedFrgnAmt = (java.math.BigDecimal) invoiceInfo
                    .get("TOTAL_APPLIED_FRGN_AMT");

            invoiceParams.put("APPLIED_AMOUNT", invoiceAppliedAmt);
            invoiceParams.put("APPLIED_FRGN_AMOUNT", invoiceAppliedFrgnAmt);
            invoiceParams.put("VNDR_DEPT", detail.getInCode());

            expenseRegistMapper.updateInvoiceHderApplied(invoiceParams);
        }
    }

    /**
     * 선급금 정산 해제 (rowStatus = 'E', DR_CR_TYPE = 'C')
     * <p>
     * 선급금 정산 내역을 삭제하고 선급금 헤더/라인의 정산 금액을 재계산합니다.
     * 
     * @param detail    지출결의 상세 정보
     * @param header    지출결의 헤더 정보
     * @param paramData 파라미터 맵
     */
    private void processPrePaymentCancel(ExpenseRegistDetailResponse detail, ExpenseRegistHderResponse header,
            java.util.Map<String, Object> paramData) {

        String drCrType = detail.getDrCrType();

        // 대변(Credit)인 경우만 처리 (선급금 정산 해제)
        if ("C".equals(drCrType)) {
            // 1. 정산 내역 삭제 (ACPREPAY_APPLY)
            java.util.Map<String, Object> deleteParams = new java.util.HashMap<>();
            deleteParams.put("APPLY_OFFICE_ID", detail.getMkOfficeId());
            deleteParams.put("APPLY_DEPT_PAY_CERTF", detail.getMkDeptPayCertf());
            deleteParams.put("APPLY_DATE_PAY_CERTF", detail.getMkDatePayCertf());
            deleteParams.put("APPLY_SER_PAY_CERTF", detail.getSerPayCertf());
            deleteParams.put("APPLY_SEQ_PAY_CERTF", detail.getSeqPayCertf());

            expenseRegistMapper.deletePrePayApply(deleteParams);

            // 2. 선급금 헤더의 총 정산 금액 재조회
            java.util.Map<String, Object> prepayParams = new java.util.HashMap<>();
            prepayParams.put("MK_OFFICE_ID", detail.getBltOfficeIdTrr());
            prepayParams.put("MK_DEPT_PAY_CERTF", detail.getBltDeptTrrSlp());
            prepayParams.put("MK_DATE_PAY_CERTF", detail.getBltDateTrrSlp());
            prepayParams.put("SER_PAY_CERTF", detail.getSerTrrSlp());

            java.util.Map<String, Object> prepayInfo = expenseRegistMapper.selectPrePayTotalApplied(prepayParams);

            java.math.BigDecimal totalAppliedAmt = (java.math.BigDecimal) prepayInfo.get("TOTAL_APPLIED_AMT");
            java.math.BigDecimal totalAppliedFrgnAmt = (java.math.BigDecimal) prepayInfo.get("TOTAL_APPLIED_FRGN_AMT");
            java.math.BigDecimal reqAmt = (java.math.BigDecimal) prepayInfo.get("REQ_AMT");
            java.math.BigDecimal frgnCurrAmt = (java.math.BigDecimal) prepayInfo.get("FRGN_CURR_AMT");
            String currUnit = (String) prepayInfo.get("CURR_UNIT");

            // 3. 정산 완료 여부 재판단
            String prepayComplete = "N";
            java.math.BigDecimal janAmt = java.math.BigDecimal.ZERO;

            if (currUnit != null && currUnit.equals(header.getCurrUnit())) {
                janAmt = reqAmt.subtract(totalAppliedAmt);
            } else {
                janAmt = frgnCurrAmt.subtract(totalAppliedFrgnAmt);
            }

            if (janAmt.compareTo(java.math.BigDecimal.ZERO) == 0) {
                prepayComplete = "Y";
            }

            // 4. 선급금 헤더 업데이트 (총 정산 금액, 정산 완료 상태)
            prepayParams.put("APPLIED_AMOUNT", totalAppliedAmt);
            prepayParams.put("APPLIED_FRGN_AMOUNT", totalAppliedFrgnAmt);
            prepayParams.put("PREPAY_COMPLETE", prepayComplete);

            expenseRegistMapper.updatePrePayHderApplied(prepayParams);

            // 5. 선급금 라인 업데이트 (정산 금액 재계산)
            prepayParams.put("SEQ_PAY_CERTF", detail.getSeqTrrSlp());

            java.util.Map<String, Object> detailApplied = expenseRegistMapper.selectPrePayDetailApplied(prepayParams);

            java.math.BigDecimal detailAppliedAmt = (java.math.BigDecimal) detailApplied.get("APPLIED_AMT");
            java.math.BigDecimal detailAppliedFrgnAmt = (java.math.BigDecimal) detailApplied.get("APPLIED_FRGN_AMT");

            prepayParams.put("APPLIED_AMT", detailAppliedAmt);
            prepayParams.put("APPLIED_FRGN_AMT", detailAppliedFrgnAmt);

            expenseRegistMapper.updatePrePayDetailApplied(prepayParams);

            // 6. 지출결의 헤더 업데이트 (총 정산 금액 재계산)
            java.util.Map<String, Object> invoiceParams = new java.util.HashMap<>();
            invoiceParams.put("MK_OFFICE_ID", detail.getMkOfficeId());
            invoiceParams.put("MK_DEPT_PAY_CERTF", detail.getMkDeptPayCertf());
            invoiceParams.put("MK_DATE_PAY_CERTF", detail.getMkDatePayCertf());
            invoiceParams.put("SER_PAY_CERTF", detail.getSerPayCertf());

            java.util.Map<String, Object> invoiceInfo = expenseRegistMapper.selectInvoiceTotalApplied(invoiceParams);

            java.math.BigDecimal invoiceAppliedAmt = (java.math.BigDecimal) invoiceInfo.get("TOTAL_APPLIED_AMT");
            java.math.BigDecimal invoiceAppliedFrgnAmt = (java.math.BigDecimal) invoiceInfo
                    .get("TOTAL_APPLIED_FRGN_AMT");

            invoiceParams.put("APPLIED_AMOUNT", invoiceAppliedAmt);
            invoiceParams.put("APPLIED_FRGN_AMOUNT", invoiceAppliedFrgnAmt);

            expenseRegistMapper.updateInvoiceHderApplied(invoiceParams);
        }
    }

    /**
     * 지출결의 등록 삭제
     * <p>
     * 지출결의 헤더, 상세, 부가세 정보를 모두 삭제합니다.
     * 삭제 전 헤더 및 상세 정보를 HISTORY 테이블에 백업합니다.
     * 삭제 순서: 부가세 → 상세 히스토리 백업 → 상세 삭제 → 헤더 히스토리 백업 → 헤더 삭제
     * 
     * @param request 지출결의 등록 검색 조건 (삭제 대상 식별)
     */
    @Transactional
    public void deleteExpenseRegist(ExpenseRegistSrchRequest request) {
        // 0. 삭제 대상 조회 및 검증
        setCurrencyParams(request);
        ExpenseRegistHderResponse header = expenseRegistMapper.selectExpenseRegistHder(request);
        if (header == null) {
            throw new RuntimeException("삭제할 전표가 존재하지 않습니다.");
        }

        // 상태 검증 (승인, 지급, 전기 여부 체크)
        validateStatus(header);

        // [추가] 상세 내역 조회 후 외부 연동(PO/입고/카드 등) 해제 처리
        List<ExpenseRegistDetailResponse> details = expenseRegistMapper.selectExpenseRegistDetailList(request);
        if (details != null) {
            for (ExpenseRegistDetailResponse detail : details) {
                processMatchingOptionUnlink(detail, header);
            }
        }

        // 1. 부가세 삭제
        expenseRegistMapper.deleteExpenseRegistVat(request);

        // 2. 상세 히스토리 백업 (삭제 전)
        expenseRegistMapper.insertExpenseRegistDetailHistory(request);

        // 3. 상세 삭제
        expenseRegistMapper.deleteExpenseRegistDetail(request);

        // 4. 헤더 히스토리 백업 (삭제 전)
        expenseRegistMapper.insertExpenseRegistHderHistory(request);

        // 5. 헤더 삭제
        expenseRegistMapper.deleteExpenseRegistHder(request);
    }

    /**
     * 통화 파라미터 설정
     * <p>
     * MyBatis 쿼리에서 사용하는 통화 관련 파라미터를 설정합니다.
     * 기본 통화는 KRW(원화)로 설정됩니다.
     * 
     * @param request 지출결의 검색 조건
     */
    private void setCurrencyParams(ExpenseRegistSrchRequest request) {
        // 기준 통화 (KRW)
        if (request.getGCurr() == null) {
            request.setGCurr("KRW");
        }
        if (request.getGCurrDeci() == null) {
            request.setGCurrDeci(0); // 원화는 소수점 없음
        }
        if (request.getGCurrFormat() == null) {
            request.setGCurrFormat("#,##0");
        }
        // 거래 통화 (기본값은 기준 통화와 동일)
        if (request.getECurr() == null) {
            request.setECurr(request.getGCurr());
        }
    }

    /**
     * 저장 요청 유효성 검증 (구시스템 wf_check_head 로직 기반)
     * 
     * @param request 저장 요청 데이터
     */
    private void validateSaveRequest(ExpenseRegistSaveRequest request) {
        ExpenseRegistHderResponse header = request.getHeader();
        List < ExpenseRegistDetailResponse> details = request.getDetails();

        // 1. 필수 항목 검증
        validateRequiredFields(header, details);

    }

    /**
     * 필수 항목 검증
     * 
     * @param header  헤더 정보
     * @param details 상세 정보 목록
     */
    private void validateRequiredFields(ExpenseRegistHderResponse header,
            List\u003cExpenseRegistDetailResponse\u003e details) {
        // 헤더 필수 항목 검증
        if (header == null) {
            throw new RuntimeException("헤더 정보가 없습니다.");
        }

        if (header.getReqPer() == null || header.getReqPer().isEmpty()) {
            throw new RuntimeException("청구자를 입력하세요.");
        }

        if (header.getCustNo() == null || header.getCustNo().isEmpty()) {
            throw new RuntimeException("거래처를 선택하세요.");
        }

        if (header.getCurrUnit() == null || header.getCurrUnit().isEmpty()) {
            throw new RuntimeException("통화를 선택하세요.");
        }

        if (header.getPssnDept() == null || header.getPssnDept().isEmpty()) {
            throw new RuntimeException("귀속부서를 입력하세요.");
        }

        if (header.getGlDate() == null || header.getGlDate().isEmpty()) {
            throw new RuntimeException("회계일자를 입력하세요.");
        }

        if (header.getCstPayMthd() == null || header.getCstPayMthd().isEmpty()) {
            throw new RuntimeException("지급방법을 선택하세요.");
        }

        // 상세 필수 항목 검증
        if (details == null || details.isEmpty()) {
            throw new RuntimeException("상세 내역을 입력하세요.");
        }

        for (int i = 0; i\u003cdetails.size(); i++) {
            ExpenseRegistDetailResponse detail = details.get(i);
            int lineNo = i + 1;

            if (detail.getAccCode() == null || detail.getAccCode().isEmpty()) {
                throw new RuntimeException(lineNo + "번 라인: 계정코드를 입력하세요.");
            }

            if (detail.getOccurAmt() == null) {
                throw new RuntimeException(lineNo + "번 라인: 금액을 입력하세요.");
            }

            if (detail.getPssnDept() == null || detail.getPssnDept().isEmpty()) {
                throw new RuntimeException(lineNo + "번 라인: 귀속부서를 입력하세요.");
            }

            if (detail.getDrCrType() == null || detail.getDrCrType().isEmpty()) {
                throw new RuntimeException(lineNo + "번 라인: 차대구분을 선택하세요.");
            }
        }
    }

    /**
     * 전표 상태 검증
     * 
     * 주의: 이 메서드는 구시스템의 저장 로직(wf_check_head)에는 포함되지 않음
     * 삭제나 승인 등 다른 시점에 필요할 수 있어 주석으로 보존 -> 삭제 시점에 활용됨
     * 
     * @param header 헤더 정보
     */
    private void validateStatus(ExpenseRegistHderResponse header) {
        // 신규 생성인 경우 검증 불필요
        if (header.getInvoiceId() == null || header.getInvoiceId().isEmpty()) {
            return;
        }

        // 기존 데이터 조회
        ExpenseRegistSrchRequest srch = new ExpenseRegistSrchRequest();
        srch.setOfficeId(header.getMkOfficeId());
        srch.setDeptPayCertf(header.getMkDeptPayCertf());
        srch.setDatePayCertf(header.getMkDatePayCertf());
        srch.setSerPayCertf(header.getSerPayCertf());

        ExpenseRegistHderResponse existing = expenseRegistMapper.selectExpenseRegistHder(srch);

        if (existing == null) {
            return;
        }

        // 승인된 전표는 수정 불가
        if ("APPROVED".equals(existing.getStatus()) || "A".equals(existing.getAppStatus())
                || "A1".equals(existing.getStatus())) {
            throw new RuntimeException("승인된 전표는 삭제/수정할 수 없습니다.");
        }

        // 지급완료된 전표는 수정 불가
        if ("PAID".equals(existing.getStatus())) {
            throw new RuntimeException("지급완료된 전표는 삭제/수정할 수 없습니다.");
        }

        // 전기된 전표는 수정 불가
        if (existing.getGlSlipNo() != null\u0026\u0026!existing.getGlSlipNo().isEmpty()) {
            throw new RuntimeException("전기된 전표는 삭제/수정할 수 없습니다.");
        }
    }

    /**
     * 지출결의 승인 상신 (시뮬레이션)
     * <p>
     * 지출결의 건에 대해 결재를 상신합니다.
     * 현재는 시뮬레이션으로 상태만 업데이트하며, 실제 결재 시스템 연동은 추후 구현 예정입니다.
     * 
     * @param request 지출결의 승인 요청 정보
     */
    @Transactional
    public void approveExpenseRegist(ExpenseRegistConfmRequest request) {
        log.info("지출결의 승인 상신 시작: officeId={}, deptPayCertf={}, datePayCertf={}, serPayCertf={}",
                request.getOfficeId(), request.getDeptPayCertf(), request.getDatePayCertf(), request.getSerPayCertf());

        String userId = securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");

        // 검색 조건 생성
        ExpenseRegistSrchRequest srchRequest = new ExpenseRegistSrchRequest();
        srchRequest.setOfficeId(request.getOfficeId());
        srchRequest.setDeptPayCertf(request.getDeptPayCertf());
        srchRequest.setDatePayCertf(request.getDatePayCertf());
        srchRequest.setSerPayCertf(request.getSerPayCertf());

        // 1. 헤더 정보 조회
        ExpenseRegistHderResponse header = expenseRegistMapper.selectExpenseRegistHder(srchRequest);
        if (header == null) {
            throw new RuntimeException("승인할 지출결의 정보를 찾을 수 없습니다.");
        }

        // 2. 결재 상태 검증 (2: 진행중, 3: 완료)
        String edimStatus = header.getAppStatus(); // selectExpenseRegistHder에서 GW.CD_STATUS AS appStatus로 조회됨
        if ("2".equals(edimStatus) || "3".equals(edimStatus)) {
            throw new RuntimeException("이미 결재 진행 중이거나 완료된 전표입니다.");
        }

        // 3. DOC_ID 생성 (기존 DOC_ID가 없으면 invoiceId 사용)
        String docId = header.getDocId();
        if (docId == null || docId.isEmpty()) {
            docId = header.getInvoiceId();
        }

        // 4. 승인 정보 업데이트 (DOC_ID, WRK_DATE 등)
        java.util.Map<String, Object> approvalParams = new java.util.HashMap<>();
        approvalParams.put("officeId", request.getOfficeId());
        approvalParams.put("deptPayCertf", request.getDeptPayCertf());
        approvalParams.put("datePayCertf", request.getDatePayCertf());
        approvalParams.put("serPayCertf", request.getSerPayCertf());
        approvalParams.put("docId", docId);
        approvalParams.put("userId", userId);

        expenseRegistMapper.updateExpenseApproval(approvalParams);

        // 5. 전표 상태 업데이트 (APPROVED)
        java.util.Map<String, Object> statusParams = new java.util.HashMap<>();
        statusParams.put("mkOfficeId", request.getOfficeId());
        statusParams.put("mkDeptPayCertf", request.getDeptPayCertf());
        statusParams.put("mkDatePayCertf", request.getDatePayCertf());
        statusParams.put("serPayCertf", request.getSerPayCertf());
        statusParams.put("status", "APPROVED"); // 전표 상태
        statusParams.put("userId", userId);

        expenseRegistMapper.updateExpenseApprovalStatus(statusParams);

        // 6. 전자결재 상태 테이블(EDIM200T) 동기화
        java.util.Map<String, Object> edimParams = new java.util.HashMap<>();
        edimParams.put("docId", docId);
        edimParams.put("edimStatus", "3"); // 상신 완료 (시뮬레이션상 완료 처리)

        String titleDate = header.getMkDatePayCertf() != null ? header.getMkDatePayCertf() : "";
        if (titleDate.length() == 8) {
            titleDate = titleDate.substring(0, 4) + "-" + titleDate.substring(4, 6) + "-" + titleDate.substring(6, 8);
        }
        String dsTitle = "지출결의 : " + titleDate + "_" + (header.getCustName() != null ? header.getCustName() : "");
        edimParams.put("dsTitle", dsTitle);
        edimParams.put("userId", userId);
        edimParams.put("nmWriter", header.getReqPerTxt() != null ? header.getReqPerTxt() : userId);
        edimParams.put("cdDept", header.getMkDeptPayCertf());
        edimParams.put("nmDept",
                header.getRepDeptName() != null ? header.getRepDeptName() : header.getMkDeptPayCertf());

        expenseRegistMapper.mergeEdimStatus(edimParams);

        log.info("지출결의 승인 상신 완료: invoiceId={}, docId={}", header.getInvoiceId(), docId);
    }

    /**
     * 지출결의 승인 취소 (시뮬레이션)
     * <p>
     * 지출결의 건에 대해 결재 승인을 취소합니다.
     * 현재는 시뮬레이션으로 상태만 업데이트하며, 실제 결재 시스템 연동은 추후 구현 예정입니다.
     * 
     * @param request 지출결의 승인 취소 요청 정보
     */
    @Transactional
    public void cancelApproveExpenseRegist(ExpenseRegistConfmRequest request) {
        log.info("지출결의 승인 취소 시작: officeId={}, deptPayCertf={}, datePayCertf={}, serPayCertf={}",
                request.getOfficeId(), request.getDeptPayCertf(), request.getDatePayCertf(), request.getSerPayCertf());

        String userId = securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");

        // 검색 조건 생성
        ExpenseRegistSrchRequest srchRequest = new ExpenseRegistSrchRequest();
        srchRequest.setOfficeId(request.getOfficeId());
        srchRequest.setDeptPayCertf(request.getDeptPayCertf());
        srchRequest.setDatePayCertf(request.getDatePayCertf());
        srchRequest.setSerPayCertf(request.getSerPayCertf());

        // 헤더 정보 조회
        ExpenseRegistHderResponse header = expenseRegistMapper.selectExpenseRegistHder(srchRequest);
        if (header == null) {
            throw new RuntimeException("승인 취소할 지출결의 정보를 찾을 수 없습니다.");
        }

        // 상태 검증 (승인되지 않은 경우)
        String edimStatus = header.getAppStatus();
        if (!"3".equals(edimStatus) && !"APPROVED".equals(header.getStatus())) {
            throw new RuntimeException("승인되지 않은 전표는 취소할 수 없습니다.");
        }

        // 1. 승인 취소 정보 업데이트 (WRK_DATE 등)
        java.util.Map<String, Object> cancelParams = new java.util.HashMap<>();
        cancelParams.put("officeId", request.getOfficeId());
        cancelParams.put("deptPayCertf", request.getDeptPayCertf());
        cancelParams.put("datePayCertf", request.getDatePayCertf());
        cancelParams.put("serPayCertf", request.getSerPayCertf());
        cancelParams.put("userId", userId);

        expenseRegistMapper.updateExpenseCancelApproval(cancelParams);

        // 2. 전표 상태 업데이트 (DRAFT)
        java.util.Map<String, Object> statusParams = new java.util.HashMap<>();
        statusParams.put("mkOfficeId", request.getOfficeId());
        statusParams.put("mkDeptPayCertf", request.getDeptPayCertf());
        statusParams.put("mkDatePayCertf", request.getDatePayCertf());
        statusParams.put("serPayCertf", request.getSerPayCertf());
        statusParams.put("status", "DRAFT"); // 작성중 상태
        statusParams.put("userId", userId);

        expenseRegistMapper.updateExpenseApprovalStatus(statusParams);

        // 3. 전자결재 상태 테이블(EDIM200T) 동기화
        if (header.getDocId() != null && !header.getDocId().isEmpty()) {
            java.util.Map<String, Object> edimParams = new java.util.HashMap<>();
            edimParams.put("docId", header.getDocId());
            edimParams.put("edimStatus", "1"); // 작성중(상신전)으로 변경
            edimParams.put("dsTitle", "지출결의(취소) : " + header.getMkDatePayCertf());
            edimParams.put("userId", userId);
            edimParams.put("nmWriter", header.getReqPerTxt() != null ? header.getReqPerTxt() : userId);
            edimParams.put("cdDept", header.getMkDeptPayCertf());
            edimParams.put("nmDept",
                    header.getRepDeptName() != null ? header.getRepDeptName() : header.getMkDeptPayCertf());

            expenseRegistMapper.mergeEdimStatus(edimParams);
        }

        log.info("지출결의 승인 취소 완료: invoiceId={}", header.getInvoiceId());
    }

    /**
     * 지출결의 메일 발송
     * 프로시저 P_ONERP_SENDMAIL_PKG.AP_INVOICE_NOTICE 로직 참조
     */
    @Transactional(readOnly = true)
    public void sendExpenseEmail(ExpenseRegistSrchRequest request) {
        try {
            // 1. 헤더 정보 조회
            ExpenseRegistHderResponse header = expenseRegistMapper.selectExpenseRegistHder(request);
            if (header == null) {
                throw new RuntimeException("메일 발송 대상 데이터를 찾을 수 없습니다.");
            }

            // 2. 수신자 이메일 조회
            String toEmail = header.getReqPer() + "@ocise.co.kr";

            // 3. 메일 제목 및 본문 생성
            String subject = "지급현황(Invoice) 확인 공지";
            String htmlContent = buildEmailContent(header);

            // 4. 메일 발송
            emailService.sendHtmlEmail(toEmail, subject, htmlContent);

            log.info("지출결의 메일 발송 완료: invoiceId={}, toEmail={}", header.getInvoiceId(), toEmail);

        } catch (Exception e) {
            log.error("지출결의 메일 발송 실패: {}", e.getMessage(), e);
            throw new RuntimeException("메일 발송 중 오류가 발생했습니다: " + e.getMessage());
        }
    }

    /**
     * 메일 본문 생성 (프로시저 형식)
     */
    private String buildEmailContent(ExpenseRegistHderResponse header) {
        String invoiceNo = header.getInvoiceNo() != null ? header.getInvoiceNo() : "";
        String glDate = header.getGlDate();
        String year = "";
        String month = "";

        if (glDate != null && glDate.length() >= 6) {
            year = glDate.substring(0, 4);
            month = glDate.substring(4, 6);
        }

        StringBuilder html = new StringBuilder();
        html.append("<html><body><br>");
        html.append("<tr>");
        html.append("<td height=30 align=left><font size=3>");
        html.append(year).append("년 ").append(month).append("월 Invoice 번호 ");
        html.append(invoiceNo).append("이 발행되었습니다.<br>");
        html.append("IPS(전자구매사이트)에 접속하시고 지급현황(Invoice)을 확인하시어 세금계산서를 발행해 주시길 바랍니다.");
        html.append("</font></td><br>");
        html.append("</tr>");
        html.append("</body></html>");

        return html.toString();
    }

    /**
     * 거래처 계좌 등록 개수 확인
     * <p>
     * 거래처에 등록된 계좌 개수를 조회합니다.
     * 
     * @param officeId 사업장 ID
     * @param custNo   거래처 번호
     * @return 계좌 등록 개수
     */
    public int getCustomerAccountCount(String officeId, String custNo) {
        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("officeId", officeId);
        params.put("custNo", custNo);
        return expenseRegistMapper.selectCustomerAccountCount(params);
    }

    /**
     * IFRS 계정 유형 조회
     * <p>
     * 지정된 계정 코드의 IFRS 계정 유형을 조회합니다.
     * 
     * @param officeId  사업장 ID
     * @param crAccount 계정 코드
     * @return IFRS 계정 유형 (LS_ACC_TYPE)
     */
    public String selectGetIfrsAcntType(String officeId, String crAccount) {
        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("officeId", officeId);
        params.put("crAccount", crAccount);
        java.util.Map<String, Object> result = expenseRegistMapper.selectGetIfrsAcntType(params);
        return result != null ? (String) result.get("LS_ACC_TYPE") : null;
    }

    /**
     * 
     * 지출결의 취소 정보 체크
     * 
     * @param invoiceId 송장 ID
     * @return 취소 가능 여부 플래그
     */
    public ExpenseCheckCancelResponse checkCancelData(String invoiceId) {
        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("AS_INVOICE_ID", invoiceId);
        return expenseRegistMapper.selectCheckCancelData(params);
    }
}
