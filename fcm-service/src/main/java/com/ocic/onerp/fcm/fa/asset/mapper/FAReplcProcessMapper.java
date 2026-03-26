/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAReplcProcessMapper.java (fcm-service)
 * 설명        : 고정자산 대체처리 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.14 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.mapper;

import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAddAssetMasterData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAssetSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessAutoAccCdeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessCmetcSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessDvsCdeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessInsertAssetMasterData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSaveData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipDtlData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipHderData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSlipInterfaceData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSplitCloneData;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAReplcProcessSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessAssetHistoryResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessAssetMasterResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessCmetcResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAReplcProcessRowResponse;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;

@Mapper
public interface FAReplcProcessMapper {

  /**
   * 고정자산 대체처리 - 목록 조회
   *
   * @param request 검색 조건
   * @return 고정자산 대체처리 목록
   */
  List<FAReplcProcessRowResponse> selectFAReplcProcessList(FAReplcProcessSrchRequest request);

  /**
   * 고정자산 대체처리 - 총 CIP 금액 조회
   *
   * @param request 검색 조건
   * @return 총 CIP 금액
   */
  BigDecimal selectTotalOccurAmt(FAReplcProcessSrchRequest request);

  /**
   * 고정자산 대체처리 - 수정
   * @param data 저장 데이터
   */
  void updateFixInterface(FAReplcProcessSaveData data);

  /**
   * 고정자산 대체처리 삭제 (MANUAL)
   * @param officeId 사무소ID
   * @param interfaceId 자산PK
   */
  void deleteFixInterfaceManual(
      @Param("officeId") String officeId,
      @Param("interfaceId") BigDecimal interfaceId);

  /**
   * 고정자산 대체처리 삭제 (MANUAL) 시 원본에 원시취득금액 합산
   * @param officeId 사무소ID
   * @param originInterfaceId 원본PK
   * @param deletedAssetsCost 삭제된 항목의 원시취득금액
   */
  void updateOriginFixInterfaceInManualDelete(
      @Param("officeId") String officeId,
      @Param("originInterfaceId") BigDecimal originInterfaceId,
      @Param("deletedAssetsCost") BigDecimal deletedAssetsCost);

  /**
   * 고정자산 대체처리 삭제 (MANUAL 아닌)
   * @param officeId 사무소ID
   * @param originInterfaceId 원본PK
   * @param assetsCost 원시취득금액
   */
  void updateOriginFixInterfaceInNotManualDelete(
      @Param("officeId") String officeId,
      @Param("originInterfaceId") BigDecimal originInterfaceId,
      @Param("assetsCost") BigDecimal assetsCost);

  /**
   * 고정자산 대체처리 - id 목록 조회
   *
   * @param idList id 목록
   * @return 고정자산 대체처리 목록
   */
  List<FAReplcProcessRowResponse> selectFAReplcProcessListByIds(@Param("idList") Collection<BigDecimal> idList);

  /**
   * 고정자산 대체처리 - 전표 생성 > 이미 생성된 전표가 존재하는지 확인
   *
   * @param ackSlipId 회계전표ID
   * @return 기존에 존재하는 전표 수 (0보다 크면 존재)
   */
  Long checkExistGl(@Param("ackSlipId") BigDecimal ackSlipId);

  /**
   * 기본 비망가액 조회
   * @param officeId 사무소ID
   * @return 기본 비망가액
   */
  String getDefaultSalvageValue(@Param("officeId") String officeId);

  /**
   * 건설 중인 자산이거나 매뉴얼의 경우 사용하는 기본 대체계정 조회
   * @param officeId 사무소ID
   * @return 대변계정 - 건가_자산대체
   */
  String getDefaultApAcctCde(@Param("officeId") String officeId);

  /**
   * 고객명 조회
   * @param officeId 사무소ID
   * @param custno 고객번호
   * @return 고객명
   */
  String getCustName(@Param("officeId") String officeId, @Param("custno") String custno);

  /**
   * 자산 등재용 신규 자산번호
   * @return 시퀀스 nextval
   */
  Long selectAssetMasterSequenceNextVal();

  /**
   * 자산 등재
   * @param data 자산 등재 데이터
   */
  void insertAssetMaster(FAReplcProcessInsertAssetMasterData data);

  /**
   * 증감(add_to_asset)으로 기존 마스터에 증감
   * @param data 증감액 데이터
   */
  void addAssetMaster(FAReplcProcessAddAssetMasterData data);

  /**
   * 자산 등재 히스토리용 시퀀스
   * @return 시퀀스 nextval
   */
  Long selectAssetHistorySequenceNextVal();

  /**
   * 증감(add_to_asset)의 경우 사용하는 이전 최근 히스토리
   * @param request 검색조건
   * @return 자산이력
   */
  FAReplcProcessAssetHistoryResponse selectLatestAssetHistory(
      FAReplcProcessAssetSrchRequest request);

  /**
   * 기존 마스터 ID 조회
   * @param request 검색조건
   * @return 기존 마스터 ID
   */
  Long getAssetMasterId(FAReplcProcessAssetSrchRequest request);

  /**
   * 자산 등재 히스토리 입력
   * @param data 자산 등재 히스토리 데이터
   */
  void insertAssetHistory(FAReplcProcessAssetHistoryResponse data);

  /**
   * 자산 등재 후 고정자산 데이터 업데이트
   * @param data 고정자산 데이터
   */
  void updateAfterAssetsRegst(FAReplcProcessData data);

