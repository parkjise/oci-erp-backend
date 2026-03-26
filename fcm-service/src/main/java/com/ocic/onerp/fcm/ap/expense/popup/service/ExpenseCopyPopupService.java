package com.ocic.onerp.fcm.ap.expense.popup.service;

import com.ocic.onerp.fcm.ap.expense.popup.dto.request.ExpenseCopyPopupRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.ExpenseCopyPopupResponse;
import com.ocic.onerp.fcm.ap.expense.popup.mapper.ExpenseCopyPopupMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

/**
 * 지출결의 복사 팝업 서비스
 * - 인터페이스 없이 클래스로 직접 구현
 */
@Slf4j
@Service("apExpenseCopyPopupService")
@RequiredArgsConstructor
public class ExpenseCopyPopupService {

    private final ExpenseCopyPopupMapper expenseCopyPopupMapper;

    /**
     * 지출결의 전표 복사 실행
     * 
     * @param request 복사 파라미터
     * @return 복사 결과 (신규 전표 정보)
     */
    @Transactional
    public ExpenseCopyPopupResponse createExpenseCopy(ExpenseCopyPopupRequest request) {
        log.debug("지출결의 복사 시작 (Java 구현): {}", request);

        // 1. 기본값 설정 및 유효성 체크
        String custNo = request.getCustNoTo();
        if (custNo == null || custNo.isEmpty()) {
            custNo = request.getCustNoFr();
        }

        // 지불희망일 체크
        String payHopeDate = request.getPayHopeDate();
        String glDate = request.getGlDate();
        String today = java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd").format(java.time.LocalDate.now());

        if (payHopeDate.compareTo(glDate) < 0) {
            throw new RuntimeException("지불희망일은 회계일자 이후만 가능합니다.");
        }
        if (payHopeDate.compareTo(today) < 0) {
            throw new RuntimeException("지불희망일이 현재일자 전입니다.");
        }

        // 2. 원본 전표 상태 체크 (선급정산, PO매칭, 수입부대비 인보이스 복사 불가)
        Map<String, Object> checkParams = new HashMap<>();
        checkParams.put("mkOfficeId", request.getOfficeId());
        checkParams.put("mkDeptPayCertf", request.getOriMkDept());
        checkParams.put("mkDatePayCertf", request.getOriGlDate());
        checkParams.put("serPayCertf", request.getOriSeq());

        Map<String, Object> statusMap = expenseCopyPopupMapper.selectCopyableStatus(checkParams);
        if (statusMap != null) {
            String vndrDept = (String) statusMap.get("VNDR_DEPT");
            String payCertExptnSrc = (String) statusMap.get("PAY_CERT_EXPTN_SRC");

            if (vndrDept != null && !vndrDept.trim().isEmpty()) {
                throw new RuntimeException("선급정산이나 PO매칭한 인보이스는 복사할 수 없습니다.");
            }
            if ((payCertExptnSrc != null && !payCertExptnSrc.trim().isEmpty()) || "POEXPENSE".equals(vndrDept)) {
                throw new RuntimeException("수입부대비에서 생성된 지출결의는 복사할 수 없습니다!");
            }
        }

        // 3. 신규 번호 및 ID 생성
        Integer nextSer = expenseCopyPopupMapper.selectApInvoiceNextSer(glDate);
        String nextInvoiceId = expenseCopyPopupMapper.selectNextInvoiceId();
        String invoiceNo = request.getDept() + "-" + glDate + "-" + nextSer;

        // 4. 복사 실행 (INSERT ... SELECT)
        Map<String, Object> copyParams = new HashMap<>();
        copyParams.put("officeId", request.getOfficeId());
        copyParams.put("dept", request.getDept());
        copyParams.put("glDate", glDate);
        copyParams.put("ser", nextSer);
        copyParams.put("invoiceId", nextInvoiceId);
        copyParams.put("invoiceNo", invoiceNo);
        copyParams.put("userId", request.getUserId());
        copyParams.put("payHopeDate", payHopeDate);
        copyParams.put("custNo", custNo);
        copyParams.put("description", request.getDescription());
        copyParams.put("oriDescription", request.getOriDescription());

        copyParams.put("oriMkDept", request.getOriMkDept());
        copyParams.put("oriGlDate", request.getOriGlDate());
        copyParams.put("oriSeq", request.getOriSeq());

        // Header 복사
        expenseCopyPopupMapper.insertHeaderFromOriginal(copyParams);

        // Detail 복사
        expenseCopyPopupMapper.insertDetailFromOriginal(copyParams);

        // VAT 복사
        expenseCopyPopupMapper.insertVatFromOriginal(copyParams);

        // 5. 응답 구성
        ExpenseCopyPopupResponse response = new ExpenseCopyPopupResponse();
        response.setOk("OK");
        response.setMkDatePayCertf(glDate);
        response.setSerPayCertf(nextSer);
        response.setMkDeptPayCertf(request.getDept());

        log.debug("지출결의 복사 완료 (Java 구현): {}", response);
        return response;
    }
}
