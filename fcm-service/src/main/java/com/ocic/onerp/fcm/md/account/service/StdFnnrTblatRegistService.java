/*
 * 프로젝트 명  : ONERP
 * 파일 명     : StdFnnrTblatRegistService.java (fcm-service)
 * 설명        : 표준재무제표 등록 서비스
 * 변경이력    :
 * - 2025.12.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistDetailData;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistDetailSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistMainData;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistMainSaveRequest;
import com.ocic.onerp.fcm.md.account.dto.request.StdFnnrTblatRegistSrchRequest;
import com.ocic.onerp.fcm.md.account.dto.response.StdFnnrTblatRegistDetailListResponse;
import com.ocic.onerp.fcm.md.account.dto.response.StdFnnrTblatRegistMainListResponse;
import com.ocic.onerp.fcm.md.account.mapper.StdFnnrTblatRegistMapper;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class StdFnnrTblatRegistService {

  private final StdFnnrTblatRegistMapper stdFnnrTblatRegistMapper;

  /**
   * 표준재무제표 등록 메인 목록 조회
   * 
   * @param request 조회 요청
   * @return 표준재무제표 등록 메인 목록
   */
  @Transactional(readOnly = true)
  public List<StdFnnrTblatRegistMainListResponse> selectStdFnnrTblatRegistMainList(
      StdFnnrTblatRegistSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return stdFnnrTblatRegistMapper.selectStdFnnrTblatRegistMainList(request);
  }

  /**
   * 표준재무제표 등록 상세 목록 조회
   * 
   * @param request 조회 요청
   * @return 표준재무제표 등록 상세 목록
   */
  @Transactional(readOnly = true)
  public List<StdFnnrTblatRegistDetailListResponse> selectStdFnnrTblatRegistDetailList(
      StdFnnrTblatRegistSrchRequest request) {
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return stdFnnrTblatRegistMapper.selectStdFnnrTblatRegistDetailList(request);
  }

  /**
   * 표준재무제표 등록 메인 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveStdFnnrTblatRegistMain(
      StdFnnrTblatRegistMainSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    for (StdFnnrTblatRegistMainData main : request.getList()) {
      if ("C".equals(main.getRowStatus())) {
        // 생성
        stdFnnrTblatRegistMapper.insertStdFnnrTblatRegistMain(main);
      } else if ("U".equals(main.getRowStatus())) {
        // 수정
        stdFnnrTblatRegistMapper.updateStdFnnrTblatRegistMain(main);
      }
    }
  }

  /**
   * 표준재무제표 등록 상세 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveStdFnnrTblatRegistDetail(
      StdFnnrTblatRegistDetailSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    for (StdFnnrTblatRegistDetailData detail : request.getList()) {
      if ("C".equals(detail.getRowStatus())) {
        // 생성
        // 생성은 repType 이 필수임.
        if (detail.getRepType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].repType"});
        }
        // 생성은 repCde 가 필수임.
        if (detail.getRepCde() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].repCde"});
        }
        stdFnnrTblatRegistMapper.insertStdFnnrTblatRegistDetail(detail);
      } else if ("U".equals(detail.getRowStatus())) {
        // 수정
        // 수정은 ID가 필수임.
        if (detail.getId() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].id"});
        }
        stdFnnrTblatRegistMapper.updateStdFnnrTblatRegistDetail(detail);
      } else if ("D".equals(detail.getRowStatus())) {
        // 삭제
        // 삭제는 ID가 필수임.
        if (detail.getId() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].id"});
        }
        stdFnnrTblatRegistMapper.deleteStdFnnrTblatRegistDetail(detail);
      }
    }
  }
}