  /**
   * 자산의 전표ID 제거(해당 전표ID를 바라보던 모든 자산에서 제거)
   * @param ackSlipId 회계전표ID
   */
  void updateFixInterfaceClearAckSlipId(@Param("officeId") String officeId,
      @Param("ackSlipId") BigDecimal ackSlipId);

  /**
   * 자산 등재 취소 후 고정자산 데이터 업데이트
   * @param data 고정자산 데이터
   */
  void updateAfterAssetsCncl(FAReplcProcessData data);

  /**
   * 자산 등재 취소 중 취득인 경우 마스터 삭제
   * @param request 부합 조건
   */
  void deleteAssetMaster(FAReplcProcessAssetSrchRequest request);

  /**
   * 자산 등재 취소 중 히스토리 삭제
   * @param assetHistId PK
   */
  void deleteAssetHistory(@Param("assetHistId") BigDecimal assetHistId);


  /**
   * 단일 히스토리 전체내용 조회
   * @param assetHistId 히스토리ID
   * @return ROW
   */
  FAReplcProcessAssetHistoryResponse selectAssetHistoryOne(@Param("assetHistId") BigDecimal assetHistId);

  /**
   * 단일 마스터 전체내용 조회
   * @param masterId 마스터ID
   * @return ROW
   */
  FAReplcProcessAssetMasterResponse selectAssetMasterOne(@Param("masterId") BigDecimal masterId);

  /**
   * 단일 기타코드 내용 조회
   * @param request 검색조건(사무소ID, 타입코드, 상세타입코드)
   * @return ROW
   */
  FAReplcProcessCmetcResponse selectCmetcOne(FAReplcProcessCmetcSrchRequest request);

  /**
   * F_GET_RPSN_OFFICE
   * @param officeId 사무소ID
   * @return RPSN_OFFICE
   */
  String getRpsnOffice(@Param("officeId") String officeId);

  /**
   * F_GET_AUTO_ACC_CDE
   * @param request 검색조건
   * @return AUTO_ACC_CDE
   */
  String getAutoAccCde(FAReplcProcessAutoAccCdeSrchRequest request);

  /**
   * 전표 전기 여부 확인: 0보다 크면 전기된 전표 존재.
   * @param slpHeaderId 전표ID
   * @return 전기된 전표 수
   */
  Long selectCountPostedSlip(@Param("slpHeaderId") BigDecimal slpHeaderId);

  /**
   * 전표 헤더 삭제
   * @param slpHeaderId 전표ID
   */
  void deleteSlipHeader(@Param("slpHeaderId") BigDecimal slpHeaderId);

  /**
   * 전표 상세 삭제
   * @param slpHeaderId 전표ID
   */
  void deleteSlipDetail(@Param("slpHeaderId") BigDecimal slpHeaderId);

  /**
   * 전표생성 중간 경유 테이블 PK 시퀀스 얻기
   * @return GL_INTERFACE PK
   */
  Long selectGlInterfaceSequenceNextVal();

  /**
   * F_GET_DVS_CDE
   * @param request 검색조건
   * @return DVS_CDE
   */
  String getDvsCde(FAReplcProcessDvsCdeSrchRequest request);

  /**
   * F_GET_GL_SLIP_NEXT_SER
   * @param basicIsoDateStringGlDate yyyyMMdd
   * @return ACACKSLPH.SER_ACK_SLP, ACACKSLPD.SER_ACK_SLP 에 들어갈 시퀀스 값
   */
  Long getGlSlipNextSer(@Param("basicIsoDateStringGlDate") String basicIsoDateStringGlDate);

  /**
   * 전표 헤더 PK 용 시퀀스 얻기
   * @return 전표 헤더 PK 용 시퀀스
   */
  Long selectAcackslphSequnceNextVal();

  /**
   * 전표 헤더 생성
   * @param data 전표 헤더 데이터
   */
  void insertSlipHeader(FAReplcProcessSlipHderData data);

  /**
   * 전표 상세 생성
   * @param data 전표 상세 데이터
   */
  void insertSlipDetail(FAReplcProcessSlipDtlData data);

  /**
   * 전표 생성 중간 테이블 입력
   * @param data 입력 데이터
   */
  void insertGlInterface(FAReplcProcessSlipInterfaceData data);

  /**
   * 히스토리에 전표ID 기록
   * @param assetHistId 히스토리ID
   * @param accSlpId 전표ID
   */
  void updateAssetHistoryAccSlpId(
      @Param("assetHistId") BigDecimal assetHistId,
      @Param("accSlpId") BigDecimal accSlpId);

  /**
   * 자산에 전표ID 기록
   * @param interfaceId 자산ID
   * @param ackSlpId 전표ID
   */
  void updateFixInterfaceAckSlpId(
      @Param("interfaceId") BigDecimal interfaceId,
      @Param("ackSlpId") BigDecimal ackSlpId);

  /**
   * 전표 삭제시 히스토리에 전표ID 제거(해당 전표ID를 보던 모든 히스토리에서 제거)
   * @param accSlpId 전표ID
   */
  void updateAssetHistoryClearAccSlpId(@Param("accSlpId") BigDecimal accSlpId);

  /**
   * 분할 복제 생성
   * @param data 생성 데이터
   */
  void insertFixInterfaceBySplitClone(FAReplcProcessSplitCloneData data);

  /**
   * 병합 생성/취소
   * @param data 데이터
   */
  void mergeFixInterface(FAReplcProcessSaveData data);

}
