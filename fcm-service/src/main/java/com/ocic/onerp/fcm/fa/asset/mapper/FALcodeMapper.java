/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FALcodeMapper.java (fcm-service)
 * 설명        : 고정자산 대분류 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.mapper;

import com.ocic.onerp.fcm.fa.asset.dto.request.FALcodeSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FALcodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FALcodeResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FALcodeMapper {

  /**
   * 고정자산 대분류 목록 조회
   * @param request 검색 조건
   * @return 고정자산 대분류 목록
   */
  List<FALcodeResponse> selectFALcodeList(FALcodeSrchRequest request);

  /**
   * 고정자산 대분류 기존 PK 겹치는지 확인
   * @param data 입력데이터
   * @return 존재 수. 존재한다면 1.
   */
  Long selectCountLcodePK(FALcodeSaveData data);

  /**
   * 고정자산 대분류 추가
   * @param data 입력데이터
   */
  void insertFALcode(FALcodeSaveData data);

  /**
   * 고정자산 대분류 수정
   * @param data 입력데이터
   */
  void updateFALcode(FALcodeSaveData data);

  /**
   * 고정자산 대분류 삭제
   * @param data 입력데이터
   */
  void deleteFALcode(FALcodeSaveData data);

}
