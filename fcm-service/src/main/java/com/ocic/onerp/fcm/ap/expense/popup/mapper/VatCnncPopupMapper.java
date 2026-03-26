/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCnncPopupMapper.java (fcm-service)
 * 설명        : 부가세 연결 팝업 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.27 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupSrchRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupApplyRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.request.VatCnncPopupUnapplyRequest;
import com.ocic.onerp.fcm.ap.expense.popup.dto.response.VatCnncPopupListResponse;

@Mapper
public interface VatCnncPopupMapper {

    /**
     * 전자세금계산서 존재 여부 체크 (구시스템 sbm_selectApElecVatCnt3 대응)
     */
    int countVatMatchingTargets(java.util.Map<String, Object> params);

    /**
     * 부가세 연결 팝업 목록 조회
     */
    List<VatCnncPopupListResponse> selectVatCnncPopupList(VatCnncPopupSrchRequest request);

    /**
     * 부가세 연결 (전자세금계산서 매칭)
     */
    int updateVatApply(VatCnncPopupApplyRequest request);

    /**
     * 부가세 연결 해제 (전자세금계산서 매칭 해제)
     */
    int updateVatUnapply(VatCnncPopupUnapplyRequest request);

    /**
     * 지출결의 상세 - 부가세 연결 정보 업데이트
     */
    int updateExpenseDetailVatApply(VatCnncPopupApplyRequest request);

    /**
     * 지출결의 상세 - 부가세 연결 정보 해제
     */
    int updateExpenseDetailVatUnapply(VatCnncPopupUnapplyRequest request);

    /**
     * 부가세 세역 - 연결 정보 업데이트
     */
    int updateAcVatApply(VatCnncPopupApplyRequest request);

    int updateAcVatUnapply(VatCnncPopupUnapplyRequest request);

    /**
     * 이미 연결된 VAT 확인
     * 
     * @param invoiceLineId 지출결의 상세 라인 ID
     * @return 연결된 VAT 개수
     */
    int checkVatAlreadyApplied(String invoiceLineId);

    /**
     * 고아 VAT 정리 (지출결의는 삭제됐는데 VAT는 남아있는 경우)
     * 
     * @return 정리된 레코드 수
     */
    int cleanupOrphanVat();
}
