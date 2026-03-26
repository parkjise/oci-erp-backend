/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseSettlementMapper.java (fcm-service)
 * 설명        : 선급비용 정산 처리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.10 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseSettlementDetailData;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseSettlementProcRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseSettlementSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseSettlementDetailResponse;

@Mapper
@Repository
public interface PrepaidExpenseSettlementMapper {
  
  /**
   * <pre>
   * 1. MethodName : selectPrepaidExpenseSettlementDetailList
   * 2. Description: 선급비용 정산 처리 상세 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 상세 목록
   */
  List<PrepaidExpenseSettlementDetailResponse> selectPrepaidExpenseSettlementDetailList(PrepaidExpenseSettlementSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : updatePrepaidExpenseSettlementGlgu
   * 2. Description: 선급비용 정산 처리 GL 수기처리 여부를 업데이트합니다.
   * </pre>
   * 
   * @param detailRows 상세 데이터
   */
  void updatePrepaidExpenseSettlementGlgu(List<PrepaidExpenseSettlementDetailResponse> detailRows);
  
  /**
   * <pre>
   * 1. MethodName : selectPrepaidExpenseSettlementDetailData
   * 2. Description: 선급비용 정산 처리 전표 생성을 위한 PREPAID_EXP_DTL 데이터를 조회합니다.
   * </pre>
   * 
   * @param procRequest 프로시저 요청 DTO
   * @return PREPAID_EXP_DTL 데이터 목록
   */
  List<PrepaidExpenseSettlementDetailData> selectPrepaidExpenseSettlementDetailData(PrepaidExpenseSettlementProcRequest procRequest);
  
  /**
   * <pre>
   * 1. MethodName : updatePrepaidExpDtlSlipId
   * 2. Description: PREPAID_EXP_DTL의 ACK_SLP_ID와 CREATION_YN을 업데이트합니다.
   * </pre>
   * 
   * @param officeId 사무소ID
   * @param orgId 조직ID
   * @param dept 부서코드
   * @param date 작성일자
   * @param serPayCertf 작성순번
   * @param seqPayCertf 작성세부순번
   * @param applyYm 적용년월
   * @param slpHeaderId 전표헤더ID
   */
  void updatePrepaidExpDtlSlipId(@Param("officeId") String officeId,
      @Param("orgId") String orgId,
      @Param("dept") String dept,
      @Param("date") String date,
      @Param("serPayCertf") String serPayCertf,
      @Param("seqPayCertf") String seqPayCertf,
      @Param("applyYm") String applyYm,
      @Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * <pre>
   * 1. MethodName : selectPrepaidExpenseSettlementDetailBySlipId
   * 2. Description: 전표 취소를 위한 PREPAID_EXP_DTL 데이터를 조회합니다 (ACK_SLP_ID로).
   * </pre>
   * 
   * @param slpHeaderId 전표헤더ID
   * @return PREPAID_EXP_DTL 데이터 목록
   */
  List<PrepaidExpenseSettlementDetailData> selectPrepaidExpenseSettlementDetailBySlipId(@Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * <pre>
   * 1. MethodName : updatePrepaidExpDtlSlipCancel
   * 2. Description: PREPAID_EXP_DTL의 ACK_SLP_ID를 NULL로, CREATION_YN을 'N'으로 업데이트합니다.
   * </pre>
   * 
   * @param slpHeaderId 전표헤더ID
   */
  void updatePrepaidExpDtlSlipCancel(@Param("slpHeaderId") Long slpHeaderId);
}

