/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctRegistMapper.java (fcm-service)
 * 설명        : 거래처 계좌 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.mapper;

import com.ocic.onerp.fcm.md.partner.dto.request.PartnerAcctSaveData;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerAcctSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerAcctListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerAcctMaxSeqResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface PartnerAcctRegistMapper {

  /**
   * <pre>
   * 1. MethodName : selectBcncAcnutList
   * 2. Description: 거래처 계좌 목록을 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return 계좌 목록
   */
  List<PartnerAcctListResponse> selectBcncAcnutList(PartnerAcctSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : selectBcncAcnutMaxSeq
   * 2. Description: 거래처 계좌 최대 순번을 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return 최대 순번
   */
  PartnerAcctMaxSeqResponse selectBcncAcnutMaxSeq(PartnerAcctSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : insertBcncAcnut
   * 2. Description: 거래처 계좌를 등록합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void insertBcncAcnut(PartnerAcctSaveData header);

  /**
   * <pre>
   * 1. MethodName : updateBcncAcnut
   * 2. Description: 거래처 계좌를 수정합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void updateBcncAcnut(PartnerAcctSaveData header);

  /**
   * <pre>
   * 1. MethodName : deleteBcncAcnut
   * 2. Description: 거래처 계좌를 삭제합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void deleteBcncAcnut(PartnerAcctSaveData header);

  /**
   * <pre>
   * 1. MethodName : updateBcncAcnutCustomer
   * 2. Description: 거래처 정보를 업데이트합니다 (Default 계좌 정보 반영).
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void updateBcncAcnutCustomer(PartnerAcctSaveData header);

  /**
   * <pre>
   * 1. MethodName : clearBcncAcnutCustomer
   * 2. Description: 거래처 정보의 계좌 정보를 초기화합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void clearBcncAcnutCustomer(PartnerAcctSaveData header);
}




