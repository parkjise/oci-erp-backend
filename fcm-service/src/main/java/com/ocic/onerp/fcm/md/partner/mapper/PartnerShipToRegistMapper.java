/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerShipToRegistMapper.java (fcm-service)
 * 설명        : 거래처 SHIP TO 등록 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.mapper;

import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToPopSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToSaveData;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerShipToSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToCustResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToListResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToPopSrchResponse;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerShipToShipResponse;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface PartnerShipToRegistMapper {

  /**
   * <pre>
   * 1. MethodName : selectBcncShipToList
   * 2. Description: 배송지(거래처 SHIP TO) 목록을 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return SHIP TO 목록
   */
  List<PartnerShipToListResponse> selectBcncShipToList(PartnerShipToSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : selectBcncShipToCust
   * 2. Description: 배송지(거래처 SHIP TO)의 거래처 정보를 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return 거래처 정보
   */
  PartnerShipToCustResponse selectBcncShipToCust(PartnerShipToSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : selectBcncShipToShip
   * 2. Description: 배송지(거래처 SHIP TO) 단일 조회합니다.
   * </pre>
   * 
   * @param request 검색 요청 DTO
   * @return SHIP 정보
   */
  PartnerShipToShipResponse selectBcncShipToShip(PartnerShipToSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : selectNextSeqBcncShipTo
   * 2. Description: 배송지(거래처 SHIP TO) 생성을 위한 시퀀스 값 조회
   * </pre>
   *
   * @return 시퀀스 값
   */
  Long selectNextSeqBcncShipTo();

  /**
   * <pre>
   * 1. MethodName : insertBcncShipTo
   * 2. Description: 거래처 SHIP TO를 등록합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void insertBcncShipTo(PartnerShipToSaveData header);

  /**
   * <pre>
   * 1. MethodName : updateBcncShipTo
   * 2. Description: 거래처 SHIP TO를 수정합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void updateBcncShipTo(PartnerShipToSaveData header);

  /**
   * <pre>
   * 1. MethodName : deleteBcncShipTo
   * 2. Description: 거래처 SHIP TO를 삭제합니다.
   * </pre>
   * 
   * @param header 헤더 정보
   */
  void deleteBcncShipTo(PartnerShipToSaveData header);

  /**
   * <pre>
   * 1. MethodName : searchBcncShopToList
   * 2. Description: 팝업 검색으로 거래처 SHIP TO를 검색합니다.
   * </pre>
   *
   * @param request 팝업 검색 요청 DTO
   * @return SHIP 정보
   */
  List<PartnerShipToPopSrchResponse> searchBcncShopToList(PartnerShipToPopSrchRequest request);
}




