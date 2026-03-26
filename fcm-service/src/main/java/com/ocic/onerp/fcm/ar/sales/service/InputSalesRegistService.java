/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistService.java (fcm-service)
 * 설명        : 입력매출 등록 서비스
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ar.sales.constants.SalesConstants;
import com.ocic.onerp.fcm.ar.sales.constants.SalesRemType;
import com.ocic.onerp.fcm.ar.sales.constants.TransTypeMapper;
import com.ocic.onerp.fcm.ar.sales.dto.accounting.GlInterfaceDto;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistCreditRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistCreditDeleteRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistDetailRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistHeaderRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistSaveRequest;
import com.ocic.onerp.fcm.ar.sales.dto.request.InputSalesRegistSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.*;
import com.ocic.onerp.fcm.ar.sales.mapper.InputSalesRegistMapper;
import com.ocic.onerp.fcm.gl.intrfc.dto.request.GlInterfaceImportRequest;
import com.ocic.onerp.fcm.gl.intrfc.dto.response.GlInterfaceResultResponse;
import com.ocic.onerp.fcm.gl.intrfc.service.GlInterfaceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.StringJoiner;

@Slf4j
@Service
@RequiredArgsConstructor
public class InputSalesRegistService {

    private final InputSalesRegistMapper inputSelngRegistMapper;
    private final SecurityContextUtils securityContextUtils;
    private final TransTypeMapper transTypeMapper;
    private final GlInterfaceService glInterfaceService;

    /**
     * 매출 마스터 ID 시퀀스 조회 (신규 등록 시 사용)
     */
    @Transactional(readOnly = true)
    public Long selectSlsMstId() {
        return inputSelngRegistMapper.selectSlsMstId();
    }

    /**
     * 매출 헤더 조회 (AS-IS 호환)
     */
    @Transactional(readOnly = true)
    public InputSalesRegistHeaderResponse selectSalesHeader(Long asSlsMstId, String asOfficeId,
            String asGCurr, Integer asGCurrDeci, String asGCurrFormat) {
        if (asSlsMstId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID가 필요합니다.");
        }

        // Request 객체 생성
        InputSalesRegistSrchRequest request = new InputSalesRegistSrchRequest();
        request.setAsSlsMstId(asSlsMstId);
        request.setAsOfficeId(asOfficeId);
        request.setAsGCurr(asGCurr);
        request.setAsGCurrDeci(asGCurrDeci);
        request.setAsGCurrFormat(asGCurrFormat);

        return inputSelngRegistMapper.selectSalesHeader(request);
    }

    /**
     * 매출 상세 목록 조회 (AS-IS 호환)
     */
    @Transactional(readOnly = true)
    public List<InputSalesRegistDetailResponse> selectSalesDetailList(Long asSlsMstId, String asOfficeId,
            String asGCurr, Integer asGCurrDeci, String asGCurrFormat) {
        if (asSlsMstId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID가 필요합니다.");
        }

        // Request 객체 생성
        InputSalesRegistSrchRequest request = new InputSalesRegistSrchRequest();
        request.setAsSlsMstId(asSlsMstId);
        request.setAsOfficeId(asOfficeId);
        request.setAsGCurr(asGCurr);
        request.setAsGCurrDeci(asGCurrDeci);
        request.setAsGCurrFormat(asGCurrFormat);

        return inputSelngRegistMapper.selectSalesDetailList(request);
    }

    /**
     * 매출 헤더+상세 통합 조회
     */
    @Transactional(readOnly = true)
    public InputSalesRegistHeaderDetailResponse selectSalesHeaderDetail(Long asSlsMstId, String asOfficeId,
            String asGCurr, Integer asGCurrDeci, String asGCurrFormat) {
        InputSalesRegistHeaderResponse header = selectSalesHeader(
                asSlsMstId, asOfficeId, asGCurr, asGCurrDeci, asGCurrFormat);
        if (header == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 정보를 찾을 수 없습니다.");
        }

        List<InputSalesRegistDetailResponse> detailList = selectSalesDetailList(
                asSlsMstId, asOfficeId, asGCurr, asGCurrDeci, asGCurrFormat);

        InputSalesRegistHeaderDetailResponse response = new InputSalesRegistHeaderDetailResponse();
        response.setHeader(header);
        response.setDetailList(detailList != null ? detailList : List.of());
        return response;
    }

    /**
     * 매출 저장 (신규/수정/삭제) - AS-IS와 동일하게 재구현
     * AS-IS: saveHeaderDetail (batchMasterDetail 사용)
     * - Header 1건 처리 (C/U/D)
     * - Detail N건 처리 (C/U/D)
     * - Detail INSERT 시 parent의 SLS_MST_ID 자동 설정
     * - 검증 없음 (프론트엔드에서 처리)
     */
    @Transactional
    public Long saveSales(InputSalesRegistSaveRequest request) {
        String currentUser = getCurrentUser();
        InputSalesRegistHeaderRequest header = request.getHeader();
        List<InputSalesRegistDetailRequest> detailList = request.getDetailList();

        // 감사 정보 설정
        header.setLastUpdatedBy(currentUser);
        header.setUserId(currentUser);
        header.setProgramId("InputSalesRegist");
        header.setTerminalId("LOCAL");

        // 1. Header 처리
        if ("C".equals(header.getRowStatus())) {
            header.setCreatedBy(currentUser);
            inputSelngRegistMapper.insertSalesHeader(header);
        } else if ("U".equals(header.getRowStatus())) {
            inputSelngRegistMapper.updateSalesHeader(header);
        } else if ("D".equals(header.getRowStatus())) {
            inputSelngRegistMapper.deleteSalesHeader(header.getSlsMstId());
            return header.getSlsMstId();
        }

        // 2. Detail 처리
        if (detailList != null && !detailList.isEmpty()) {
            for (InputSalesRegistDetailRequest detail : detailList) {
                // Detail에 Header의 SLS_MST_ID 설정 (AS-IS와 동일)
                detail.setSlsMstId(header.getSlsMstId());
                detail.setLastUpdatedBy(currentUser);
                detail.setProgramId("InputSalesRegist");
                detail.setTerminalId("LOCAL");

                if ("C".equals(detail.getRowStatus())) {
                    detail.setSlsDtlId(inputSelngRegistMapper.selectSlsDtlId());
                    detail.setCreatedBy(currentUser);
                    inputSelngRegistMapper.insertSalesDetail(detail);
                } else if ("U".equals(detail.getRowStatus())) {
                    inputSelngRegistMapper.updateSalesDetail(detail);
                } else if ("D".equals(detail.getRowStatus())) {
                    inputSelngRegistMapper.deleteSalesDetail(detail.getSlsMstId(), detail.getSlsDtlId());
                }
            }
        }

        return header.getSlsMstId();
    }

