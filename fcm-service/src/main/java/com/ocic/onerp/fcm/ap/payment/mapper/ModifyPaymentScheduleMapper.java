/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ModifyPaymentScheduleMapper.java (fcm-service)
 * 설명        : 지급예정자료수정 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.mapper;

import com.ocic.onerp.fcm.ap.payment.dto.request.ModifyPaymentScheduleSaveData;
import com.ocic.onerp.fcm.ap.payment.dto.request.ModifyPaymentScheduleSrchRequest;
import com.ocic.onerp.fcm.ap.payment.dto.response.ModifyPaymentScheduleListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface ModifyPaymentScheduleMapper {

  /**
   * 지급예정자료수정 목록 조회
   *
   * @param request 검색 조건
   * @return 지급예정자료수정 목록
   */
  List<ModifyPaymentScheduleListResponse> selectModifyPaymentScheduleList(
      ModifyPaymentScheduleSrchRequest request);

  /**
   * 지급예정자료수정 업데이트
   *
   * @param saveData 저장 데이터
   */
  void updateModifyPaymentScheduleList(ModifyPaymentScheduleSaveData saveData);

}
