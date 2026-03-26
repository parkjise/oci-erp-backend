/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SelngSlipInqireMapper.java (fcm-service)
 * 설명        : 매출전표 조회 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.XX : 최초 작성
 */
package com.ocic.onerp.fcm.ar.sales.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import com.ocic.onerp.fcm.ar.sales.dto.request.SelngSlipInqireSrchRequest;
import com.ocic.onerp.fcm.ar.sales.dto.response.SelngSlipInqireListResponse;

@Mapper
public interface SelngSlipInqireMapper {
  
  /**
   * 매출전표 목록 조회
   * 
   * @param request 검색 조건
   * @return 매출전표 목록
   */
  List<SelngSlipInqireListResponse> selectSelngSlipInqireList(SelngSlipInqireSrchRequest request);
}

