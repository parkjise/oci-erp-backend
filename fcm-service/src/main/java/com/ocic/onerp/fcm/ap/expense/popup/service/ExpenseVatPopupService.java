/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ExpenseVatPopupService.java
 * 설명 : 지출결의 부가세 팝업 Service
 * 변경이력 :
 * - 2026.02.09 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.service;

import com.ocic.onerp.fcm.ap.expense.popup.dto.ExpenseVatPopupDto;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseVatPopupSaveRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseVatPopupSrchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.mapper.ExpenseVatPopupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ExpenseVatPopupService {

    private final ExpenseVatPopupMapper vatPopupMapper;

    /**
     * 부가세 데이터 조회
     */
    public List<ExpenseVatPopupDto> selectExpenseVatPopup(ExpenseVatPopupSrchRequest request) {
        return vatPopupMapper.selectExpenseVatPopup(request);
    }

    /**
     * 부가세 데이터 저장
     */
    @Transactional
    public void saveExpenseVatPopup(ExpenseVatPopupSaveRequest request) {
        if (request.getVatList() == null)
            return;

        for (ExpenseVatPopupDto dto : request.getVatList()) {
            String status = dto.getRowStatus();
            if ("C".equals(status)) {
                vatPopupMapper.insertExpenseVatPopup(dto);
            } else if ("U".equals(status)) {
                vatPopupMapper.updateExpenseVatPopup(dto);
            } else if ("D".equals(status)) {
                vatPopupMapper.deleteExpenseVatPopup(dto);
            }
        }
    }

    /**
     * 부가세 데이터 생성
     */
    @Transactional
    public void createExpenseVatPopup(ExpenseVatPopupDto request) {
        vatPopupMapper.insertExpenseVatPopup(request);
    }

    /**
     * 부가세 데이터 취소
     */
    @Transactional
    public void cancelExpenseVatPopup(ExpenseVatPopupDto request) {
        vatPopupMapper.cancelExpenseVatPopup(request);
    }

    /**
     * 부가세 데이터 전표화
     */
    @Transactional
    public void slipExpenseVatPopup(ExpenseVatPopupDto request) {
        vatPopupMapper.slipExpenseVatPopup(request);
    }

    /**
     * 부가세 데이터 역분개
     */
    @Transactional
    public void reverseExpenseVatPopup(ExpenseVatPopupDto request) {
        vatPopupMapper.reverseExpenseVatPopup(request);
    }
}
