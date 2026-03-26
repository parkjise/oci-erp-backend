/*
 * 프로젝트 명  : ONERP
 * 파일 명     : GlInterfaceMapper.java (fcm-service)
 * 설명        : GL 인터페이스 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.intrfc.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface GlInterfaceMapper {
  
  /**
   * GL_INTERFACE JOB_ID 생성
   * 
   * @return JOB_ID
   */
  String getNextGlJobId();

  /**
   * GL_INTERFACE 삽입
   * 
   * @param glInterface GL_INTERFACE 데이터
   */
  void insertGlInterface(Map<String, Object> glInterface);

  /**
   * GL_INTERFACE 헤더 조회
   * 
   * @param jobId 작업ID
   * @return 헤더 정보
   */
  Map<String, Object> selectGlInterfaceHeader(@Param("jobId") String jobId);

  /**
   * GL_INTERFACE 상세 조회
   * 
   * @param jobId 작업ID
   * @return 상세 목록
   */
  List<Map<String, Object>> selectGlInterfaceDetail(@Param("jobId") String jobId);

  /**
   * GL_INTERFACE 상태 업데이트
   * 
   * @param jobId 작업ID
   * @param fromStatus 원래 상태
   * @param toStatus 변경 상태
   */
  void updateGlInterfaceStatus(@Param("jobId") String jobId,
      @Param("fromStatus") String fromStatus,
      @Param("toStatus") String toStatus);

  /**
   * GL_INTERFACE 삭제
   * 
   * @param jobId 작업ID
   */
  void deleteGlInterface(@Param("jobId") String jobId);

  /**
   * 전표 헤더 시퀀스 다음값 조회
   * 
   * @return 시퀀스 다음값
   */
  Long getNextSlipHeaderId();

  /**
   * 전표 일련번호 조회
   * 
   * @param bltDate 건설일자
   * @return 다음 일련번호
   */
  Integer getGlSlipNextSer(@Param("bltDate") String bltDate);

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
   * 계정코드 정보 조회
   * 
   * @param officeId 사무소ID
   * @param accCode 계정코드
   * @return 계정코드 정보
   */
  Map<String, Object> selectAccountCode(@Param("officeId") String officeId, @Param("accCode") String accCode);

  /**
   * 데이터베이스 함수 호출: f_get_auto_post_yn
   * 
   * @param officeId 사무소ID
   * @param slipSrc 전표원천
   * @return 자동전기여부
   */
  String getAutoPostYn(@Param("officeId") String officeId, @Param("slipSrc") String slipSrc);

  /**
   * GL_INTERFACE 차변/대변 금액 합계 조회 (검증용)
   * 
   * @param jobId 작업ID
   * @return 차변/대변 금액 합계 (KEY: amountDr, amountCr)
   */
  Map<String, Object> selectGlInterfaceAmountSum(@Param("jobId") String jobId);

  /**
   * 계정코드 활성화 여부 확인 (검증용)
   * 
   * @param accCode 계정코드
   * @return 활성화된 계정코드 건수
   */
  int countActiveAccountCode(@Param("accCode") String accCode);
}
