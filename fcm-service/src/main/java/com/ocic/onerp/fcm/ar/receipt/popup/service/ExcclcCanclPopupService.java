/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExcclcCanclPopupService.java (fcm-service)
 * 설명        : 정산취소 팝업 서비스
 * 변경이력    :
 * - 2026.01.16 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ar.receipt.popup.service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.ar.receipt.dto.request.ReceiptRegistDetailRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.request.UnapplyRequest;
import com.ocic.onerp.fcm.ar.receipt.dto.response.ReceiptRegistDetailResponse;
import com.ocic.onerp.fcm.ar.receipt.mapper.ReceiptRegistMapper;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.request.PossibleGlDateRequest;
import com.ocic.onerp.fcm.ar.receipt.popup.dto.response.PossibleGlDateResponse;
import com.ocic.onerp.fcm.ar.receipt.popup.mapper.ExcclcCanclPopupMapper;
import com.ocic.onerp.fcm.ar.receipt.service.ArReceiptsService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExcclcCanclPopupService {

    private final ExcclcCanclPopupMapper excclcCanclPopupMapper;
    private final ReceiptRegistMapper receiptRegistMapper;
    private final ArReceiptsService arReceiptsService;
    private final SecurityContextUtils securityContextUtils;

    /**
     * 가능한 회계일자 조회
     */
    @Transactional(readOnly = true)
    public PossibleGlDateResponse getPossibleGlDate(PossibleGlDateRequest request) {
        if (request == null || request.getOfficeId() == null || request.getGlDate() == null) {
            throw new OnerpBizException(ErrorCode.INVALID_INPUT);
        }

        Map<String, Object> params = new HashMap<>();
        params.put("officeId", request.getOfficeId());
        params.put("glDate", request.getGlDate());

        return excclcCanclPopupMapper.selectPossibleGlDate(params);
    }

    /**
     * 정산취소
     */
    @Transactional
    public void cancelExcclc(UnapplyRequest request) {
        // 1. 전체 상세 목록 조회 (Re-calculation을 위해)
        Map<String, Object> params = new HashMap<>();
        params.put("receiptId", request.getReceiptId());
        // officeId is optional in mapper XML but good to pass if available
        if (request.getOfficeId() != null)
            params.put("officeId", request.getOfficeId());

        List<ReceiptRegistDetailResponse> allDetails = receiptRegistMapper.selectReceiptDetailList(params);

        // 2. Target Row 찾기
        ReceiptRegistDetailResponse original = allDetails.stream()
                .filter(d -> d.getApplyId().equals(request.getApplyId()))
                .findFirst()
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        String currentUser = getCurrentUser();
        boolean isOnacctApply = "Y".equals(original.getAttribute10());

        if (isOnacctApply) {
            handleOnacctUnapply(original, allDetails, request, currentUser);
        } else {
            handleNormalUnapply(original, allDetails, request, currentUser);
        }
    }

    private void handleOnacctUnapply(ReceiptRegistDetailResponse original, List<ReceiptRegistDetailResponse> allDetails,
            UnapplyRequest request, String currentUser) {
        // 1. 선수금 정산 ID (New)
        String newOnacctApplyId = receiptRegistMapper.selectOnacctApplyID();

        // 2. 관련 Row 찾기
        // Original On-account Row (e.APPLY_ID == ll_onacct_apply_id)
        ReceiptRegistDetailResponse originalOnacctRow = allDetails.stream()
                .filter(d -> d.getApplyId().equals(original.getOnacctApplyId()))
                .findFirst().orElse(null);

        // Unapplied On-account Row (e.ATTRIBUTE1 == ls_attribute1_old && SALES_NO ==
        // '선수금'...)
        ReceiptRegistDetailResponse foundRow = allDetails.stream()
                .filter(d -> safeEquals(d.getAttribute1(), original.getAttribute1()) &&
                        ("선수금".equals(d.getSalesNo()) || "장기선수금".equals(d.getSalesNo())))
                .findFirst().orElse(null);

        // Unapplied Sales Row (e.ATTRIBUTE1 == ls_attribute1_old && SALES_NO !=
        // '선수금'...)
        ReceiptRegistDetailResponse foundRow2 = allDetails.stream()
                .filter(d -> safeEquals(d.getAttribute1(), original.getAttribute1()) &&
                        (!"선수금".equals(d.getSalesNo()) && !"장기선수금".equals(d.getSalesNo())))
                .findFirst().orElse(null);

        if (originalOnacctRow != null && foundRow != null) {
            // 3. 선수금금액 라인 Reset
            java.math.BigDecimal onAcctAmt = foundRow.getApplyAmt();

            // Update Original On-account Row
            java.math.BigDecimal newOnacctApplyAmt = safeSub(originalOnacctRow.getOnacctApplyAmt(), onAcctAmt.negate());
            java.math.BigDecimal newOnacctUnapplyAmt = safeAdd(originalOnacctRow.getOnacctUnapplyAmt(),
                    onAcctAmt.negate());

            ReceiptRegistDetailRequest updateReq = toDetailRequest(originalOnacctRow);
            updateReq.setOnacctApplyAmt(newOnacctApplyAmt);
            updateReq.setOnacctUnapplyAmt(newOnacctUnapplyAmt);
            updateReq.setLastUpdatedBy(currentUser);

            if (newOnacctUnapplyAmt.compareTo(java.math.BigDecimal.ZERO) == 0) {
                updateReq.setReverseFlag("Y");
                updateReq.setAttribute3("N");
            } else {
                updateReq.setReverseFlag("N");
                updateReq.setAttribute3("Y");
            }
            receiptRegistMapper.updateReceiptDetail(updateReq);

            // 4. Update 'foundRow' (Unapplied On-account Row)
            ReceiptRegistDetailRequest foundReq = toDetailRequest(foundRow);
            foundReq.setAttribute3("N");
            foundReq.setOnacctApplyAmt(java.math.BigDecimal.ZERO);
            foundReq.setOnacctUnapplyAmt(java.math.BigDecimal.ZERO);
            foundReq.setLastUpdatedBy(currentUser);
            receiptRegistMapper.updateReceiptDetail(foundReq);
        }

        // 5. 선수금라인 Unapply (New Row)
        if (foundRow != null) {
            insertUnapplyRow(foundRow, request, currentUser, newOnacctApplyId,
                    originalOnacctRow != null ? originalOnacctRow.getApplyId().toString() : null);
        }

        // 6. 매출정산라인 Unapply (New Row) - from foundRow2
        if (foundRow2 != null) {
            ReceiptRegistDetailRequest newRow = insertUnapplyRow(foundRow2, request, currentUser, newOnacctApplyId,
                    originalOnacctRow != null ? originalOnacctRow.getApplyId().toString() : null);

            // Handles Adjustment Unapply
            handleAdjustmentUnapply(original, newRow.getApplyId(), request, currentUser, foundRow2.getApplyId());

            // Reset target row status
            ReceiptRegistDetailRequest found2Req = toDetailRequest(foundRow2);
            found2Req.setAttribute3("N");
            receiptRegistMapper.updateReceiptDetail(found2Req);
        }
    }

    private void handleNormalUnapply(ReceiptRegistDetailResponse original, List<ReceiptRegistDetailResponse> allDetails,
            UnapplyRequest request, String currentUser) {

        // 1. Unapply 행 추가
        ReceiptRegistDetailRequest newRow = insertUnapplyRow(original, request, currentUser, null,
                original.getApplyId().toString());

        // 2. Adjustment Unapply
        handleAdjustmentUnapply(original, newRow.getApplyId(), request, currentUser, original.getApplyId());

        // 3. Update Original Row
        ReceiptRegistDetailRequest originalReq = toDetailRequest(original);
        originalReq.setAttribute3("N");
        receiptRegistMapper.updateReceiptDetail(originalReq);

        // 4. Special logic: If SLS_MST_ID == 0 (On-account line)
        // Check if it's the first On-account Unapply
        if (original.getSlsMstId() != null && original.getSlsMstId() == 0) {
            resetOnacctIfFirstUnapply(original, allDetails, request, currentUser);
        }
    }

    private ReceiptRegistDetailRequest insertUnapplyRow(ReceiptRegistDetailResponse source,
            UnapplyRequest request,
            String currentUser,
            String newAttribute1,
            String newAttribute4) {
        ReceiptRegistDetailRequest newReq = toDetailRequest(source);
        newReq.setApplyId(null);
        newReq.setRowStatus("C");
        newReq.setSlpHeaderId(null);
        newReq.setSlpLineId(null);
        newReq.setAttribute3("N");

        newReq.setUserId(currentUser);
        newReq.setCreatedBy(currentUser);
        newReq.setLastUpdatedBy(currentUser);
        newReq.setGlDate(request.getGlDate());

        // Negate amounts
        newReq.setApplyAmt(safeNegate(source.getApplyAmt()));
        newReq.setApplyAmtKr(safeNegate(source.getApplyAmtKr()));
        newReq.setSalesApplyAmtKr(safeNegate(source.getSalesApplyAmtKr()));
        newReq.setGainLossAmt(safeNegate(source.getGainLossAmt()));
        newReq.setAllocatedReceiptAmt(safeNegate(source.getAllocatedReceiptAmt()));
        newReq.setAllocatedReceiptAmtKr(safeNegate(source.getAllocatedReceiptAmtKr()));
        newReq.setApplyEvaluAmtKr(safeNegate(source.getApplyEvaluAmtKr()));
        newReq.setEvaluGainLossAmt(safeNegate(source.getEvaluGainLossAmt()));

        // Reset/Set Attributes
        if (newAttribute1 != null) {
            newReq.setAttribute1(newAttribute1);
            newReq.setAttribute10("Y");
        }
        if (newAttribute4 != null) {
            newReq.setAttribute4(newAttribute4);
        } else {
            newReq.setAttribute4(source.getApplyId().toString());
        }

        newReq.setReverseFlag("Y");
        newReq.setOnacctApplyAmt(java.math.BigDecimal.ZERO);
        newReq.setOnacctUnapplyAmt(java.math.BigDecimal.ZERO);

        Long newApplyId = receiptRegistMapper.selectApplyID();
        newReq.setApplyId(newApplyId);

        receiptRegistMapper.insertReceiptDetail(newReq);

        return newReq;
    }

    private void handleAdjustmentUnapply(ReceiptRegistDetailResponse original, Long relApplyId,
            UnapplyRequest request, String currentUser, Long parentApplyId) {

        // Check if ADJ exists
        java.math.BigDecimal adjAmt = original.getAdjAmt();

        if (adjAmt != null && adjAmt.compareTo(java.math.BigDecimal.ZERO) != 0) {
            Map<String, Object> params = new HashMap<>();

            // Find P_APPLY_ID_P (ADJ Apply ID)
            params.put("receiptId", original.getReceiptId());
            params.put("slsMstId", original.getSlsMstId());
            params.put("applyIdP", parentApplyId);
            Long applyIdP = receiptRegistMapper.selectApplyIDp(params);

            // Call Java Service implementation of P_UNAPPLY_ADJ
            arReceiptsService.unapplyAdj(
                    original.getReceiptId(),
                    original.getSlsMstId(),
                    applyIdP != null ? applyIdP : 0L,
                    relApplyId,
                    request.getGlDate(),
                    currentUser,
                    "ExcclcCanclPopup", // Program ID
                    "LOCAL" // Terminal ID
            );
        }
    }

    private void resetOnacctIfFirstUnapply(ReceiptRegistDetailResponse original,
            List<ReceiptRegistDetailResponse> allDetails,
            UnapplyRequest request, String currentUser) {

        ReceiptRegistDetailRequest req = toDetailRequest(original);
        if (req != null) {
            // Placeholder: Logic pending detailed analysis of edge cases
            // log.debug("Resetting OnAcct amounts for ApplyID: {}", original.getApplyId());
            // bilclctRegistMapper.updateBilclctDetail(req);
        }
    }

    private ReceiptRegistDetailRequest toDetailRequest(ReceiptRegistDetailResponse res) {
        ReceiptRegistDetailRequest req = new ReceiptRegistDetailRequest();
        req.setApplyId(res.getApplyId());
        req.setSlsMstId(res.getSlsMstId());
        req.setReceiptId(res.getReceiptId());
        req.setApplyType(res.getApplyType());
        req.setApplyAmt(res.getApplyAmt());
        req.setApplyAmtKr(res.getApplyAmtKr());
        req.setGainLossAmt(res.getGainLossAmt());
        req.setAttribute1(res.getAttribute1());
        req.setAttribute2(res.getAttribute2());
        req.setAttribute3(res.getAttribute3());
        req.setAttribute4(res.getAttribute4());
        req.setAttribute5(res.getAttribute5());
        req.setAttribute6(res.getAttribute6());
        req.setAttribute7(res.getAttribute7());
        req.setAttribute8(res.getAttribute8());
        req.setAttribute9(res.getAttribute9());
        req.setAttribute10(res.getAttribute10());
        req.setReverseFlag(res.getReverseFlag());
        req.setOnacctApplyAmt(res.getOnacctApplyAmt());
        req.setOnacctApplyId(res.getOnacctApplyId());
        req.setOnacctUnapplyAmt(res.getOnacctUnapplyAmt());
        req.setGlDate(res.getGlDate());
        req.setSalesApplyAmtKr(res.getSalesApplyAmtKr());
        req.setCrossCurrRate(res.getCrossCurrRate());
        req.setAllocatedReceiptAmt(res.getAllocatedReceiptAmt());
        req.setAllocatedReceiptAmtKr(res.getAllocatedReceiptAmtKr());
        req.setApplyEvaluAmtKr(res.getApplyEvaluAmtKr());
        req.setEvaluGainLossAmt(res.getEvaluGainLossAmt());
        req.setEvaluExRate(res.getEvaluExRate());

        req.setBillCustno(res.getBillCustno());
        req.setPayCustno(res.getPayCustno());
        req.setSalesNo(res.getSalesNo());
        req.setSaleDate(res.getSaleDate());
        req.setSaleCurr(res.getSaleCurr());
        req.setSaleExType(res.getSaleExType());
        req.setSaleExRate(res.getSaleExRate());
        req.setReceiptCurr(res.getReceiptCurr());
        req.setReceiptExType(res.getReceiptExType());
        req.setReceiptExRate(res.getReceiptExRate());

        return req;
    }

    private boolean safeEquals(String s1, String s2) {
        return Objects.equals(s1, s2);
    }

    private java.math.BigDecimal safeAdd(java.math.BigDecimal b1, java.math.BigDecimal b2) {
        return (b1 != null ? b1 : java.math.BigDecimal.ZERO).add(b2 != null ? b2 : java.math.BigDecimal.ZERO);
    }

    private java.math.BigDecimal safeSub(java.math.BigDecimal b1, java.math.BigDecimal b2) {
        return (b1 != null ? b1 : java.math.BigDecimal.ZERO).subtract(b2 != null ? b2 : java.math.BigDecimal.ZERO);
    }

    private java.math.BigDecimal safeNegate(java.math.BigDecimal b) {
        return b != null ? b.negate() : java.math.BigDecimal.ZERO;
    }

    private String getCurrentUser() {
        return securityContextUtils.getCurrentEmpCode().orElse("SYSTEM");
    }
}
