/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluMapper.java (fcm-service)
 * 설명        : 외화평가 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.fcm.gl.settlement.dto.FrgnCurrRevaluEvaluationData;
import com.ocic.onerp.fcm.gl.settlement.dto.FrgnCurrRevaluEvaluationHeader;
import com.ocic.onerp.fcm.gl.settlement.dto.request.FrgnCurrRevaluSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluDetailListResponse;
import com.ocic.onerp.fcm.gl.settlement.dto.response.FrgnCurrRevaluHderListResponse;

@Mapper
public interface FrgnCurrRevaluMapper {
  
  /**
   * 외화평가 헤더 목록 조회
   * 
   * @param request 조회 요청
   * @return 외화평가 헤더 목록
   */
  List<FrgnCurrRevaluHderListResponse> selectFrgnCurrRevaluHderList(FrgnCurrRevaluSrchRequest request);
  
  /**
   * 외화평가 상세 목록 조회
   * 
   * @param request 조회 요청
   * @return 외화평가 상세 목록
   */
  List<FrgnCurrRevaluDetailListResponse> selectFrgnCurrRevaluDetailList(FrgnCurrRevaluSrchRequest request);
  
  /**
   * 외화평가 평가자료 조회 (AR, AP, GL)
   * 
   * @param officeId 사무소ID
   * @param glDate 회계일자
   * @param category 평가구분
   * @param gCurr 기준통화
   * @param pssnDept 귀속부서
   * @param orgId 사업장ID
   * @param dvs 사업부
   * @param lastEndDate 전년말일자
   * @return 평가자료 목록
   */
  List<FrgnCurrRevaluEvaluationData> selectFrgnCurrRevaluEvaluationData(
      @Param("officeId") String officeId,
      @Param("glDate") String glDate,
      @Param("category") String category,
      @Param("gCurr") String gCurr,
      @Param("pssnDept") String pssnDept,
      @Param("orgId") String orgId,
      @Param("dvs") String dvs,
      @Param("lastEndDate") String lastEndDate);
  
  /**
   * 외화평가 헤더 조회
   * 
   * @param frExEvalId 외화평가ID
   * @return 외화평가 헤더
   */
  FrgnCurrRevaluEvaluationHeader selectFrgnCurrRevaluEvaluationHeader(@Param("frExEvalId") Long frExEvalId);
  
