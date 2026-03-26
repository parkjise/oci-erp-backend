/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustBankAcctPopupMapper.java (fcm-service)
 * 설명        : 거래처은행계좌 팝업 MyBatis 매퍼 인터페이스
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ap.payment.popup.dto.request.CustBankAcctPopupSrchRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.CustBankAcctPopupListResponse;

@Mapper
public interface CustBankAcctPopupMapper {

    /**
     * 거래처은행계좌 목록 조회
     */
    List<CustBankAcctPopupListResponse> selectCustBankAcctList(CustBankAcctPopupSrchRequest request);
}
