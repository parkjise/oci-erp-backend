/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCnncPopupService.java (fcm-service)
 * 설명        : 부가세 연결 팝업 서비스
 * 변경이력    :
 * - 2026.01.27 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.service;

import java.util.List;
import org.springframework.stereotype.Service;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupSrchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.VatCnncPopupListResponse;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupApplyRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupUnapplyRequest;
import com.ocic.onerp.fcm.ap.expense.popup.mapper.VatCnncPopupMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class VatCnncPopupService {

    private final VatCnncPopupMapper vatCnncPopupMapper;

    /**
     * 전자세금계산서 존재 여부 체크
     */
    public int countVatMatchingTargets(String mkDate, long amount) {
        java.util.Map<String, Object> params = new java.util.HashMap<>();
        params.put("mkDate", mkDate);
        params.put("amount", amount);
        return vatCnncPopupMapper.countVatMatchingTargets(params);
    }

    /**
     * 부가세 연결 팝업 목록 조회
     */
    public List<VatCnncPopupListResponse> selectVatCnncPopupList(VatCnncPopupSrchRequest request) {
        return vatCnncPopupMapper.selectVatCnncPopupList(request);
    }

    /**
     * 부가세 연결 (전자세금계산서 매칭)
     */
    @Transactional
    public void updateVatApply(VatCnncPopupApplyRequest request) {
        vatCnncPopupMapper.updateAcVatApply(request);
        vatCnncPopupMapper.updateExpenseDetailVatApply(request);
        vatCnncPopupMapper.updateVatApply(request);
    }

    @Transactional
    public void updateVatUnapply(VatCnncPopupUnapplyRequest request) {
        vatCnncPopupMapper.updateAcVatUnapply(request);
        vatCnncPopupMapper.updateExpenseDetailVatUnapply(request);
        vatCnncPopupMapper.updateVatUnapply(request);
    }

    /**
     * 이미 연결된 VAT 확인
     * 
     * @param invoiceLineId 지출결의 상세 라인 ID
     * @return 연결된 VAT가 있으면 true
     */
    public boolean checkVatAlreadyApplied(String invoiceLineId) {
        int count = vatCnncPopupMapper.checkVatAlreadyApplied(invoiceLineId);
        return count > 0;
    }

    /**
     * 고아 VAT 정리 (지출결의는 삭제됐는데 VAT는 남아있는 경우)
     * 
     * @return 정리된 레코드 수
     */
    @Transactional
    public int cleanupOrphanVat() {
        return vatCnncPopupMapper.cleanupOrphanVat();
    }
}
