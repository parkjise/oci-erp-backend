/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FACommonService.java (fcm-service)
 * 설명        : 고정자산 공통 서비스
 * 변경이력    :
 * - 2026.01.19 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.service;

import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAAssetMasterSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.request.FAFixCodeSrchRequest;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAAssetMasterListResponse;
import com.ocic.onerp.fcm.fa.asset.dto.response.FAFixCodeListResponse;
import com.ocic.onerp.fcm.fa.asset.mapper.FACommonMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class FACommonService {

  private final FACommonMapper fACommonMapper;

  /**
   * 고정자산 분류 목록 조회
   *
   * @return 고정자산 분류 목록
   */
  @Transactional(readOnly = true)
  public List<FAFixCodeListResponse> selectFixScodeList(FAFixCodeSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return fACommonMapper.selectFixScodeList(request);
  }

  /**
   * 고정자산 팝업 목록 조회
   *
   * @return 고정자산 팝업 목록
   */
  @Transactional(readOnly = true)
  public List<FAAssetMasterListResponse> selectAssetMasterList(
      FAAssetMasterSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return fACommonMapper.selectAssetMasterList(request);
  }

  /**
   * 고정자산 대분류 팝업 목록 조회
   *
   * @return 고정자산 대분류 팝업 목록
   */
  @Transactional(readOnly = true)
  public List<FAFixCodeListResponse> selectFixLcodeList(FAFixCodeSrchRequest request) {
    if (request.getAsOfficeId() == null) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return fACommonMapper.selectFixLcodeList(request);
  }

}