    /**
     * 매출 확정
     */
    @Transactional
    public void completeSales(Long slsMstId) {
        if (slsMstId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID가 필요합니다.");
        }

        String currentUser = getCurrentUser();

        InputSalesRegistHeaderResponse header = inputSelngRegistMapper.selectSalesHeader(createSearchRequest(slsMstId));
        if (header == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 정보를 찾을 수 없습니다.");
        }

        // 기존 전표가 있으면 삭제 (POST 여부 확인)
        deleteSlipIfExists(header.getAccSlpId(), header.getOfficeId());

        // 전표 생성
        createAccountingSlip(slsMstId);

        int result = inputSelngRegistMapper.updateSalesComplete(slsMstId, "Y", currentUser);
        if (result == 0) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 정보를 찾을 수 없습니다.");
        }
    }

    /**
     * 매출 확정 취소
     */
    @Transactional
    public void unCompleteSales(Long slsMstId) {
        if (slsMstId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID가 필요합니다.");
        }

        String currentUser = getCurrentUser();
        InputSalesRegistHeaderResponse header = inputSelngRegistMapper.selectSalesHeader(createSearchRequest(slsMstId));
        if (header == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 정보를 찾을 수 없습니다.");
        }

        deleteSlipIfExists(header.getAccSlpId(), header.getOfficeId());

        int result = inputSelngRegistMapper.resetSalesSlip(slsMstId, currentUser);
        if (result == 0) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 정보를 찾을 수 없습니다.");
        }
    }

    /**
     * 매출 복사
     * AS-IS: P_COPY_SALES_INV
     * - 원본 매출 기반 신규 매출 생성
     * - 초기화 필드: sls_mst_pre_id, sales_no, sales_type, complete, post_yn 등
     * - 회계일자 변경 → due_date 재계산
     * 
     * @return 신규 매출 ID 및 매출번호
     */
    @Transactional
    public InputSalesRegistCopyResponse copySales(Long slsMstId, String glDate) {
        if (slsMstId == null || glDate == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID와 회계일자가 필요합니다.");
        }

        String currentUser = getCurrentUser();
        String formattedGlDate = glDate.replace("-", "");

        // 1. 원본 헤더 조회
        InputSalesRegistHeaderResponse originalHeader = inputSelngRegistMapper
                .selectSalesHeader(createSearchRequest(slsMstId));
        if (originalHeader == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "복사할 매출 정보를 찾을 수 없습니다.");
        }

        // 2. 새로운 ID 채번
        Long newSlsMstId = inputSelngRegistMapper.selectSlsMstId();
        String newSalesNo = String.format(SalesConstants.SALES_NO_FORMAT, newSlsMstId);

        // 3. Due Date 재계산 (Function 활용)
        String newDueDate = inputSelngRegistMapper.selectDueDate(
                originalHeader.getOfficeId(),
                formattedGlDate,
                originalHeader.getPaymentTerms());

        // 4. 헤더 복사 생성
        InputSalesRegistHeaderRequest newHeader = new InputSalesRegistHeaderRequest();

        // 기본 정보 복사
        newHeader.setSlsMstId(newSlsMstId);
        newHeader.setOfficeId(originalHeader.getOfficeId());
        newHeader.setOrgId(originalHeader.getOrgId());
        newHeader.setCustno(originalHeader.getCustno());
        newHeader.setBillCustno(originalHeader.getBillCustno());
        newHeader.setPayCustno(originalHeader.getPayCustno());
        newHeader.setShipCustno(originalHeader.getShipCustno());

        // 금액 정보 복사
        newHeader.setRevenueAmt(originalHeader.getRevenueAmt());
        newHeader.setVatAmt(originalHeader.getVatAmt());
        newHeader.setReceivableAmt(originalHeader.getReceivableAmt());
        newHeader.setRevenueAmtKr(originalHeader.getRevenueAmtKr());
        newHeader.setVatAmtKr(originalHeader.getVatAmtKr());
        newHeader.setReceivableAmtKr(originalHeader.getReceivableAmtKr());

        // 환율 정보 복사
        newHeader.setCurr(originalHeader.getCurr());
        newHeader.setExRateType(originalHeader.getExRateType());
        newHeader.setExRate(originalHeader.getExRate());

        // 거래 정보 복사
        newHeader.setSalesPerson(originalHeader.getSalesPerson());
        newHeader.setSalesDept(originalHeader.getSalesDept());
        newHeader.setOrdType(originalHeader.getOrdType());
        newHeader.setOrdKind(originalHeader.getOrdKind());
        newHeader.setTransType(originalHeader.getTransType());
        newHeader.setRecAccCode(originalHeader.getRecAccCode());
        newHeader.setVatCode(originalHeader.getVatCode());
        newHeader.setPaymentTerms(originalHeader.getPaymentTerms());
        newHeader.setDisposalOrgId(originalHeader.getDisposalOrgId());
        newHeader.setDvs(originalHeader.getDvs());

        // 채널 정보 복사
        newHeader.setChannel1(originalHeader.getChannel1());
        newHeader.setChannel2(originalHeader.getChannel2());
        newHeader.setChannel3(originalHeader.getChannel3());

        // Attribute 복사
        newHeader.setAttribute1(originalHeader.getAttribute1());
        newHeader.setAttribute2(originalHeader.getAttribute2());
        newHeader.setAttribute3(originalHeader.getAttribute3());
        newHeader.setAttribute4(originalHeader.getAttribute4());
        newHeader.setAttribute5(originalHeader.getAttribute5());
        newHeader.setAttribute6(originalHeader.getAttribute6());
        newHeader.setAttribute7(originalHeader.getAttribute7());
        newHeader.setAttribute8(originalHeader.getAttribute8());
        newHeader.setAttribute9(originalHeader.getAttribute9());
        newHeader.setAttribute10(originalHeader.getAttribute10());

        newHeader.setOrdNo(originalHeader.getOrdNo());
        newHeader.setDescription(originalHeader.getDescription());

        // 초기화 필드
        newHeader.setSalesNo(newSalesNo);
        newHeader.setSalesType(SalesConstants.SALES_TYPE_MANUAL); // Manual
        newHeader.setInvoiceType(originalHeader.getInvoiceType());
        newHeader.setSalesDate(formattedGlDate);
        newHeader.setGlDate(formattedGlDate);
        newHeader.setDueDate(newDueDate);
        newHeader.setComplete(SalesConstants.COMPLETE_N); // 미확정
        newHeader.setSplitYn(SalesConstants.SPLIT_N);
        newHeader.setSlsMstPreId(-1L); // Pre 연결 해제

        // 감사 정보
        newHeader.setCreatedBy(currentUser);
        newHeader.setLastUpdatedBy(currentUser);
        newHeader.setProgramId(SalesConstants.PROGRAM_ID);
        newHeader.setTerminalId("LOCAL");

        inputSelngRegistMapper.insertSalesHeader(newHeader);
        log.info("매출 헤더 복사 완료 - 원본 ID: {}, 신규 ID: {}", slsMstId, newSlsMstId);

        // 5. 상세 복사
        List<InputSalesRegistDetailResponse> originalDetails = inputSelngRegistMapper
                .selectSalesDetailList(createSearchRequest(slsMstId));
        if (originalDetails != null && !originalDetails.isEmpty()) {
            for (InputSalesRegistDetailResponse originalDetail : originalDetails) {
                Long newSlsDtlId = inputSelngRegistMapper.selectSlsDtlId();

                InputSalesRegistDetailRequest newDetail = new InputSalesRegistDetailRequest();
                newDetail.setSlsDtlId(newSlsDtlId);
                newDetail.setSlsMstId(newSlsMstId);

                // 상세 정보 복사
                newDetail.setMatcode(originalDetail.getMatcode());
                newDetail.setItemUnit(originalDetail.getItemUnit());
                newDetail.setItemQty(originalDetail.getItemQty());
                newDetail.setCurr(originalDetail.getCurr());
                newDetail.setExRateType(originalDetail.getExRateType());
                newDetail.setExRate(originalDetail.getExRate());
                newDetail.setItemPrice(originalDetail.getItemPrice());
                newDetail.setItemAmt(originalDetail.getItemAmt());
                newDetail.setVatCode(originalDetail.getVatCode());
                newDetail.setVatAmt(originalDetail.getVatAmt());
                newDetail.setItemAmtKr(originalDetail.getItemAmtKr());
                newDetail.setVatAmtKr(originalDetail.getVatAmtKr());
                newDetail.setItemAcctCode(originalDetail.getItemAcctCode());
                newDetail.setVatAcctCode(originalDetail.getVatAcctCode());
                newDetail.setDescription(originalDetail.getDescription());
                newDetail.setDiscount(originalDetail.getDiscount());
                newDetail.setDiscountKr(originalDetail.getDiscountKr());
                newDetail.setDrCrType(originalDetail.getDrCrType());
                newDetail.setOrdNo(originalDetail.getOrdNo());
                newDetail.setOrdSeq(originalDetail.getOrdSeq());

                // Attribute 복사
                newDetail.setAttribute1(originalDetail.getAttribute1());
                newDetail.setAttribute2(originalDetail.getAttribute2());
                newDetail.setAttribute3(originalDetail.getAttribute3());
                newDetail.setAttribute4(originalDetail.getAttribute4());
                newDetail.setAttribute5(originalDetail.getAttribute5());
                newDetail.setAttribute6(originalDetail.getAttribute6());
                newDetail.setAttribute7(originalDetail.getAttribute7());
                newDetail.setAttribute8(originalDetail.getAttribute8());
                newDetail.setAttribute9(originalDetail.getAttribute9());
                newDetail.setAttribute10(originalDetail.getAttribute10());

                // 감사 정보
                newDetail.setCreatedBy(currentUser);
                newDetail.setLastUpdatedBy(currentUser);
                newDetail.setProgramId(SalesConstants.PROGRAM_ID);
                newDetail.setTerminalId("LOCAL");

                inputSelngRegistMapper.insertSalesDetail(newDetail);
            }
            log.info("매출 상세 복사 완료 - {} 건", originalDetails.size());
        }

        return InputSalesRegistCopyResponse.builder()
                .newSlsMstId(newSlsMstId)
                .newSalesNo(newSalesNo)
                .build();
    }

    /**
     * Credit (Reverse) 처리
     * AS-IS: P_CREDIT_SALES_INV
     * 
     * @param request Credit 처리 요청 정보
     * @return 신규 Credit 매출 ID 및 매출번호
     */
    @Transactional
    public InputSalesRegistCreditResponse processCreditSales(InputSalesRegistCreditRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Credit 요청 정보가 필요합니다.");
        }

        String currentUser = getCurrentUser();
        String formattedGlDate = request.getGlDate().replace("-", "");

        // 1. Enum 변환 (타입 안전)
        SalesRemType salesRemType = SalesRemType.fromCode(request.getSalesRemCode());

        // 2. 원본 매출 조회
        InputSalesRegistHeaderResponse original = inputSelngRegistMapper
                .selectSalesHeader(createSearchRequest(request.getSlsMstId()));
        if (original == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "원본 매출 정보를 찾을 수 없습니다.");
        }

        String baseCurr = "KRW";
        int baseCurrDeci = 0;

        // 3. 잔액 확인
        BigDecimal balance = original.getReceivableAmt().subtract(
                original.getReceiptAmt() != null ? original.getReceiptAmt() : BigDecimal.ZERO);
        if (balance.compareTo(BigDecimal.ZERO) <= 0) {
            throw new OnerpBizException(ErrorCode.DEFAULT_BIZ_ERROR, "더이상 차감할 잔액이 없습니다.");
        }

        // 4. 새 매출 ID 채번
        Long newSlsMstId = inputSelngRegistMapper.selectSlsMstId();
        String newSalesNo = String.format(SalesConstants.SALES_NO_FORMAT, newSlsMstId);

        // 5. Due Date 계산
        String newDueDate = inputSelngRegistMapper.selectDueDate(
                original.getOfficeId(),
                formattedGlDate,
                original.getPaymentTerms());

        // 6. Trans Type 결정 (하드코딩 없음!)
        String transType = salesRemType.isGiftCard()
                ? transTypeMapper.getGiftCardCreditType() // "반품내수-비용"
                : transTypeMapper.toCreditType(original.getTransType());

        // 7. Credit Master 생성
        InputSalesRegistHeaderRequest creditMaster = createCreditMaster(
                newSlsMstId, newSalesNo, original, formattedGlDate, newDueDate,
                request.getCreditLine(), request.getCreditTax(), transType,
                request.getSalesType(), request.getDocId(), currentUser, baseCurrDeci);
        inputSelngRegistMapper.insertSalesHeader(creditMaster);
        log.info("Credit 매출 헤더 생성 완료 - 원본 ID: {}, Credit ID: {}", request.getSlsMstId(), newSlsMstId);

        // 8. Credit Detail 생성 (분기)
        if (salesRemType.isGiftCard()) {
            createGiftCardDetail(newSlsMstId, request.getCreditLine(), request.getCreditTax(), salesRemType,
                    currentUser, baseCurrDeci);
        } else {
            createNormalCreditDetails(newSlsMstId, request.getSlsMstId(), request.getCreditLinePer(),
                    request.getCreditTaxPer(), currentUser, baseCurrDeci);
        }

        // 9. 금액 차이 보정
        adjustAmountDifference(newSlsMstId, request.getCreditLine(), request.getCreditTax(), currentUser, baseCurr,
                baseCurrDeci);

        // 10. Master 금액 재집계
        inputSelngRegistMapper.updateHeaderAmountsFromDetails(newSlsMstId);

        // 11. Apply 생성 (정산 테이블)
        Long applyId = createApply(original, creditMaster, request.getCreditLine(), request.getCreditTax(),
                formattedGlDate, currentUser);

        // 12. Credit Invoice에 Apply ID 기록
        Map<String, Object> attr9Params = new HashMap<>();
        attr9Params.put("slsMstId", newSlsMstId);
        attr9Params.put("applyId", String.valueOf(applyId));
        attr9Params.put("lastUpdatedBy", currentUser);
        inputSelngRegistMapper.updateHeaderAttribute9(attr9Params);

        // 13. 원본 Invoice Receipt 금액 업데이트
        inputSelngRegistMapper.updateHeaderReceiptAmounts(request.getSlsMstId());

        // 14. 조건부 전표 생성 및 확정
        if ("Y".equals(request.getAryn())) {
            // 회계전표 생성
            createAccountingSlip(newSlsMstId);

            // 매출 확정
            inputSelngRegistMapper.updateSalesComplete(newSlsMstId, SalesConstants.COMPLETE_Y, currentUser);

            // 출하 데이터 복원
            Map<String, Object> shipParams = new HashMap<>();
            shipParams.put("officeId", request.getOfficeId());
            shipParams.put("orgId", request.getOrgId());
            shipParams.put("oldDocId", request.getOldDocId());
            inputSelngRegistMapper.updateShipStatusToConfirmed(shipParams);

            log.info("Credit 매출 즉시 확정 완료 - ID: {}", newSlsMstId);
        }

        return InputSalesRegistCreditResponse.builder()
                .newSlsMstId(newSlsMstId)
                .newSalesNo(newSalesNo)
                .build();
    }

    /**
     * Credit 삭제
     */
    @Transactional
    public void deleteCredit(InputSalesRegistCreditDeleteRequest request) {
        if (request == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Credit 삭제 요청 정보가 필요합니다.");
        }

        Map<String, Object> applyInfo = inputSelngRegistMapper.selectApplyInfo(request.getApplyId());
        if (applyInfo == null || applyInfo.isEmpty()) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "적용 정보를 찾을 수 없습니다.");
        }

        Long slsMstId = ((Number) applyInfo.get("SLS_MST_ID")).longValue();
        Long accSlpId = applyInfo.get("SLP_HEADER_ID") != null
                ? ((Number) applyInfo.get("SLP_HEADER_ID")).longValue()
                : null;

        if (accSlpId != null) {
            inputSelngRegistMapper.deleteSlipLines(accSlpId);
            inputSelngRegistMapper.deleteSlipHeader(accSlpId);
        }

        inputSelngRegistMapper.deleteApplyById(request.getApplyId());

        String currentUser = getCurrentUser();
        inputSelngRegistMapper.updateReceiptAmountsForDeleteCredit(
                slsMstId,
                request.getCurrDeci(),
                request.getGCurrDeci(),
                request.getReceivableAmt(),
                request.getReceivableAmtKr(),
                currentUser);
    }

    /**
     * Credit Master 생성
     */
    private InputSalesRegistHeaderRequest createCreditMaster(
            Long newSlsMstId, String newSalesNo, InputSalesRegistHeaderResponse original,
            String glDate, String dueDate, BigDecimal creditLine, BigDecimal creditTax,
            String transType, String salesType, Long docId, String currentUser, int baseCurrDeci) {
        InputSalesRegistHeaderRequest master = new InputSalesRegistHeaderRequest();

        // 기본 정보 복사
        master.setSlsMstId(newSlsMstId);
        master.setSlsMstPreId(original.getSlsMstPreId()); // AS-IS 호환: 원본 Pre ID 복사
        master.setSalesNo(newSalesNo);
        master.setOfficeId(original.getOfficeId());
        master.setOrgId(original.getOrgId());
        master.setCustno(original.getCustno());
        master.setBillCustno(original.getBillCustno());
        master.setPayCustno(original.getPayCustno());
        master.setShipCustno(original.getShipCustno());

        // Credit 전용 설정
        master.setInvoiceType(SalesConstants.INVOICE_TYPE_CREDIT);
        master.setSalesType(salesType);
        master.setSalesDate(glDate);
        master.setGlDate(glDate);
        master.setDueDate(dueDate);
        master.setComplete(SalesConstants.COMPLETE_N);
        master.setSplitYn(SalesConstants.SPLIT_N);

        // 금액 (마이너스)
        master.setRevenueAmt(creditLine);
        master.setVatAmt(creditTax);
        master.setReceivableAmt(creditLine.add(creditTax));

        // 환율 적용 금액 계산 (AS-IS 완벽 호환)
        BigDecimal exRate = original.getExRate() != null ? original.getExRate() : BigDecimal.ONE;
        String baseCurr = "KRW";

        if (original.getCurr().equals(baseCurr)) {
            // KRW: 반올림 없이 그대로 사용 (AS-IS 방식)
            master.setRevenueAmtKr(creditLine);
            master.setVatAmtKr(creditTax);
            master.setReceivableAmtKr(creditLine.add(creditTax));
        } else {
            // 외화: f_roundup 방식 (UP) 적용 후 합산 (AS-IS 방식)
            master.setRevenueAmtKr(creditLine.multiply(exRate).setScale(0, RoundingMode.UP));
            master.setVatAmtKr(creditTax.multiply(exRate).setScale(0, RoundingMode.UP));
            master.setReceivableAmtKr(master.getRevenueAmtKr().add(master.getVatAmtKr()));
        }

        // Receipt 금액 (Credit은 즉시 적용)
        master.setReceiptAmt(creditLine.add(creditTax));
        master.setReceiptAmtKr(master.getReceivableAmtKr());

        // Trans Type (변환됨)
        master.setTransType(transType);

        // 기타 정보 복사
        master.setCurr(original.getCurr());
        master.setExRateType(original.getExRateType());
        master.setExRate(original.getExRate());
        master.setSalesPerson(original.getSalesPerson());
        master.setSalesDept(original.getSalesDept());
        master.setOrdType(original.getOrdType());
        master.setOrdKind(original.getOrdKind());
        master.setRecAccCode(original.getRecAccCode());
        master.setVatCode(original.getVatCode());
        master.setPaymentTerms(original.getPaymentTerms());
        master.setDisposalOrgId(original.getDisposalOrgId());
        master.setDvs(original.getDvs());
        master.setChannel1(original.getChannel1());
        master.setChannel2(original.getChannel2());
        master.setChannel3(original.getChannel3());

        // Description
        master.setDescription(original.getDescription() +
                "(" + original.getSalesNo() + ") Credit");

        // 결재 문서 ID
        if (docId != null) {
            master.setDocId(String.valueOf(docId));
        }

        // Attribute 복사
        master.setAttribute1(original.getAttribute1());
        master.setAttribute2(original.getAttribute2());
        master.setAttribute3(original.getAttribute3());
        master.setAttribute4(original.getAttribute4());
        master.setAttribute5(original.getAttribute5());
        master.setAttribute6(original.getAttribute6());
        master.setAttribute7(original.getAttribute7());
        master.setAttribute8(original.getAttribute8());

        // 감사 정보
        master.setCreatedBy(currentUser);
        master.setLastUpdatedBy(currentUser);
        master.setProgramId(SalesConstants.PROGRAM_ID);
        master.setTerminalId("LOCAL");

        return master;
    }

    /**
     * 상품권정산 Detail 생성
     */
    private void createGiftCardDetail(Long newSlsMstId, BigDecimal creditLine, BigDecimal creditTax,
            SalesRemType salesRemType, String currentUser, int baseCurrDeci) {
        Long newSlsDtlId = inputSelngRegistMapper.selectSlsDtlId();

        InputSalesRegistDetailRequest detail = new InputSalesRegistDetailRequest();
        detail.setSlsDtlId(newSlsDtlId);
        detail.setSlsMstId(newSlsMstId);

        // 상수 사용 (하드코딩 없음!)
        detail.setMatcode(SalesConstants.GIFT_CARD_ITEM_CODE); // "GIFT"
        detail.setItemQty(BigDecimal.valueOf(SalesConstants.GIFT_CARD_QUANTITY)); // -1
        detail.setVatCode(SalesConstants.GIFT_CARD_VAT_CODE); // "31"

        detail.setItemPrice(creditLine.negate());
        detail.setItemAmt(creditLine);
        detail.setVatAmt(creditTax);

        // 환율은 Master와 동일
        detail.setItemAmtKr(creditLine.setScale(baseCurrDeci, RoundingMode.HALF_UP));
        detail.setVatAmtKr(creditTax.setScale(baseCurrDeci, RoundingMode.HALF_UP));

        // Description에 Enum의 fullName 저장
        detail.setDescription(salesRemType.getFullName()); // "3.상품권정산"

        detail.setDrCrType("C");

        // 감사 정보
        detail.setCreatedBy(currentUser);
        detail.setLastUpdatedBy(currentUser);
        detail.setProgramId(SalesConstants.PROGRAM_ID);
        detail.setTerminalId("LOCAL");

        inputSelngRegistMapper.insertSalesDetail(detail);
        log.info("상품권정산 Detail 생성 완료");
    }

    /**
     * 일반 Credit Detail 생성
     */
    private void createNormalCreditDetails(Long newSlsMstId, Long originalSlsMstId,
            BigDecimal creditLinePer, BigDecimal creditTaxPer,
            String currentUser, int baseCurrDeci) {
        List<InputSalesRegistDetailResponse> originalDetails = inputSelngRegistMapper
                .selectSalesDetailList(createSearchRequest(originalSlsMstId));

        if (originalDetails == null || originalDetails.isEmpty()) {
            log.warn("원본 매출 상세가 없습니다 - 원본 ID: {}", originalSlsMstId);
            return;
        }

        BigDecimal linePer = creditLinePer.divide(BigDecimal.valueOf(100));
        BigDecimal taxPer = creditTaxPer.divide(BigDecimal.valueOf(100));

        for (InputSalesRegistDetailResponse origDtl : originalDetails) {
            Long newSlsDtlId = inputSelngRegistMapper.selectSlsDtlId();

            InputSalesRegistDetailRequest creditDtl = new InputSalesRegistDetailRequest();
            creditDtl.setSlsDtlId(newSlsDtlId);
            creditDtl.setSlsMstId(newSlsMstId);

            // 복사
            creditDtl.setMatcode(origDtl.getMatcode());
            creditDtl.setItemUnit(origDtl.getItemUnit());
            creditDtl.setCurr(origDtl.getCurr());
            creditDtl.setExRateType(origDtl.getExRateType());
            creditDtl.setExRate(origDtl.getExRate());
            creditDtl.setItemPrice(origDtl.getItemPrice());
            creditDtl.setVatCode(origDtl.getVatCode());
            creditDtl.setItemAcctCode(origDtl.getItemAcctCode());
            creditDtl.setVatAcctCode(origDtl.getVatAcctCode());
            creditDtl.setDescription(origDtl.getDescription());
            creditDtl.setDrCrType(origDtl.getDrCrType());
            creditDtl.setOrdNo(origDtl.getOrdNo());
            creditDtl.setOrdSeq(origDtl.getOrdSeq());

            // 비율 적용 + 마이너스
            creditDtl.setItemQty(origDtl.getItemQty().multiply(linePer).negate());
            creditDtl.setItemAmt(origDtl.getItemAmt().multiply(linePer).negate());
            creditDtl.setVatAmt(origDtl.getVatAmt().multiply(taxPer).negate());
            creditDtl.setItemAmtKr(origDtl.getItemAmtKr().multiply(linePer).negate()
                    .setScale(baseCurrDeci, RoundingMode.HALF_UP));
            creditDtl.setVatAmtKr(origDtl.getVatAmtKr().multiply(taxPer).negate()
                    .setScale(baseCurrDeci, RoundingMode.HALF_UP));

            // Attribute 복사
            creditDtl.setAttribute1(origDtl.getAttribute1());
            creditDtl.setAttribute2(origDtl.getAttribute2());
            creditDtl.setAttribute3(origDtl.getAttribute3());
            creditDtl.setAttribute4(origDtl.getAttribute4());
            creditDtl.setAttribute5(origDtl.getAttribute5());
            creditDtl.setAttribute6(origDtl.getAttribute6());
            creditDtl.setAttribute7(origDtl.getAttribute7());
            creditDtl.setAttribute8(origDtl.getAttribute8());

            // 감사 정보
            creditDtl.setCreatedBy(currentUser);
            creditDtl.setLastUpdatedBy(currentUser);
            creditDtl.setProgramId(SalesConstants.PROGRAM_ID);
            creditDtl.setTerminalId("LOCAL");

            inputSelngRegistMapper.insertSalesDetail(creditDtl);
        }

        log.info("일반 Credit Detail 생성 완료 - {} 건", originalDetails.size());
    }

    /**
     * 금액 차이 보정
     * Master와 Detail 합계 차이를 첫 번째 라인에 반영
     */
    private void adjustAmountDifference(Long slsMstId, BigDecimal creditLine, BigDecimal creditTax,
            String currentUser, String baseCurr, int baseCurrDeci) {
        // 1. Detail 합계 조회
        Map<String, Object> summary = inputSelngRegistMapper.selectDetailSummary(slsMstId);
        if (summary == null) {
            return;
        }

        BigDecimal totalItemAmt = (BigDecimal) summary.get("TOTAL_ITEM_AMT");
        BigDecimal totalVatAmt = (BigDecimal) summary.get("TOTAL_VAT_AMT");
        Long minSlsDtlId = ((Number) summary.get("MIN_SLS_DTL_ID")).longValue();

        // 2. 차이 계산
        BigDecimal itemDiff = creditLine.subtract(totalItemAmt != null ? totalItemAmt : BigDecimal.ZERO);
        BigDecimal taxDiff = creditTax.subtract(totalVatAmt != null ? totalVatAmt : BigDecimal.ZERO);

        // 3. 차이가 있으면 첫 번째 Detail에 반영
        if (itemDiff.compareTo(BigDecimal.ZERO) != 0 || taxDiff.compareTo(BigDecimal.ZERO) != 0) {
            Map<String, Object> params = new HashMap<>();
            params.put("slsDtlId", minSlsDtlId);
            params.put("itemDiff", itemDiff);
            params.put("taxDiff", taxDiff);
            params.put("baseCurr", baseCurr);
            params.put("baseCurrDeci", baseCurrDeci);
            params.put("lastUpdatedBy", currentUser);

            inputSelngRegistMapper.updateDetailAmountDifference(params);
            log.info("금액 차이 보정 완료 - Item: {}, Tax: {}", itemDiff, taxDiff);
        }
    }

    /**
     * Apply 생성 (Credit 정산)
     * 
     * @return Apply ID
     */
    private Long createApply(InputSalesRegistHeaderResponse original,
            InputSalesRegistHeaderRequest creditMaster,
            BigDecimal creditLine, BigDecimal creditTax,
            String glDate, String currentUser) {

        Long applyId = inputSelngRegistMapper.selectApplyId();

        Map<String, Object> applyParams = new HashMap<>();
        applyParams.put("applyId", applyId);
        applyParams.put("slsMstId", original.getSlsMstId()); // 원본 매출
        applyParams.put("salesNo", original.getSalesNo());

        // 날짜 정보
        applyParams.put("saleDate", original.getSalesDate());
        applyParams.put("receiptDate", glDate);
        applyParams.put("glDate", glDate);

        // 원본 매출 통화 정보
        applyParams.put("saleCurr", original.getCurr());
        applyParams.put("saleExType", original.getExRateType());
        applyParams.put("saleExRate", original.getExRate());

        // Credit 매출 통화 정보
        applyParams.put("receiptCurr", creditMaster.getCurr());
        applyParams.put("receiptExType", creditMaster.getExRateType());
        applyParams.put("receiptExRate", creditMaster.getExRate());

        // 금액 계산 (AS-IS 호환: 양수로 저장)
        BigDecimal totalCredit = creditLine.add(creditTax); // -18644694.5
        BigDecimal applyAmt = totalCredit.negate(); // 18644694.5 (양수)

        // KRW 계산 (AS-IS 방식: 통화가 같으면 합산 후 반올림)
        BigDecimal applyAmtKr;
        String baseCurr = "KRW"; // 기준통화

        if (original.getCurr().equals(baseCurr)) {
            // 기준통화와 같으면 합산 후 부호 반전
            applyAmtKr = totalCredit.negate(); // 18644694.5
        } else {
            // 외화인 경우: f_roundup 적용 후 합산 (AS-IS 로직)
            BigDecimal exRate = creditMaster.getExRate();
            BigDecimal lineKr = creditLine.multiply(exRate).setScale(0, RoundingMode.UP);
            BigDecimal taxKr = creditTax.multiply(exRate).setScale(0, RoundingMode.UP);
            applyAmtKr = lineKr.add(taxKr).negate(); // 양수
        }

        applyParams.put("applyAmt", applyAmt);
        applyParams.put("applyAmtKr", applyAmtKr);
        applyParams.put("allocatedReceiptAmt", applyAmt);
        applyParams.put("allocatedReceiptAmtKr", applyAmtKr);
        applyParams.put("applyEvaluAmtKr", applyAmtKr);

        // 환차손익 계산 (AS-IS 호환)
        BigDecimal gainLossAmt = original.getReceivableAmtKr().subtract(applyAmtKr);
        applyParams.put("gainLossAmt", gainLossAmt);
        applyParams.put("evaluGainLossAmt", gainLossAmt);

        // 원본 채권 금액
        applyParams.put("salesApplyAmtKr", original.getReceivableAmtKr());

        // 거래처 정보
        applyParams.put("billCustno", original.getBillCustno());
        applyParams.put("payCustno", original.getPayCustno());

        // 감사 정보
        applyParams.put("userId", currentUser);
        applyParams.put("createdBy", currentUser);
        applyParams.put("lastUpdatedBy", currentUser);
        applyParams.put("programId", SalesConstants.PROGRAM_ID);
        applyParams.put("terminalId", "LOCAL");
        applyParams.put("evaluExRate", creditMaster.getExRate());

        inputSelngRegistMapper.insertApply(applyParams);
        log.info("Apply 정보 생성 완료 - Apply ID: {}, 원본 매출 ID: {}", applyId, original.getSlsMstId());

        return applyId;
    }

    /**
     * 매출처 관련 정보 조회 (AS-IS: selectCustnoEtc)
     */
    @Transactional(readOnly = true)
    public CustomerInfoResponse selectCustomerInfo(String asCustno, String asOfficeId, String asGldate) {
        return inputSelngRegistMapper.selectCustomerInfo(asCustno, asOfficeId, asGldate);
    }

    /**
     * 수금예정일 조회
     */
    @Transactional(readOnly = true)
    public String selectDueDate(String asPaymentTerms, String asGldate, String asOfficeId) {
        return inputSelngRegistMapper.selectDueDate(asOfficeId, asGldate, asPaymentTerms);
    }

    /**
     * 영업부서 관련 정보 조회 (AS-IS: selectSalesDeptEtc)
     */
    @Transactional(readOnly = true)
    public SalesDeptInfoResponse selectSalesDeptInfo(String asUserDept, String asOfficeId) {
        return inputSelngRegistMapper.selectSalesDeptInfo(asOfficeId, asUserDept);
    }

    /**
     * 종사업장 정보 조회 (AS-IS: selectDisposalOrgId)
     */
    @Transactional(readOnly = true)
    public DisposalOrgInfoResponse selectDisposalOrgInfo(String asDisposalOrgId, String asOfficeId) {
        return inputSelngRegistMapper.selectDisposalOrgInfo(asOfficeId, asDisposalOrgId);
    }

    /**
     * 영업사원 조직 구분 조회
     */
    @Transactional(readOnly = true)
    public SalesPersonOrgDvsResponse selectSalesPersonOrgDvs(String asSalesDept, String asOfficeId) {
        return inputSelngRegistMapper.selectSalesPersonOrgDvs(asOfficeId, asSalesDept);
    }

    /**
     * 부가세 정보 조회 (AS-IS: selectVat)
     */
    @Transactional(readOnly = true)
    public VatInfoResponse selectVatInfo(String asVatCode, String asOfficeId) {
        return inputSelngRegistMapper.selectVatInfo(asOfficeId, asVatCode);
    }

    /**
     * Credit 가능 금액 조회
     */
    @Transactional(readOnly = true)
    public InputSalesRegistCreditAvailableResponse selectCreditAvailableAmount(Long asOldSlsMstId) {
        if (asOldSlsMstId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID가 필요합니다.");
        }
        return inputSelngRegistMapper.selectCreditAvailableAmount(asOldSlsMstId);
    }

    /**
     * 전자결재 조회
     */
    @Transactional(readOnly = true)
    public List<InputSalesRegistApprovalResponse> selectApprovalList(Long slsMstId) {
        if (slsMstId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID가 필요합니다.");
        }
        return inputSelngRegistMapper.selectApprovalList(slsMstId);
    }

    /**
     * 현재 사용자 조회
     */
    private String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");
    }

    /**
     * Long ID를 Request 객체로 변환 (AS-IS 호환)
     */
    private InputSalesRegistSrchRequest createSearchRequest(Long slsMstId) {
        InputSalesRegistSrchRequest request = new InputSalesRegistSrchRequest();
        request.setAsSlsMstId(slsMstId);
        // 기준통화 정보는 DB에서 조회되므로 기본값 설정
        request.setAsGCurr("KRW");
        request.setAsGCurrDeci(0);
        request.setAsGCurrFormat("999,999,999");
        return request;
    }

    /**
     * 기존 전표 삭제 (POST 여부 확인)
     */
    private void deleteSlipIfExists(Long accSlpId, String officeId) {
        if (accSlpId == null) {
            return;
        }

        // 자동전기 여부 확인
        String autoPostYn = inputSelngRegistMapper.selectAutoPostYn(officeId, "P");
        if (!"Y".equals(autoPostYn)) {
            String posted = inputSelngRegistMapper.selectPostYn(accSlpId);
            if ("Y".equals(posted)) {
                throw new OnerpBizException(ErrorCode.DEFAULT_BIZ_ERROR, "전표가 Posted 되었습니다.");
            }
        }

        inputSelngRegistMapper.deleteSlipLines(accSlpId);
        inputSelngRegistMapper.deleteSlipHeader(accSlpId);
    }

    // ========================================
    // 회계전표 생성 관련 메서드
    // ========================================

    /**
     * 회계전표 생성
     * AS-IS: P_CRT_SALES_SLIP
     * 
     * @param slsMstId 매출 마스터 ID
     * @return 전표 헤더 ID
     */
    @Transactional
    public Long createAccountingSlip(Long slsMstId) {
        if (slsMstId == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT, "매출 마스터 ID가 필요합니다.");
        }

        String currentUser = getCurrentUser();
        log.info("회계전표 생성 시작 - 매출 ID: {}", slsMstId);

        // 1. 매출 헤더 조회
        InputSalesRegistHeaderResponse header = inputSelngRegistMapper.selectSalesHeader(createSearchRequest(slsMstId));
        if (header == null) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 정보를 찾을 수 없습니다.");
        }

        // 2. 매출 상세 목록 조회
        List<InputSalesRegistDetailResponse> details = inputSelngRegistMapper
                .selectSalesDetailList(createSearchRequest(slsMstId));
        if (details == null || details.isEmpty()) {
            throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND, "매출 상세 정보를 찾을 수 없습니다.");
        }

        // 3. Job ID 생성
        String jobId = generateJobId();
        log.info("Job ID 생성 완료: {}", jobId);

        // 4. GL Interface 데이터 생성
        insertGlInterfaceData(jobId, header, details, currentUser);
        log.info("GL Interface 데이터 생성 완료 - Job ID: {}", jobId);

        // 5. GL Interface 임포트 (GL_INTERFACE_PKG.GL_IMPORT 대체)
        GlInterfaceResultResponse importResult = glInterfaceService.importGlInterface(
                GlInterfaceImportRequest.builder()
                        .jobId(jobId)
                        .delIfTable("N")
                        .commit("N")
                        .build());
        if (!"S".equals(importResult.getPResult()) || importResult.getSlpHeaderId() == null) {
            String errMsg = importResult.getPErrbuff() != null ? importResult.getPErrbuff() : "전표 생성 실패";
            throw new OnerpBizException(ErrorCode.DEFAULT_BIZ_ERROR, errMsg);
        }

        Long slpHeaderId = importResult.getSlpHeaderId();
        log.info("전표 임포트 완료 - 전표 ID: {}", slpHeaderId);

        // 6. 매출 마스터 업데이트 (전표 ID 설정)
        inputSelngRegistMapper.updateSalesSlipId(slsMstId, slpHeaderId, currentUser);
        log.info("매출 마스터 업데이트 완료 - 전표 ID: {}", slpHeaderId);

        return slpHeaderId;
    }

    /**
     * Job ID 생성
     * 형식: AR + Sequence(9자리)
     */
    private String generateJobId() {
        Long seq = inputSelngRegistMapper.selectGlInterfaceSeq();
        return String.format("AR%09d", seq);
    }

    /**
     * GL Interface 데이터 생성
     * 
     * @param jobId       Job ID
     * @param header      매출 헤더
     * @param details     매출 상세 목록
     * @param currentUser 현재 사용자
     */
    private void insertGlInterfaceData(String jobId,
            InputSalesRegistHeaderResponse header,
            List<InputSalesRegistDetailResponse> details,
            String currentUser) {

        Long lineNumber = 1L;
        LocalDateTime glDate = resolveGlDate(header.getGlDate());
        Map<String, Map<String, Object>> accountOptions = loadAccountOptions(header, details);
        Map<String, Object> recAccOptions = accountOptions.get(normalizeAccCode(header.getRecAccCode()));
        String recAccMgmtNbr2Type = resolveAccMgmtType(recAccOptions, "accMgmtNbr2Opt", "accMgmtNbr2Type");
        String maxMatcode = resolveMaxMatcode(details);
        String recAccMgmtNbr2 = isOptionEnabled(recAccOptions, "accMgmtNbr2Opt") ? maxMatcode : null;
        if (!isOptionEnabled(recAccOptions, "accMgmtNbr2Opt")) {
            recAccMgmtNbr2Type = null;
        }
        String vatDept = resolveVatDept(header);

        // 1. 차변(DR): 채권 계정
        GlInterfaceDto drLine = GlInterfaceDto.builder()
                .jobId(jobId)
                .hBltOfficeId(header.getOfficeId())
                .hBltDeptAckSlp("MSD")
                .hBltDateAckSlp(glDate)
                .hMakeDept(header.getSalesDept())
                .hSlipType("R") // AR
                .hSlipSrc("R01") // AR Sales Invoices
                .hOrgId(header.getOrgId())
                .hSourceTable("SALE.SASLSMST")
                .hKeyFieldNames("SLS_MST_ID")
                .hKeyDataType("NUMBER")
                .hKeyValue(String.valueOf(header.getSlsMstId()))
                .hReference1(String.valueOf(header.getSlsMstId()))
                .hCurrUnit(header.getCurr())
                .hDescription(header.getDescription())
                .dLineNumber(lineNumber++)
                .dGlDate(glDate)
                .dDrCrType("D")
                .dAccountCode(header.getRecAccCode())
                .dAmount(header.getReceivableAmtKr())
                .dAmountFr(header.getReceivableAmt())
                .dCurr(header.getCurr())
                .dExchgRate("KRW".equals(header.getCurr()) ? BigDecimal.ONE : header.getExRate())
                .dExRateType("KRW".equals(header.getCurr()) ? "User" : header.getExRateType())
                .dDescription(header.getDescription())
                .dDvs(header.getDvs())
                .dPssnDept(header.getSalesDept())
                .dOrgId(header.getOrgId())
                .dAccMgmtNbr1Type("03") // 거래처
                .dAccMgmtNbr1(header.getBillCustno())
                .dAccMgmtNbr2Type(recAccMgmtNbr2Type)
                .dAccMgmtNbr2(recAccMgmtNbr2)
                .dAccMgmtNbr3(header.getBillCustno())
                .dFromSource("SALE.SASLSMST")
                .dSourceId(header.getSlsMstId())
                .status("N")
                .userId(currentUser)
                .dateCreated(LocalDateTime.now())
                .programId(SalesConstants.PROGRAM_ID)
                .terminalId("LOCAL")
                .build();

        inputSelngRegistMapper.insertGlInterface(drLine);

        // 2. 대변(CR): 매출 상세별 (GROUP BY로 집계)
        Map<String, InputSalesRegistDetailResponse> aggregatedDetails = new HashMap<>();
        for (InputSalesRegistDetailResponse detail : details) {
            String key = buildAggregationKey(detail);

            if (aggregatedDetails.containsKey(key)) {
                InputSalesRegistDetailResponse existing = aggregatedDetails.get(key);
                existing.setItemQty(existing.getItemQty().add(detail.getItemQty()));
                existing.setItemAmt(existing.getItemAmt().add(detail.getItemAmt()));
                existing.setVatAmt(existing.getVatAmt().add(detail.getVatAmt()));
                existing.setItemAmtKr(existing.getItemAmtKr().add(detail.getItemAmtKr()));
                existing.setVatAmtKr(existing.getVatAmtKr().add(detail.getVatAmtKr()));
            } else {
                aggregatedDetails.put(key, detail);
            }
        }

        // 3. 대변(CR): 매출 항목별 라인 생성
        String lastItemFinGdsGrpCde = null;
        for (InputSalesRegistDetailResponse detail : aggregatedDetails.values()) {
            Map<String, Object> itemAccOptions = accountOptions.get(normalizeAccCode(detail.getItemAcctCode()));
            String itemAccMgmtNbr1Type = resolveAccMgmtType(itemAccOptions, "accMgmtNbr1Opt", "accMgmtNbr1Type");
            String itemAccMgmtNbr2Type = resolveAccMgmtType(itemAccOptions, "accMgmtNbr2Opt", "accMgmtNbr2Type");
            boolean itemAccMgmtNbr1Enabled = isOptionEnabled(itemAccOptions, "accMgmtNbr1Opt");
            boolean itemAccMgmtNbr2Enabled = isOptionEnabled(itemAccOptions, "accMgmtNbr2Opt");
            String itemAccMgmtNbr1 = header.getBillCustno();
            String itemAccMgmtNbr2 = itemAccMgmtNbr2Enabled ? detail.getMatcode() : null;
            if (!itemAccMgmtNbr1Enabled) {
                itemAccMgmtNbr1Type = null;
            }
            if (!itemAccMgmtNbr2Enabled) {
                itemAccMgmtNbr2Type = null;
            }
            String itemFinGdsGrpCde = detail.getAttribute4();
            String cstCde = ("545".equals(header.getTransType()) && "5130809".equals(detail.getItemAcctCode()))
                    ? "180900"
                    : null;

            // Transaction Type 조회 (차대구분)
            String revenueDrCr = "C"; // 기본값
            if (header.getTransType() != null && !header.getTransType().isEmpty()) {
                try {
                    Long transactionId = Long.parseLong(header.getTransType());
                    Map<String, Object> transType = inputSelngRegistMapper.selectTransactionType(
                            transactionId, detail.getItemAcctCode());
                    if (transType != null && transType.get("REVENUE_DR_CR") != null) {
                        revenueDrCr = (String) transType.get("REVENUE_DR_CR");
                    }
                } catch (NumberFormatException e) {
                    log.warn("TransType 변환 실패, 기본값 'C' 사용: {}", header.getTransType());
                }
            }

            String pssnDept = detail.getAttribute8();
            String dvsCode = resolveDvsCode(header.getOfficeId(), pssnDept);

            GlInterfaceDto crLine = GlInterfaceDto.builder()
                    .jobId(jobId)
                    .hBltOfficeId(header.getOfficeId())
                    .hBltDeptAckSlp("MSD")
                    .hBltDateAckSlp(glDate)
                    .hMakeDept(header.getSalesDept())
                    .hSlipType("R")
                    .hSlipSrc("R01")
                    .hOrgId(header.getOrgId())
                    .hSourceTable("SALE.SASLSMST")
                    .hKeyFieldNames("SLS_MST_ID")
                    .hKeyDataType("NUMBER")
                    .hKeyValue(String.valueOf(header.getSlsMstId()))
                    .hReference1(String.valueOf(header.getSlsMstId()))
                    .hCurrUnit(header.getCurr())
                    .hDescription(header.getDescription())
                    .dLineNumber(lineNumber++)
                    .dGlDate(glDate)
                    .dDrCrType(revenueDrCr)
                    .dAccountCode(detail.getItemAcctCode())
                    .dAmount("C".equals(revenueDrCr) ? detail.getItemAmtKr() : detail.getItemAmtKr().negate())
                    .dAmountFr("C".equals(revenueDrCr) ? detail.getItemAmt() : detail.getItemAmt().negate())
                    .dCurr(header.getCurr())
                    .dExchgRate("KRW".equals(header.getCurr()) ? BigDecimal.ONE : header.getExRate())
                    .dExRateType("KRW".equals(header.getCurr()) ? "User" : header.getExRateType())
                    .dDescription(header.getDescription())
                    .dDvs(dvsCode)
                    .dPssnDept(pssnDept)
                    .dOrgId(header.getOrgId())
                    .dAccMgmtNbr1Type(itemAccMgmtNbr1Type)
                    .dAccMgmtNbr1(itemAccMgmtNbr1)
                    .dAccMgmtNbr2Type(itemAccMgmtNbr2Type)
                    .dAccMgmtNbr2(itemAccMgmtNbr2)
                    .dAccMgmtNbr3(header.getBillCustno())
                    .dAccRelAmt(detail.getItemQty())
                    .dTaxType(detail.getVatCode())
                    .dFinGdsGrpCde(itemFinGdsGrpCde)
                    .dCstCde(cstCde)
                    .dFromSource("SALE.SASLSMST")
                    .dSourceId(header.getSlsMstId())
                    .status("N")
                    .userId(currentUser)
                    .dateCreated(LocalDateTime.now())
                    .programId(SalesConstants.PROGRAM_ID)
                    .terminalId("LOCAL")
                    .build();

            inputSelngRegistMapper.insertGlInterface(crLine);
            lastItemFinGdsGrpCde = itemFinGdsGrpCde;

            // 4. 대변(CR): 부가세 라인 (부가세 제외 코드가 아닌 경우)
            if (detail.getVatCode() != null &&
                    !detail.getVatCode().matches("31|33|34|16") &&
                    detail.getVatAmtKr() != null &&
                    detail.getVatAmtKr().compareTo(BigDecimal.ZERO) != 0) {

                Map<String, Object> vatAccOptions = accountOptions.get(normalizeAccCode(detail.getVatAcctCode()));
                String vatAccMgmtNbr1Type = resolveAccMgmtTypeWithoutOpt(vatAccOptions, "accMgmtNbr1Type");
                String vatAccMgmtNbr2Type = resolveAccMgmtTypeWithoutOpt(vatAccOptions, "accMgmtNbr2Type");
                String vatAccMgmtNbr1 = header.getBillCustno();
                String vatAccMgmtNbr2 = null;
                String vatFinGdsGrpCde = isOptionEnabled(vatAccOptions, "finGdsGrpOpt")
                        ? detail.getAttribute4()
                        : lastItemFinGdsGrpCde;

                log.debug(
                        "VAT line values: jobId={}, slsMstId={}, vatAcctCode={}, billCustno={}, attribute4={}, finGdsGrpCde={}, accMgmt1Type={}, accMgmt2Type={}, accOptions={}",
                        jobId,
                        header.getSlsMstId(),
                        detail.getVatAcctCode(),
                        vatAccMgmtNbr1,
                        detail.getAttribute4(),
                        vatFinGdsGrpCde,
                        vatAccMgmtNbr1Type,
                        vatAccMgmtNbr2Type,
                        vatAccOptions);

                GlInterfaceDto vatLine = GlInterfaceDto.builder()
                        .jobId(jobId)
                        .hBltOfficeId(header.getOfficeId())
                        .hBltDeptAckSlp("MSD")
                        .hBltDateAckSlp(glDate)
                        .hMakeDept(header.getSalesDept())
                        .hSlipType("R")
                        .hSlipSrc("R01")
                        .hOrgId(header.getOrgId())
                        .hSourceTable("SALE.SASLSMST")
                        .hKeyFieldNames("SLS_MST_ID")
                        .hKeyDataType("NUMBER")
                        .hKeyValue(String.valueOf(header.getSlsMstId()))
                        .hReference1(String.valueOf(header.getSlsMstId()))
                        .hCurrUnit(header.getCurr())
                        .hDescription(header.getDescription())
                        .dLineNumber(lineNumber++)
                        .dGlDate(glDate)
                        .dDrCrType("C")
                        .dAccountCode(detail.getVatAcctCode())
                        .dAmount(detail.getVatAmtKr())
                        .dAmountFr(detail.getVatAmt())
                        .dCurr(header.getCurr())
                        .dExchgRate("KRW".equals(header.getCurr()) ? BigDecimal.ONE : header.getExRate())
                        .dExRateType("KRW".equals(header.getCurr()) ? "User" : header.getExRateType())
                        .dDescription(header.getDescription())
                        .dDvs(resolveDvsCode(header.getOfficeId(), vatDept))
                        .dPssnDept(vatDept) // 부가세 전용 부서
                        .dOrgId(header.getDisposalOrgId()) // 부가세는 처분사업장
                        .dAccMgmtNbr1Type(vatAccMgmtNbr1Type)
                        .dAccMgmtNbr1(vatAccMgmtNbr1)
                        .dAccMgmtNbr2Type(vatAccMgmtNbr2Type)
                        .dAccMgmtNbr2(vatAccMgmtNbr2)
                        .dAccMgmtNbr3(header.getBillCustno())
                        .dTaxType(detail.getVatCode())
                        .dFinGdsGrpCde(vatFinGdsGrpCde)
                        .dFromSource("SALE.SASLSMST")
                        .dSourceId(header.getSlsMstId())
                        .status("N")
                        .userId(currentUser)
                        .dateCreated(LocalDateTime.now())
                        .programId(SalesConstants.PROGRAM_ID)
                        .terminalId("LOCAL")
                        .build();

                inputSelngRegistMapper.insertGlInterface(vatLine);
            }
        }
    }

    private Map<String, Map<String, Object>> loadAccountOptions(InputSalesRegistHeaderResponse header,
            List<InputSalesRegistDetailResponse> details) {
        Set<String> accCodes = new HashSet<>();
        if (header.getRecAccCode() != null) {
            accCodes.add(normalizeAccCode(header.getRecAccCode()));
        }
        for (InputSalesRegistDetailResponse detail : details) {
            if (detail.getItemAcctCode() != null) {
                accCodes.add(normalizeAccCode(detail.getItemAcctCode()));
            }
            if (detail.getVatAcctCode() != null) {
                accCodes.add(normalizeAccCode(detail.getVatAcctCode()));
            }
        }
        if (accCodes.isEmpty()) {
            return Map.of();
        }

        List<Map<String, Object>> options = inputSelngRegistMapper.selectAcctCodeOptions(
                header.getOfficeId(), List.copyOf(accCodes));
        Map<String, Map<String, Object>> result = new HashMap<>();
        if (options != null) {
            for (Map<String, Object> option : options) {
                Object accCode = option.get("accCode");
                if (accCode != null) {
                    result.put(normalizeAccCode(String.valueOf(accCode)), option);
                }
            }
        }
        return result;
    }

    private String resolveVatDept(InputSalesRegistHeaderResponse header) {
        String vatDept = inputSelngRegistMapper.selectVatDeptOrg(header.getOfficeId(), header.getDisposalOrgId());
        if (vatDept == null || vatDept.isBlank()) {
            return header.getSalesDept();
        }
        return vatDept;
    }

    private String resolveAccMgmtType(Map<String, Object> options, String optKey, String typeKey) {
        if (!isOptionEnabled(options, optKey)) {
            return null;
        }
        if (options == null) {
            return null;
        }
        Object type = options.get(typeKey);
        return type != null ? String.valueOf(type) : null;
    }

    private String resolveAccMgmtTypeWithoutOpt(Map<String, Object> options, String typeKey) {
        if (options == null) {
            return null;
        }
        Object type = options.get(typeKey);
        return type != null ? String.valueOf(type) : null;
    }

    private String normalizeAccCode(String accCode) {
        if (accCode == null) {
            return null;
        }
        return accCode.trim();
    }

    private boolean isOptionEnabled(Map<String, Object> options, String optKey) {
        if (options == null) {
            return true;
        }
        Object opt = options.get(optKey);
        return opt == null || !"2".equals(String.valueOf(opt));
    }

    private String buildAggregationKey(InputSalesRegistDetailResponse detail) {
        StringJoiner joiner = new StringJoiner("|");
        joiner.add(normalize(detail.getMatcode()))
                .add(normalize(detail.getItemUnit()))
                .add(normalize(detail.getItemAcctCode()))
                .add(normalize(detail.getVatCode()))
                .add(normalize(detail.getAttribute1()))
                .add(normalize(detail.getAttribute2()))
                .add(normalize(detail.getAttribute3()))
                .add(normalize(detail.getAttribute4()))
                .add(normalize(detail.getAttribute5()))
                .add(normalize(detail.getAttribute6()))
                .add(normalize(detail.getAttribute7()))
                .add(normalize(detail.getAttribute8()))
                .add(normalize(detail.getAttribute9()))
                .add(normalize(detail.getAttribute10()));
        return joiner.toString();
    }

    private String normalize(String value) {
        return value == null ? "" : value;
    }

    private String resolveMaxMatcode(List<InputSalesRegistDetailResponse> details) {
        if (details == null || details.isEmpty()) {
            return null;
        }
        return details.stream()
                .map(InputSalesRegistDetailResponse::getMatcode)
                .filter(Objects::nonNull)
                .max(String::compareTo)
                .orElse(null);
    }

    private String resolveDvsCode(String officeId, String deptCode) {
        if (officeId == null || deptCode == null || deptCode.isBlank()) {
            return null;
        }
        return inputSelngRegistMapper.selectDvsCode(officeId, deptCode);
    }

    private LocalDateTime resolveGlDate(String glDate) {
        if (glDate == null || glDate.isBlank()) {
            return LocalDateTime.now();
        }

        String normalized = glDate.replace("-", "");
        if (normalized.length() == 8) {
            LocalDate parsed = LocalDate.parse(normalized, DateTimeFormatter.ofPattern("yyyyMMdd"));
            return parsed.atStartOfDay();
        }

        return LocalDateTime.now();
    }

}
