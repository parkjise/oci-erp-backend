/*
 * 프로젝트 명  : ONERP
 * 파일 명     : UnconfFrgnApprMapper.java (fcm-service)
 * 설명        : 미확정외화채무 승인 관련 쿼리 매퍼 인터페이스
 * 변경이력    :
 * - 2026.02.11 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.mapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Mapper;
import com.ocic.onerp.fcm.ap.expense.dto.request.UnconfFrgnApprSrchRequest;
import com.ocic.onerp.fcm.ap.expense.dto.response.UnconfFrgnApprListResponse;

@Mapper
public interface UnconfFrgnApprMapper {

    /**
     * 미확정외화채무 승인 목록 조회
     */
    List<UnconfFrgnApprListResponse> selectUnconfFrgnApprList(
            UnconfFrgnApprSrchRequest request);

    /**
     * 당일 환율 정보 건수 조회
     */
    int selectExchgRateCount(Map<String, Object> param);

    /**
     * 당일 환율 정보 조회
     */
    BigDecimal selectExchgRate(Map<String, Object> param);

    /**
     * 지출결의 라인 건수 조회
     */
    int selectAcPayCtfdCount(Map<String, Object> param);

    /**
     * 지출결의 라인 데이터 업데이트 (환율 반영)
     */
    int updateAcPayCtfd(Map<String, Object> param);

    /**
     * 지출결의 라인 합계 금액 조회
     */
    BigDecimal selectOccurAmountSum(Map<String, Object> param);

    /**
     * 지출결의 헤더 데이터 업데이트 (환율 및 금액 반영)
     */
    int updateAcPayCtfh(Map<String, Object> param);
}
