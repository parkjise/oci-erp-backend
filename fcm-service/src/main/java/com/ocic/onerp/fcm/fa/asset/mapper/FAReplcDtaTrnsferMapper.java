/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcDtaTrnsferMapper.java (fcm-service)
 * 설명        : 고정자산 대체자료 이관 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.mapper;

import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferProceedData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcDtaTrnsferSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcDtaTrnsferListResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface FAReplcDtaTrnsferMapper {

  /**
   * 고정자산 대체자료 이관 - 목록 조회
   *
   * @param request 검색 조건
   * @return 고정자산 대체자료 이관 목록
   */
  List<FAReplcDtaTrnsferListResponse> selectFAReplcDtaTrnsferList(
      FAReplcDtaTrnsferSrchRequest request);

  /**
   * 고정자산 대체자료 이관 - 목록 조회 전 재고자산(INV) 타입 미이관 포함시 재고자산(INV) 카운트
   *
   * @param request 검색 조건
   * @return 재고자산(INV) 카운트
   */
  Long selectCountInv(FAReplcDtaTrnsferSrchRequest request);

  /**
   * 고정자산 대체자료 이관 - 고정자산화 여부 조회
   *
   * @param data 고정자산 대체자료 이관 조회 단 건
   * @return 고정자산화 여부 (Y or N or NULL)
   */
  String selectIoChkOfFAReplcDtaTrnsfer(FAReplcDtaTrnsferListResponse data);

  /**
   * 고정자산 대체자료 이관/취소시 ID와 타입 지정한 목록 조회 - 지결(AP)
   *
   * @param request 검색 조건
   * @return 고정자산 대체자료 이관 목록
   */
  List<FAReplcDtaTrnsferListResponse> selectApOfFAReplcDtaTrnsferList(
      FAReplcDtaTrnsferSrchRequest request);

  /**
   * 고정자산 대체자료 이관/취소시 ID와 타입 지정한 목록 조회 - 지결(CIP)
   *
   * @param request 검색 조건
   * @return 고정자산 대체자료 이관 목록
   */
  List<FAReplcDtaTrnsferListResponse> selectCipOfFAReplcDtaTrnsferList(
      FAReplcDtaTrnsferSrchRequest request);

  /**
   * 고정자산 대체자료 이관/취소시 ID와 타입 지정한 목록 조회 - 재고자산(INV)
   *
   * @param request 검색 조건
   * @return 고정자산 대체자료 이관 목록
   */
  List<FAReplcDtaTrnsferListResponse> selectInvOfFAReplcDtaTrnsferList(
      FAReplcDtaTrnsferSrchRequest request);

  /**
   * 이관 진행시 한 신청에 함께 생성된 FIX_INTERFACE 가 같은 값을 가지는 MASS_ID
   *
   * @return FIX_INTERFACE.MASS_ID 에 들어갈 시퀀스값
   */
  Long getNextValOfMassId();

  /**
   * 이관 진행시 데이터별로 독립된 값을 가지는 INTERFACE_ID (PK)
   *
   * @return FIX_INTERFACE.INTERFACE_ID 에 들어갈 시퀀스값
   */
  Long getNextValOfFaInterfaceId();

  /**
   * 이관 신청 진행
   *
   * @param data 이관 신청 데이터
   */
  void proceedTrnsfer(FAReplcDtaTrnsferProceedData data);

  /**
   * 이관 신청 후 데이터 업데이트
   * @param data 이관 신청 데이터
   */
  void updateDataInProceedTrnsfer(FAReplcDtaTrnsferProceedData data);

  /**
   * 이관 취소 진행
   *
   * @param data 이관 취소 데이터
   */
  void cancelTrnsfer(FAReplcDtaTrnsferProceedData data);

  /**
   * 이관 취소 후 데이터 업데이트
   * @param data 이관 신청 데이터
   */
  void updateDataInCancelTrnsfer(FAReplcDtaTrnsferProceedData data);

}
