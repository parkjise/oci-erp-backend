/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrepaidExpenseCreateMapper.java (fcm-service)
 * 설명        : 선급비용자료생성 Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.04 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseCreateHeaderData;
import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseCreateDetailData;
import com.ocic.onerp.fcm.gl.settlement.dto.PrepaidExpenseCreateInvoiceLineData;
import com.ocic.onerp.fcm.gl.settlement.dto.request.PrepaidExpenseCreateSrchRequest;
import com.ocic.onerp.fcm.gl.settlement.dto.response.PrepaidExpenseCreateListResponse;

@Mapper
public interface PrepaidExpenseCreateMapper {
  
  /**
   * 선급비용자료생성 목록 조회
   * 
   * @param request 조회 요청
   * @return 선급비용자료생성 목록
   */
  List<PrepaidExpenseCreateListResponse> selectPrepaidExpenseCreateList(PrepaidExpenseCreateSrchRequest request);
  
  /**
   * 선급비용자료생성 신규자료검색
   * 
   * @param request 조회 요청
   * @return 선급비용자료생성 목록
   */
  List<PrepaidExpenseCreateListResponse> selectNewPrepaidExpenseCreateList(PrepaidExpenseCreateSrchRequest request);
  
  /**
   * 선급비용자료생성 헤더 삽입
   * 
   * @param header 헤더 데이터
   */
  void insertPrepaidExpenseCreateHeader(PrepaidExpenseCreateHeaderData header);
  
  /**
   * 선급비용자료생성 헤더 삭제
   * 
   * @param header 헤더 데이터
   */
  void deletePrepaidExpenseCreateHeader(PrepaidExpenseCreateHeaderData header);
  
  /**
   * 선급비용자료생성 상세 삽입
   * 
   * @param detail 상세 데이터
   */
  void insertPrepaidExpenseCreateDetail(PrepaidExpenseCreateDetailData detail);
  
  /**
   * 선급비용자료생성 상세 삭제
   * 
   * @param detail 상세 데이터
   */
  void deletePrepaidExpenseCreateDetail(PrepaidExpenseCreateDetailData detail);
  
  /**
   * 자료 생성 및 삭제 시 prepaid_exp 구분값 변경 Y/N
   * 
   * @param invoiceLine 인보이스라인 데이터
   */
  void updateInvoiceLinePrepaidExp(PrepaidExpenseCreateInvoiceLineData invoiceLine);
}

