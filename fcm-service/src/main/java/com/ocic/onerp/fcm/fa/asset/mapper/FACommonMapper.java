/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FACommonMapper.java (fcm-service)
 * 설명        : 고정자산 공통 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.fcm.fa.asset.dto.request.FAAssetMasterSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAFixCodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAAssetMasterListResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAFixCodeListResponse;

@Mapper
public interface FACommonMapper {

  /**
   * 고정자산 분류 목록 조회
   *
   * @param request 검색 조건
   * @return 고정자산 분류 목록
   */
  List<FAFixCodeListResponse> selectFixScodeList(FAFixCodeSrchRequest request);

  /**
   * 고정자산 팝업 목록 조회
   *
   * @param request 검색 조건
   * @return 고정자산 팝업 목록
   */
  List<FAAssetMasterListResponse> selectAssetMasterList(FAAssetMasterSrchRequest request);

  /**
   * 고정자산 대분류 팝업 목록 조회
   *
   * @param request 검색 조건
   * @return 고정자산 대분류 팝업 목록
   */
  List<FAFixCodeListResponse> selectFixLcodeList(FAFixCodeSrchRequest request);

  /**
   * 계정코드 실존 확인
   *
   * @param officeId 사무소ID
   * @param accCode 계정코드
   * @return 계정 수
   */
  Long selectCountAccount(
      @Param("officeId") String officeId,
      @Param("accCode") String accCode);

  /**
   * 공정코드 실존 확인
   *
   * @param officeId 사무소ID
   * @param costCode 공정코드
   * @return 공정코드 수
   */
  Long selectCountCostCode(
      @Param("officeId") String officeId,
      @Param("costCode") String costCode);

  /**
   * 프로젝트 실존 확인
   *
   * @param officeId 사무소ID
   * @param orgId 사업장
   * @param projectCode 프로젝트코드
   * @return 프로젝트 수
   */
  Long selectCountProject(
      @Param("officeId") String officeId,
      @Param("orgId") String orgId,
      @Param("projectCode") String projectCode);

}
