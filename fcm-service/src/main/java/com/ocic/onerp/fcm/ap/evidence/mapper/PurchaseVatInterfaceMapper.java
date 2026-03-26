/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PurchaseVatInterfaceMapper.java (fcm-service)
 * 설명        : 매입부가세 연동 Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.24 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.mapper;

import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceMoveData;
import com.ocic.onerp.fcm.ap.evidence.dto.request.PurchaseVatInterfaceSrchRequest;
import com.ocic.onerp.fcm.ap.evidence.dto.response.PurchaseVatInterfaceListResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface PurchaseVatInterfaceMapper {

  /**
   * 매입부가세 연동 목록 조회
   *
   * @param request 검색 조건
   * @return 매입부가세 연동 목록
   */
  List<PurchaseVatInterfaceListResponse> selectList(
      PurchaseVatInterfaceSrchRequest request);

  /**
   * 보관함 이동 (사용/취소 변경)
   * @param data 저장데이터
   * @return 이동 여부 (실패면 0)
   */
  Long moveList(PurchaseVatInterfaceMoveData data);

//  /**
//   * 매입부가세 연동 저장
//   * @param data 저장데이터
//   * @return 업데이트 여부 (실패면 0)
//   */
//  Long updateAcvat(PurchaseVatInterfaceSaveData data);

  String getVatDeptOrg(
      @Param("officeId") String officeId,
      @Param("orgId") String orgId
  );

}
