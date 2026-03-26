/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerRegistMapper.java (fcm-service)
 * 설명        : 거래처 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.01 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.mapper;

import com.ocic.onerp.fcm.md.partner.dto.request.PartnerPK;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerSaveData;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.IpsSsuglInsertData;
import com.ocic.onerp.fcm.md.partner.dto.request.IpsSsupiInsertData;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerDetailResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerInsertInfoResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface PartnerRegistMapper {

  /**
   * <pre>
   * 1. MethodName : selectPartnerList
   * 2. Description: 거래처 등록 목록을 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return 거래처 목록
   */
  List<PartnerListResponse> selectPartnerList(PartnerSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : selectPartnerDetailList
   * 2. Description: 거래처 등록 상세 정보를 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return 거래처 상세 정보
   */
  List<PartnerDetailResponse> selectPartnerDetailList(PartnerSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : selectPartnerShipList
   * 2. Description: 거래처 등록 배송지 목록을 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return 배송지 목록
   */
  List<PartnerShipResponse> selectPartnerShipList(PartnerSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : insertPartner
   * 2. Description: 거래처를 등록합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void insertPartner(PartnerSaveData header);

  /**
   * <pre>
   * 1. MethodName : selectPartnerNextCustno
   * 2. Description: SEQUENCE를 사용하지 않는 APPS.CD_CUSTOMER의 새로운 CUSTNO 조회
   * </pre>
   *
   * @return APPS.CD_CUSTOMER에 생성할 새로운 CUSTNO
   */
  String selectPartnerNextCustno();

  /**
   * <pre>
   * 1. MethodName : updatePartner
   * 2. Description: 거래처를 수정합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void updatePartner(PartnerSaveData header);

  /**
   * <pre>
   * 1. MethodName : deletePartner
   * 2. Description: 거래처를 삭제합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void deletePartner(PartnerSaveData header);

  /**
   * <pre>
   * 1. MethodName : selectPartnerInsertInfo
   * 2. Description: 거래처 등록 입력 관련 정보를 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return 입력 관련 정보
   */
  PartnerInsertInfoResponse selectPartnerInsertInfo(PartnerSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : searchPartnerList
   * 2. Description: 팝업 검색으로 거래처를 검색합니다.
   * </pre>
   *
   * @param request 검색 요청 DTO
   * @return 배송지 목록
   */
  List<PartnerDetailResponse> searchPartnerList(PartnerSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : deleteExistIpsSsugl
   * 2. Description: 기존 트리거 APPS.CD_CUSTOMER_TRG 동작 중 IPS.SSUGL INSERT 전 기존 자료 제거.
   * </pre>
   *
   * @param partnerPK 거래처 PK
   */
  void deleteExistIpsSsugl(PartnerPK partnerPK);

  /**
   * <pre>
   * 1. MethodName : insertIpsSsugl
   * 2. Description: 기존 트리거 APPS.CD_CUSTOMER_TRG 동작 중 IPS.SSUGL INSERT.
   * </pre>
   *
   * @param data IPS.SSUGL 입력 정보
   */
  void insertIpsSsugl(IpsSsuglInsertData data);

  /**
   * <pre>
   * 1. MethodName : deleteExistIpsSsupi
   * 2. Description: 기존 트리거 APPS.CD_CUSTOMER_TRG 동작 중 IPS.SSUPI INSERT 전 기존 자료 제거.
   * </pre>
   *
   * @param partnerPK 거래처 PK
   */
  void deleteExistIpsSsupi(PartnerPK partnerPK);

  /**
   * <pre>
   * 1. MethodName : insertIpsSsupi
   * 2. Description: 기존 트리거 APPS.CD_CUSTOMER_TRG 동작 중 IPS.SSUPI INSERT.
   * </pre>
   *
   * @param data IPS.SSUPI 입력 정보
   */
  void insertIpsSsupi(IpsSsupiInsertData data);
}

