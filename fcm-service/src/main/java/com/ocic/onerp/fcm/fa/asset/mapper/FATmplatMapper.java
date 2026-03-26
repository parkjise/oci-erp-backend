/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FATmplatMapper.java (fcm-service)
 * 설명        : 고정자산 템플릿 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.06 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.mapper;

import com.ocic.onerp.fcm.fa.asset.dto.request.FATmplatSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.response.FATmplatListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FATmplatMapper {

  /**
   * 고정자산 템플릿 목록 조회
   *
   * @return 고정자산 템플릿 목록
   */
  List<FATmplatListResponse> selectFATmplatList();

  /**
   * 고정자산 템플릿 생성용 시퀀스 조회
   *
   * @return 고정자산 템플릿 생성용 시퀀스
   */
  Long selectSequenceNextVal();

  /**
   * 고정자산 템플릿 생성
   *
   * @param data 데이터
   */
  void insertFixTemplate(FATmplatSaveData data);
}
