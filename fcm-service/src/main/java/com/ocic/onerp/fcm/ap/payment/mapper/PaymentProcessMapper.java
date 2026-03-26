/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentProcessMapper.java
 * 설명        : 지급처리 관리 Mapper Interface
 * 변경이력    :
 * - 2026.02.13 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentProcessSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessDetailResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessHderResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentProcessListResponse;

@Mapper
public interface PaymentProcessMapper {

    /**
     * 지급처리 헤더 조회
     */
    PaymentProcessHderResponse selectPaymentProcessHder(PaymentProcessSrchRequest request);

    /**
     * 지급처리 목록 조회
     */
    List<PaymentProcessListResponse> selectPaymentProcessList(PaymentProcessSrchRequest request);

    /**
     * 지급처리 상세 목록 조회
     */
    List<PaymentProcessDetailResponse> selectPaymentProcessDetailList(PaymentProcessSrchRequest request);

    /**
     * 지급처리 헤더 저장 (Insert)
     */
    int insertPaymentProcessHder(PaymentProcessHderResponse header);

    /**
     * 지급처리 헤더 수정 (Update)
     */
    int updatePaymentProcessHder(PaymentProcessHderResponse header);

    /**
     * 지급처리 상세 저장 (Insert)
     */
    int insertPaymentProcessDetail(PaymentProcessDetailResponse detail);

    /**
     * 지급처리 상세 수정 (Update)
     */
    int updatePaymentProcessDetail(PaymentProcessDetailResponse detail);

    /**
     * 지급처리 상세 삭제 (Delete)
     */
    int deletePaymentProcessDetail(PaymentProcessDetailResponse detail);

    /**
     * 미지급 데이터 조회 (Unpaid Find)
     */
    List<Map<String, Object>> selectUnpaidFind(PaymentProcessSrchRequest request);

    /**
     * 지급 ID 시퀀스 조회
     */
    int selectAcpaymentSeq(Map<String, Object> params);

    /**
     * 지급 그룹 계정 코드 조회
     */
    String selectGetPayGroupAccCde(Map<String, Object> params);

    /**
     * 처리 부서 데이터 조회
     */
    Map<String, Object> selectPssnDeptData(Map<String, Object> params);

    /**
     * 일련번호 카운트 조회
     */
    Map<String, Object> selectCntSer(Map<String, Object> params);

    /**
     * 계정명 조회
     */
    String selectAccName(Map<String, Object> params);

}
