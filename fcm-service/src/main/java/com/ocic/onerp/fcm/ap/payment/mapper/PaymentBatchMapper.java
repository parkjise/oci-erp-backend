/**
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentBatchMapper.java
 * 설명        : 지급처리(일괄) MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.26 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import com.ocic.onerp.fcm.ap.payment.dto.request.PaymentBatchSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchDetailResponse;
import com.ocic.onerp.fcm.ap.payment.dto.response.PaymentBatchListResponse;

@Mapper
@Repository
public interface PaymentBatchMapper {

    /**
     * <pre>
     * 1. MethodName : selectPaymentBatchInqireList
     * 2. Description: 지급처리(일괄) 목록을 조회합니다.
     * </pre>
     */
    List<PaymentBatchListResponse> selectPaymentBatchInqireList(PaymentBatchSrchRequest request);

    /**
     * <pre>
     * 1. MethodName : selectPaymentBatchDetailList
     * 2. Description: 지급처리(일괄) 상세 목록을 조회합니다.
     * </pre>
     */
    List<PaymentBatchDetailResponse> selectPaymentBatchDetailList(PaymentBatchSrchRequest request);

    /**
     * <pre>
     * 1. MethodName : insertPaymentBatchHder
     * 2. Description: 지급처리(일괄) 헤더를 등록합니다.
     * </pre>
     */
    void insertPaymentBatchHder(PaymentBatchListResponse header);

    /**
     * <pre>
     * 1. MethodName : updatePaymentBatchHder
     * 2. Description: 지급처리(일괄) 헤더를 수정합니다.
     * </pre>
     */
    void updatePaymentBatchHder(PaymentBatchListResponse header);

    /**
     * <pre>
     * 1. MethodName : deletePaymentBatchHder
     * 2. Description: 지급처리(일괄) 헤더를 삭제합니다.
     * </pre>
     */
    void deletePaymentBatchHder(Long payTempId);

    /**
     * <pre>
     * 1. MethodName : getEmpDeptCode
     * 2. Description: 사원 부서 코드를 조회합니다.
     * </pre>
     */
    String getEmpDeptCode(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getPssnDept
     * 2. Description: 귀속 부서 코드를 조회합니다.
     * </pre>
     */
    String getPssnDept(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getDvsCode
     * 2. Description: DVS 코드를 조회합니다.
     * </pre>
     */
    String getDvsCode(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getOrgCode
     * 2. Description: 조직 코드를 조회합니다.
     * </pre>
     */
    String getOrgCode(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getCmetcName
     * 2. Description: 공통 코드 명을 조회합니다.
     * </pre>
     */
    String getCmetcName(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getAccName
     * 2. Description: 계정 명을 조회합니다.
     * </pre>
     */
    String getAccName(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getCmbankDefaultData
     * 2. Description: 기본 은행 데이터를 조회합니다.
     * </pre>
     */
    Map<String, Object> getCmbankData(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getPayGroupAccCode
     * 2. Description: 지급 그룹 계정 코드를 조회합니다.
     * </pre>
     */
    String getPayGroupAccCode(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : getCrtNoteNumData
     * 2. Description: 어음 번호 생성용 데이터를 조회합니다.
     * </pre>
     */
    Map<String, Object> getCrtNoteNumData(Map<String, Object> params);

    /**
     * <pre>
     * 1. MethodName : selectApprConfmInfo
     * 2. Description: 결재 승인 정보를 조회합니다.
     * </pre>
     */
    Map<String, Object> selectApprConfmInfo(Map<String, Object> params);
}
