package com.ocic.onerp.fcm.ap.expense.popup.mapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.Map;

@Mapper
public interface ExpenseCopyPopupMapper {

    /**
     * 전표 복사 가능 여부 체크
     */
    Map<String, Object> selectCopyableStatus(Map<String, Object> params);

    /**
     * 다음 일련번호 조회 (F_GET_AP_INV_NEXT_SER)
     */
    Integer selectApInvoiceNextSer(String glDate);

    /**
     * 다음 인보이스 ID 조회 (ACPAYCTFH_S.NEXTVAL)
     */
    String selectNextInvoiceId();

    /**
     * 헤더 복사 및 생성
     */
    void insertHeaderFromOriginal(Map<String, Object> params);

    /**
     * 상세 복사 및 생성
     */
    void insertDetailFromOriginal(Map<String, Object> params);

    /**
     * 부가세 복사 및 생성
     */
    void insertVatFromOriginal(Map<String, Object> params);
}
