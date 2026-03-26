/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseApprovalService.java (fcm-service)
 * 설명        : 지출결의 승인 Service
 * 변경이력    :
 * - 2026.02.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseApprovalSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseApprovalRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseApprovalListResponse;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseApprovalResponse;
import com.ocic.onerp.fcm.ap.expense.mapper.ExpenseApprovalMapper;
import com.ocic.onerp.fcm.ap.expense.service.ApInvApprovePkgService;
import com.ocic.onerp.fcm.ap.expense.dto.request.ExpenseSlipRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.ExpenseSlipResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExpenseApprovalService {

    private final ExpenseApprovalMapper expenseApprovalMapper;
    private final ApInvApprovePkgService apInvApprovePkgService;

    /**
     * 지출결의 승인 목록 조회
     */
    public List<ExpenseApprovalListResponse> selectExpenseApprovalList(ExpenseApprovalSrchRequest request) {
        log.info("[selectExpenseApprovalList] 지출결의 승인 목록 조회 시작");
        return expenseApprovalMapper.selectExpenseApprovalList(request);
    }

    /**
     * 지출결의 승인 생성
     */
    @Transactional
    public ExpenseApprovalResponse createExpenseApprovalSlip(ExpenseApprovalRequest request) {
        log.info("[createExpenseApprovalSlip] 지출결의 승인 생성 시작 - mkDept: {}, mkDate: {}, mkSer: {}",
                request.getMkDept(), request.getMkDate(), request.getMkSer());

        ExpenseSlipRequest slipReq = new ExpenseSlipRequest();
        slipReq.setOfficeId(request.getOfficeId());
        slipReq.setGlDate(request.getGlDate());
        slipReq.setCstPayMthd(request.getCstPayMthd());
        slipReq.setPayHopeDate(request.getPayHopeDate());
        slipReq.setMkDept(request.getMkDept());
        slipReq.setMkDate(request.getMkDate());
        if (request.getMkSer() != null) {
            slipReq.setMkSer(Integer.parseInt(request.getMkSer()));
        }
        slipReq.setTaxRemark(request.getTaxRemark());
        slipReq.setLang(request.getLang());
        slipReq.setCurrUnit(request.getCurrUnit());
        slipReq.setUserId(request.getUserId());

        ExpenseSlipResponse slipRes = apInvApprovePkgService.createApInvSlip(slipReq);

        ExpenseApprovalResponse response = new ExpenseApprovalResponse();
        response.setResult(slipRes.getResult());
        response.setErrbuff(slipRes.getErrBuff());

        log.info("[createExpenseApprovalSlip] 지출결의 승인 생성 완료 - result: {}", response.getResult());
        return response;
    }

    /**
     * 지출결의 승인 취소
     */
    @Transactional
    public ExpenseApprovalResponse cancelExpenseApprovalSlip(ExpenseApprovalRequest request) {
        log.info("[cancelExpenseApprovalSlip] 지출결의 승인 취소 시작 - mkDept: {}, mkDate: {}, mkSer: {}",
                request.getMkDept(), request.getMkDate(), request.getMkSer());

        ExpenseSlipRequest slipReq = new ExpenseSlipRequest();
        slipReq.setOfficeId(request.getOfficeId());
        slipReq.setMkDept(request.getMkDept());
        slipReq.setMkDate(request.getMkDate());
        if (request.getMkSer() != null) {
            slipReq.setMkSer(Integer.parseInt(request.getMkSer()));
        }
        slipReq.setLang(request.getLang());
        slipReq.setUserId(request.getUserId());

        ExpenseSlipResponse slipRes = apInvApprovePkgService.deleteApInvSlip(slipReq);

        ExpenseApprovalResponse response = new ExpenseApprovalResponse();
        response.setResult(slipRes.getResult());
        response.setErrbuff(slipRes.getErrBuff());

        log.info("[cancelExpenseApprovalSlip] 지출결의 승인 취소 완료 - result: {}", response.getResult());
        return response;
    }

    /**
     * 지출결의 헤더 정보 저장
     */
    @Transactional
    public void saveExpenseApprovalHder(List<ExpenseApprovalListResponse> headers) {
        log.info("[saveExpenseApprovalHder] 지출결의 헤더 정보 저장 시작 - count: {}", headers.size());

        for (ExpenseApprovalListResponse header : headers) {
            expenseApprovalMapper.updateExpenseApprovalHder(header);
        }

        log.info("[saveExpenseApprovalHder] 지출결의 헤더 정보 저장 완료");
    }
}