  /**
   * 외화평가 헤더 조회 (전표ID로)
   * 
   * @param slpHeaderId 전표헤더ID
   * @return 외화평가 헤더
   */
  FrgnCurrRevaluEvaluationHeader selectFrgnCurrRevaluEvaluationHeaderBySlipId(@Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * 외화평가 시퀀스 다음값 조회
   * 
   * @return 시퀀스 다음값
   */
  Long getNextFrgnCurrRevaluId();
  
  /**
   * 외화평가 헤더 삽입
   * 
   * @param header 외화평가 헤더
   */
  void insertFrgnCurrRevaluHeader(FrgnCurrRevaluEvaluationHeader header);
  
  /**
   * 외화평가 상세 삽입
   * 
   * @param data 평가자료
   */
  void insertFrgnCurrRevaluDetail(Map<String, Object> data);
  
  /**
   * 외화평가 헤더 업데이트 (전표ID)
   * 
   * @param frExEvalId 외화평가ID
   * @param slpHeaderId 전표헤더ID
   */
  void updateFrgnCurrRevaluHeaderSlpId(@Param("frExEvalId") Long frExEvalId, @Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * 외화평가 헤더 업데이트 (Reverse 전표ID)
   * 
   * @param frExEvalId 외화평가ID
   * @param revSlpHeaderId Reverse 전표헤더ID
   */
  void updateFrgnCurrRevaluHeaderRevSlpId(@Param("frExEvalId") Long frExEvalId, @Param("revSlpHeaderId") Long revSlpHeaderId);
  
  /**
   * 외화평가 헤더 업데이트 (전표ID null)
   * 
   * @param frExEvalId 외화평가ID
   */
  void updateFrgnCurrRevaluHeaderSlpIdNull(@Param("frExEvalId") Long frExEvalId);
  
  /**
   * 외화평가 헤더 업데이트 (Reverse 전표ID null)
   * 
   * @param frExEvalId 외화평가ID
   */
  void updateFrgnCurrRevaluHeaderRevSlpIdNull(@Param("frExEvalId") Long frExEvalId);
  
  /**
   * 외화평가 상세 삭제
   * 
   * @param frExEvalId 외화평가ID
   */
  void deleteFrgnCurrRevaluDetail(@Param("frExEvalId") Long frExEvalId);
  
  /**
   * 외화평가 헤더 삭제
   * 
   * @param frExEvalId 외화평가ID
   */
  void deleteFrgnCurrRevaluHeader(@Param("frExEvalId") Long frExEvalId);
  
  /**
   * 전표 헤더 조회
   * 
   * @param slpHeaderId 전표헤더ID
   * @return 전표 헤더 정보
   */
  Map<String, Object> selectSlipHeader(@Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * 전표 헤더 시퀀스 다음값 조회
   * 
   * @return 시퀀스 다음값
   */
  Long getNextSlipHeaderId();
  
  /**
   * 전표 일련번호 조회
   * 
   * @param officeId 사무소ID
   * @param bltDate 건설일자
   * @return 최대 일련번호
   */
  Integer getMaxSlipSerial(@Param("officeId") String officeId, @Param("bltDate") String bltDate);
  
  /**
   * 전표 헤더 삽입
   * 
   * @param header 전표 헤더 정보
   */
  void insertSlipHeader(Map<String, Object> header);
  
  /**
   * 전표 상세 삽입
   * 
   * @param detail 전표 상세 정보
   */
  void insertSlipDetail(Map<String, Object> detail);
  
  /**
   * 전표 헤더 존재 여부 확인
   * 
   * @param slpHeaderId 전표헤더ID
   * @return 존재 여부
   */
  int countSlipHeader(@Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * 전표 전기 여부 확인
   * 
   * @param slpHeaderId 전표헤더ID
   * @return 전기된 건수
   */
  int countPostedSlip(@Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * 전표 상세 삭제
   * 
   * @param slpHeaderId 전표헤더ID
   */
  void deleteSlipDetail(@Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * 전표 헤더 삭제
   * 
   * @param slpHeaderId 전표헤더ID
   */
  void deleteSlipHeader(@Param("slpHeaderId") Long slpHeaderId);
  
  /**
   * 데이터베이스 함수 호출: f_get_cmetc_name
   * 
   * @param officeId 사무소ID
   * @param etcCdeType 코드타입
   * @param dtlEtcType 상세코드타입
   * @return 코드명
   */
  String getCmetcName(@Param("officeId") String officeId, 
      @Param("etcCdeType") String etcCdeType, 
      @Param("dtlEtcType") String dtlEtcType);
  
  /**
   * 데이터베이스 함수 호출: f_get_org_cde
   * 
   * @param officeId 사무소ID
   * @param deptCode 부서코드
   * @return 사업장코드
   */
  String getOrgCode(@Param("officeId") String officeId, @Param("deptCode") String deptCode);
  
  /**
   * 데이터베이스 함수 호출: f_get_dvs_cde
   * 
   * @param officeId 사무소ID
   * @param deptCode 부서코드
   * @return 사업부코드
   */
  String getDvsCode(@Param("officeId") String officeId, @Param("deptCode") String deptCode);
  
  /**
   * 데이터베이스 함수 호출: f_get_exchange_rate2
   * 
   * @param glDate 회계일자
   * @param curr 통화
   * @return 환율
   */
  java.math.BigDecimal getExchangeRate2(@Param("glDate") String glDate, @Param("curr") String curr);
  
  /**
   * 데이터베이스 함수 호출: f_get_ex_rate_cur_date
   * 
   * @param date 일자
   * @param curr 통화
   * @return 환율
   */
  java.math.BigDecimal getExRateCurDate(@Param("date") String date, @Param("curr") String curr);
  
  /**
   * 데이터베이스 함수 호출: f_get_curr_precision
   * 
   * @param officeId 사무소ID
   * @param curr 통화
   * @return 정밀도
   */
  Integer getCurrPrecision(@Param("officeId") String officeId, @Param("curr") String curr);
  
  /**
   * 데이터베이스 함수 호출: f_get_gl_slip_next_ser
   * 
   * @param bltDate 건설일자
   * @return 다음 일련번호
   */
  Integer getGlSlipNextSer(@Param("bltDate") String bltDate);
  
  /**
   * 데이터베이스 함수 호출: f_get_auto_acc_cde
   * 
   * @param officeId 사무소ID
   * @param evaluationType 평가구분
   * @param journalType 전표타입
   * @param fxType 외화타입
   * @param evaluateType 평가타입
   * @return 계정코드
   */
  String getAutoAccCode(@Param("officeId") String officeId,
      @Param("evaluationType") String evaluationType,
      @Param("journalType") String journalType,
      @Param("fxType") String fxType,
      @Param("evaluateType") String evaluateType);
  
  /**
   * 데이터베이스 함수 호출: f_get_auto_post_yn
   * 
   * @param officeId 사무소ID
   * @param slipSrc 전표원천
   * @return 자동전기여부
   */
  String getAutoPostYn(@Param("officeId") String officeId, @Param("slipSrc") String slipSrc);
  
  /**
   * 직원 부서 조회
   * 
   * @param empCode 직원코드
   * @return 부서코드
   */
  String getEmployeeDept(@Param("empCode") String empCode);
  
  /**
   * 외화평가 상세 목록 조회 (전표생성용)
   * 
   * @param frExEvalId 외화평가ID
   * @return 평가 상세 목록
   */
  List<Map<String, Object>> selectFrgnCurrRevaluDetailForSlip(@Param("frExEvalId") Long frExEvalId);
  
  /**
   * 외화평가 손익 합계 조회 (전표생성용)
   * 
   * @param frExEvalId 외화평가ID
   * @return 손익 합계 목록
   */
  List<Map<String, Object>> selectFrgnCurrRevaluGainLossSum(@Param("frExEvalId") Long frExEvalId);
  
  /**
   * 외화평가 상세 invoice_seq 업데이트
   * 
   * @param frExEvalId 외화평가ID
   * @param invoiceId 송장ID
   * @param invoiceSeq 송장순번
   */
  void updateFrgnCurrRevaluDetailInvoiceSeq(@Param("frExEvalId") Long frExEvalId,
      @Param("invoiceId") Long invoiceId,
      @Param("invoiceSeq") Integer invoiceSeq);
  
  /**
   * 계정코드 정보 조회
   * 
   * @param officeId 사무소ID
   * @param accCode 계정코드
   * @return 계정코드 정보
   */
  Map<String, Object> selectAccountCode(@Param("officeId") String officeId, @Param("accCode") String accCode);
  
  /**
   * 전표 상세 목록 조회
   * 
   * @param slpHeaderId 전표헤더ID
   * @return 전표 상세 목록
   */
  List<Map<String, Object>> selectSlipDetailList(@Param("slpHeaderId") Long slpHeaderId);
}

