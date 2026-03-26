/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApInvCancelMapper.java (fcm-service)
 * 설명        : AP 인보이스 취소 처리 Mapper Interface (AP_INV_CANCEL_PKG 대응)
 * 변경이력    :
 * - 2026.02.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.mapper;

import org.apache.ibatis.annotations.Mapper;
import java.util.Map;

@Mapper
public interface ApInvCancelMapper {
    /**
     * 다음 전표 일련번호 조회
     * 
     * @param params
     * @return String
     */
    String selectApInvNextSer(Map<String, Object> params);

    /**
     * 다음 인보이스 ID 조회
     * 
     * @return String
     */
    String selectInvoiceIdNextVal();

    /**
     * 다음 인보이스 라인 ID 조회
     */
    String selectInvoiceLineIdNextVal();

    /**
     * 헤더 취소(역분개) 생성 (AP_INV_CANCEL_PKG.P_INS_MINUS_AP_INV)
     * 
     * @param params
     * @return int
     */
    int insertHeaderCancel(Map<String, Object> params);

    /**
     * 상세 취소(역분개) 생성 (AP_INV_CANCEL_PKG.P_INS_MINUS_AP_INV_LINE)
     * 
     * @param params
     * @return int
     */
    int insertDetailLineCancel(Map<String, Object> params);

    /**
     * 부가세 취소(역분개) 생성 (AP_INV_CANCEL_PKG.P_INS_MINUS_AP_INV_VAT)
     * 
     * @param params
     * @return int
     */
    int insertVatLineCancel(Map<String, Object> params);

    /**
     * AP 인보이스 헤더 조회
     * 
     * @param invoiceId
     * @return Map<String, Object>
     */
    Map<String, Object> selectApInvHeader(String invoiceId);

    /**
     * AP 인보이스 라인 목록 조회
     * 
     * @param invoiceId
     * @return List<Map<String, Object>>
     */
    java.util.List<Map<String, Object>> selectApInvLineList(String invoiceId);

    /**
     * 회계 전표 헤더 조회 (전기 여부 확인용)
     * 
     * @param accSlpId
     * @return Map<String, Object>
     */
    Map<String, Object> selectAcAckSlpH(Object accSlpId);

    /**
     * 마듈 마감 여부 확인
     * 
     * @param params
     * @return String ('Y' or 'N')
     */
    String checkClosingModule(Map<String, Object> params);

    /**
     * 원본 헤더 취소 정보 업데이트
     * 
     * @param params
     * @return int
     */
    int updateOriginalHeader(Map<String, Object> params);

    /**
     * 원본 라인 취소 여부 업데이트
     * 
     * @param invoiceId
     * @return int
     */
    int updateOriginalLines(String invoiceId);

    /**
     * 원본 부가세 취소 여부 업데이트
     * 
     * @param invoiceId
     * @return int
     */
    int updateOriginalVats(String invoiceId);

    /**
     * PO 매칭 관련 입고 정보 업데이트 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_PO)
     * 
     * @param params
     * @return int
     */
    int updatePoMatchLoadShip(Map<String, Object> params);

    /**
     * PO 매칭 관련 발주 정보 업데이트
     * 
     * @param params
     * @return int
     */
    int updatePoMatchPurkpo(Map<String, Object> params);

    /**
     * VAT 매칭 관련 세금신고 헤더 업데이트 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_VAT)
     * 
     * @param invoiceLineId
     * @return int
     */
    int updateVatMatchTaxHead(Object invoiceLineId);

    /**
     * RC 매칭 관련 입고/발주 정보 업데이트 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_RC)
     */
    int updateRcMatchInputSheet(Map<String, Object> params);

    int updateRcMatchPurkpo(Map<String, Object> params);

    /**
     * CN 매칭 관련 발주 정보 업데이트 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_CN)
     */
    int updateCnMatchPurkpo(Map<String, Object> params);

    /**
     * APPLY 매칭 관련 선급금 정보 조회 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_APPLY)
     */
    Map<String, Object> selectPrepayApply(Object applySeq);

    /**
     * APPLY 매칭 관련 선급금 취소 정보 삽입
     */
    int insertPrepayApplyCancel(Map<String, Object> params);

    /**
     * APPLY 매칭 관련 선급금 헤더 업데이트
     */
    int updatePrepayHeader(Map<String, Object> params);

    /**
     * POEXPENSE 매칭 관련 비용 헤더 업데이트 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_PO_EXP)
     */
    int updatePoExpenseHeader(Map<String, Object> params);

    /**
     * USANCE_EXPENSE 매칭 관련 인터페이스 삭제 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_USANCE_EXP)
     */
    int deleteUsanceInterface(Map<String, Object> params);

    /**
     * USANCE_EXPENSE 매칭 관련 유전스 이자 정보 업데이트
     */
    int updateUsanceInterest(Map<String, Object> params);

    /**
     * IMEXPENSE 매칭 관련 수출 비용 정보 업데이트 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_EXPORT_EXP)
     */
    int updateExportExpense(Map<String, Object> params);

    /**
     * OM_FREIGHT 매칭 관련 운임 상세 정보 업데이트 (AP_INV_CANCEL_PKG.P_CANCEL_MATCH_OM_FREIGHT)
     */
    int updateOmFreightDetail(Map<String, Object> params);
}
