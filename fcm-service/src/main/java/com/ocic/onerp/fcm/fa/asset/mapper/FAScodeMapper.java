/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAScodeMapper.java (fcm-service)
 * 설명        : 고정자산 세부분류 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.22 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.mapper;

import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAScodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAScodeResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;
import java.util.Set;

@Mapper
public interface FAScodeMapper {

  /**
   * 고정자산 세부분류 목록 조회
   * @param request 검색 조건
   * @return 고정자산 세부분류 목록
   */
  List<FAScodeResponse> selectFAScodeList(FAScodeSrchRequest request);

  /**
   * 고정자산 세부분류와 연결된 계정 조회
   * @param data 입력데이터
   * @return 계정 코드 셋
   */
  Set<String> getSelectedAcntCdeSet(FAScodeSaveData data);

  /**
   * 고정자산 세부분류 PK 시퀀스
   * @return
   */
  Long selectPKSequenceNextVal();

  /**
   * 고정자산 세부분류 추가
   * @param data 입력데이터
   */
  void insertFAScode(FAScodeSaveData data);

  /**
   * 고정자산 세부분류 수정
   * @param data 입력데이터
   */
  void updateFAScode(FAScodeSaveData data);

  /**
   * 고정자산 세부분류 삭제
   * @param data 입력데이터
   */
  void deleteFAScode(FAScodeSaveData data);
}
