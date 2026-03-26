/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankAcctRegistMapper.java (fcm-service)
 * 설명        : 은행계좌 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 * - 2026.02.02 : BankAcnutRegist → BankAcctRegist 명칭 변경
 */
package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.BankAcctRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.BankAcctRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.BankAcctRegistListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface BankAcctRegistMapper {

  /**
   * <pre>
   * 1. MethodName : selectBankAcctRegistList
   * 2. Description: 은행계좌 등록 메인 목록을 조회합니다.
   * </pre>
   *
   * @param searchRequest 검색 요청 DTO
   * @return 은행계좌 목록
   */
  List<BankAcctRegistListResponse> selectBankAcctRegistList(BankAcctRegistSrchRequest searchRequest);

  /**
   * <pre>
   * 1. MethodName : insertBankAcctRegist
   * 2. Description: 은행계좌를 등록합니다.
   * </pre>
   *
   * @param data 메인 데이터 DTO
   */
  void insertBankAcctRegist(BankAcctRegistData data);

  /**
   * <pre>
   * 1. MethodName : updateBankAcctRegist
   * 2. Description: 은행계좌를 수정합니다.
   * </pre>
   *
   * @param data 메인 데이터 DTO
   */
  void updateBankAcctRegist(BankAcctRegistData data);

  /**
   * <pre>
   * 1. MethodName : deleteBankAcctRegist
   * 2. Description: 은행계좌를 삭제합니다.
   * </pre>
   *
   * @param data 메인 데이터 DTO
   */
  void deleteBankAcctRegist(BankAcctRegistData data);
}
