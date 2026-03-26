/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessCanclPopupMapper.java (fcm-service)
 * 설명        : 지급처리 취소 팝업 MyBatis 매퍼 인터페이스
 * 변경이력    :
 * - 2026.02.23 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.popup.mapper;

import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ap.payment.popup.dto.request.PaymentProcessCanclPopupRequest;
import com.ocic.onerp.fcm.ap.payment.popup.dto.response.PaymentProcessCanclPopupResponse;

@Mapper
public interface PaymentProcessCanclPopupMapper {

    /**
     * 지급처리 취소 (백업용)
     */
    void cancelPaymentProcess(PaymentProcessCanclPopupRequest request);

    /**
     * 지급 마스터 조회
     */
    java.util.Map<String, Object> selectPaymentHeader(Long paymentId);

    /**
     * 회계전표 마스터 조회
     */
    java.util.Map<String, Object> selectGlSlipHeader(Long slpHeaderId);

    /**
     * 지급어음 조회
     */
    java.util.Map<String, Object> selectPayableNote(java.util.Map<String, Object> params);

    /**
     * 지급어음 삭제
     */
    int deletePayableNote(java.util.Map<String, Object> params);

    /**
     * 지급 시퀀스 조회
     */
    Long selectPaymentSequence();

    /**
     * 마이너스 지급 내역 생성
     */
    int insertMinusPayment(java.util.Map<String, Object> params);

    /**
     * 인보이스 지급 내역 조회
     */
    java.util.List<java.util.Map<String, Object>> selectInvoicePayments(Long paymentId);

    /**
     * 마이너스 인보이스 지급 내역 생성
     */
    int insertMinusInvoicePayment(java.util.Map<String, Object> params);

    /**
     * 인보이스 헤더 금액 업데이트
     */
    int updateInvoiceHeaderPaidAmount(java.util.Map<String, Object> params);

    /**
     * 보정된 지급일자 조회 (최대 지급일)
     */
    java.util.Date selectMaxPaidDate(java.util.Map<String, Object> params);

    /**
     * 원본 지급 내역 취소 정보 업데이트
     */
    int updateOriginalPaymentVoid(java.util.Map<String, Object> params);

    /**
     * 환율 조회
     */
    java.math.BigDecimal selectExchangeRateInqire(java.util.Map<String, Object> params);
}
