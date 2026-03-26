/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StdFnnrTblatRegistMapper.java (fcm-service)
 * 설명        : 표준재무제표 등록 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.mapper;

import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistDetailData;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistMainData;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.StdFnnrTblatRegistDetailListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.StdFnnrTblatRegistMainListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface StdFnnrTblatRegistMapper {
  
  /**
   * 표준재무제표 등록 메인 목록 조회
   * 
   * @param request 조회 요청
   * @return 표준재무제표 등록 메인 목록
   */
  List<StdFnnrTblatRegistMainListResponse> selectStdFnnrTblatRegistMainList(
      StdFnnrTblatRegistSrchRequest request);
  
  /**
   * 표준재무제표 등록 상세 목록 조회
   * 
   * @param request 조회 요청
   * @return 표준재무제표 등록 상세 목록
   */
  List<StdFnnrTblatRegistDetailListResponse> selectStdFnnrTblatRegistDetailList(
      StdFnnrTblatRegistSrchRequest request);

  /**
   * 표준재무제표 등록 메인 추가
   * 
   * @param main 메인 데이터
   */
  void insertStdFnnrTblatRegistMain(StdFnnrTblatRegistMainData main);
  
  /**
   * 표준재무제표 등록 메인 수정
   * 
   * @param main 메인 데이터
   */
  void updateStdFnnrTblatRegistMain(StdFnnrTblatRegistMainData main);
  
  /**
   * 표준재무제표 등록 상세 추가
   * 
   * @param detail 상세 데이터
   */
  void insertStdFnnrTblatRegistDetail(StdFnnrTblatRegistDetailData detail);
  
  /**
   * 표준재무제표 등록 상세 수정
   * 
   * @param detail 상세 데이터
   */
  void updateStdFnnrTblatRegistDetail(StdFnnrTblatRegistDetailData detail);
  
  /**
   * 표준재무제표 등록 상세 삭제
   * 
   * @param detail 상세 데이터
   */
  void deleteStdFnnrTblatRegistDetail(StdFnnrTblatRegistDetailData detail);
}

