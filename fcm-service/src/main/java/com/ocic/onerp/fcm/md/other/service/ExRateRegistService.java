/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistService.java (fcm-service)
 * 설명        : 환율 등록 서비스
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.ExRateRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.ExRateRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.ExRateRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.ExRateRegistCountResponse;
import com.ocic.onerp.fcm.md.other.dto.response.ExRateRegistListResponse;
import com.ocic.onerp.fcm.md.other.mapper.ExRateRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ExRateRegistService {

  private final ExRateRegistMapper exRateRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 환율 등록 메인 목록 조회
   * 
   * @param request 조회 요청
   * @return 환율 목록
   */
  @Transactional(readOnly = true)
  public List<ExRateRegistListResponse> selectExRateRegistList(ExRateRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // 목록 조회에서 날짜 범위 필수
    if (request.getAsDateFrom() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asDateFrom"});
    }
    if (request.getAsDateTo() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asDateTo"});
    }
    return exRateRegistMapper.selectExRateRegistList(request);
  }

  /**
   * 환율 등록 중복 건수 조회
   * 
   * @param request 조회 요청
   * @return 중복 건수
   */
  @Transactional(readOnly = true)
  public ExRateRegistCountResponse selectExRateRegistCount(ExRateRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // 중복 건수 조회 대상 날짜 필수
    if (request.getAsCopyTo() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asCopyTo"});
    }
    return exRateRegistMapper.selectExRateRegistCount(request);
  }

  /**
   * 환율 등록 메인 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveExRateRegist(
      HttpServletRequest httpServletRequest,
      ExRateRegistSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    
    log.info("환율 등록 메인 저장 시작");
    
    for (ExRateRegistData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      // EhgtRegistData는 모든 멤버변수가 필수값으로 Valid 검증 중.

      if ("C".equals(data.getRowStatus())) {
        exRateRegistMapper.insertExRateRegist(data);
      } else if ("U".equals(data.getRowStatus())) {
        exRateRegistMapper.updateExRateRegist(data);
      } else if ("D".equals(data.getRowStatus())) {
        exRateRegistMapper.deleteExRateRegist(data);
      }
    }
    
    log.info("환율 등록 메인 저장 완료");
  }

  /**
   * 환율 등록 복사
   * 
   * @param request 복사 요청
   * @return 복사 건수
   */
  @Transactional
  public Integer cloneExRateRegist(
      HttpServletRequest httpServletRequest,
      ExRateRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 원본 및 복사 목적지 날짜 필수
    if (request.getAsCopyFr() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asCopyFr"});
    }
    if (request.getAsCopyTo() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asCopyTo"});
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    
    log.info("환율 등록 복사 시작");
    
    // 기존 데이터 삭제
    exRateRegistMapper.deleteExRateRegistBeforeClone(request);

    // 원본 목록 가져옴
    request.setAsDateFrom(request.getAsCopyFr());
    request.setAsDateTo(request.getAsCopyFr());
    List<ExRateRegistListResponse> originalList =
        exRateRegistMapper.selectExRateRegistList(request);

    // 복제하여 생성
    for (ExRateRegistListResponse origin : originalList) {
      ExRateRegistData newData = ExRateRegistData.builder()
          .curDate(request.getAsCopyTo())
          .cur(origin.getCur())
          .exchg(origin.getExchg() != null ? String.valueOf(origin.getExchg()) : null)
          .exchgIn(origin.getExchgIn() != null ? String.valueOf(origin.getExchgIn()) : null)
          .antiUsd(origin.getAntiUsd() != null ? String.valueOf(origin.getAntiUsd()) : null)
          .exchgChg(origin.getExchgChg() != null ? String.valueOf(origin.getExchgChg()) : null)
          .remitOutRate(origin.getRemitOutRate() != null ? String.valueOf(origin.getRemitOutRate()) : null)
          .remitInRate(origin.getRemitInRate() != null ? String.valueOf(origin.getRemitInRate()) : null)
          .cashOutRate(origin.getCashOutRate() != null ? String.valueOf(origin.getCashOutRate()) : null)
          .cashInRate(origin.getCashInRate() != null ? String.valueOf(origin.getCashInRate()) : null)
          .viewRate(origin.getViewRate() != null ? String.valueOf(origin.getViewRate()) : null)
          .tcOutRate(origin.getTcOutRate() != null ? String.valueOf(origin.getTcOutRate()) : null)
          .attribute1(origin.getAttribute1())
          .attribute2(origin.getAttribute2())
          .attribute3(origin.getAttribute3())
          .attribute4(origin.getAttribute4())
          .attribute5(origin.getAttribute5())
          .attribute6(origin.getAttribute6())
          .attribute7(origin.getAttribute7())
          .attribute8(origin.getAttribute8())
          .attribute9(origin.getAttribute9())
          .attribute10(origin.getAttribute10())
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .build();
      exRateRegistMapper.insertExRateRegist(newData);
    }

    // 하나라도 CREATE가 실패했으면 중간에 예외 발생 및 Transaction 복구라서 결과적으로 원본 목록의 수와 같음.
    int resultCount = originalList.size();
    log.info("환율 등록 복사 완료: {}", resultCount);
    
    return resultCount;
  }

  /**
   * 현재 사용자 조회
   *
   * @return 현재 사용자 ID
   */
  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }
}
