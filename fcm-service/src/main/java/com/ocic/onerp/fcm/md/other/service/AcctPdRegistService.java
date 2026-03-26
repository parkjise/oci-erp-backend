/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistService.java (fcm-service)
 * 설명        : 회계기간 등록 서비스
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.AcctPdRegistData;
import com.ocic.onerp.fcm.md.other.dto.request.AcctPdRegistSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctPdRegistSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistCopyNextYearResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistInitResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctPdRegistListResponse;
import com.ocic.onerp.fcm.md.other.mapper.AcctPdRegistMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AcctPdRegistService {

  private final AcctPdRegistMapper acctPdRegistMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 회계기간 등록 초기화 정보 조회
   * 
   * @param request 조회 요청
   * @return 초기화 정보
   */
  @Transactional(readOnly = true)
  public AcctPdRegistInitResponse selectAcctPdRegistInit(
      AcctPdRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    AcctPdRegistInitResponse response =
        acctPdRegistMapper.selectAcctPdRegistInit(request);
    if (response.getCount() == null
        || response.getCount() == 0L
        || response.getMin() == null
        || response.getMax() == null) {
      response.setResult("N");
    } else {
      response.setResult(response.getMax().equals(response.getMin()) ? "N" : "Y");
    }
    return response;
  }

  /**
   * 회계기간 등록 메인 목록 조회
   * 
   * @param request 조회 요청
   * @return 회계기간 목록
   */
  @Transactional(readOnly = true)
  public List<AcctPdRegistListResponse> selectAcctPdRegistList(
      AcctPdRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return acctPdRegistMapper.selectAcctPdRegistList(request);
  }

  /**
   * 회계기간 등록 메인 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveAcctPdRegist(
      HttpServletRequest httpServletRequest,
      AcctPdRegistSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    
    log.info("회계기간 등록 메인 저장 시작");
    
    for (AcctPdRegistData data : request.getList()) {
      data.setLastUpdatedBy(currentUser);
      data.setTerminalId(publicIp);

      // AcctPdRegistData는 모든 멤버변수가 필수값으로 Valid 검증 중.

      if ("C".equals(data.getRowStatus())) {
        acctPdRegistMapper.insertAcctPdRegist(data);
      } else if ("U".equals(data.getRowStatus())) {
        acctPdRegistMapper.updateAcctPdRegist(data);
      } else if ("D".equals(data.getRowStatus())) {
        acctPdRegistMapper.deleteAcctPdRegist(data);
      }
    }
    
    log.info("회계기간 등록 메인 저장 완료");
  }

  /**
   * 회계기간 등록 다음연도로 복사
   * 
   * @param request 복사 요청
   * @return 복사 결과
   */
  @Transactional
  public AcctPdRegistCopyNextYearResponse cloneAcctPdRegistNextYear(
      HttpServletRequest httpServletRequest,
      AcctPdRegistSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isBlank()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asOfficeId"});
    }
    if (request.getAsNextYear() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asNextYear"});
    }
    if (request.getAsYear() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asYear"});
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    
    log.info("회계기간 등록 다음연도로 복사 시작");

    // 기존 데이터 삭제
    acctPdRegistMapper.deleteAcctPdRegistNextYear(request);

    long diffYear =
        Long.parseLong(request.getAsNextYear()) - Long.parseLong(request.getAsYear());

    List<AcctPdRegistListResponse> originalList =
        acctPdRegistMapper.selectAcctPdRegistList(request);
    for (AcctPdRegistListResponse origin : originalList) {
      String newAdjustFlag = "N";
      if (origin.getAdjustFlag() != null) {
        newAdjustFlag = origin.getAdjustFlag();
      }
      LocalDate originDateF = LocalDate.parse(origin.getDateF(), DateTimeFormatter.ISO_LOCAL_DATE);
      LocalDate originDateT = LocalDate.parse(origin.getDateT(), DateTimeFormatter.ISO_LOCAL_DATE);
      LocalDate newDateF = originDateF.plusYears(diffYear);
      // 기간(To)는 항상 해당 월의 마지막 날짜.
      LocalDate newDateT = originDateT.plusYears(diffYear)
          .withDayOfMonth(1)
          .plusMonths(1L).minusDays(1L);
      /*
        기간(From)은 원본에서 년도만 올리는데,
        결산(adjustFlag)이 Y(!N)이면 해당 월의 마지막 날짜로 한다.
       */
      if (!"N".equals(newAdjustFlag)) {
        newDateF = newDateF
            .withDayOfMonth(1)
            .plusMonths(1L).minusDays(1L);
      }
      AcctPdRegistData newData = AcctPdRegistData.builder()
          .officeId(origin.getOfficeId())
          .accYear(request.getAsNextYear())
          .periodNum(origin.getPeriodNum() != null ? String.valueOf(origin.getPeriodNum()) : null)
          .periodName(String.format("%s-%s", request.getAsNextYear(), origin.getAccMonth()))
          .accMonth(origin.getAccMonth())
          .dateF(newDateF.format(DateTimeFormatter.ISO_LOCAL_DATE))
          .dateT(newDateT.format(DateTimeFormatter.ISO_LOCAL_DATE))
          .adjustFlag(newAdjustFlag)
          .realYear(request.getAsNextYear())
          .realMth(origin.getRealMth())
          .quarter(origin.getQuarter() != null ? String.valueOf(origin.getQuarter()) : null)
          .halfYearly(origin.getHalfYearly() != null ? String.valueOf(origin.getHalfYearly()) : null)
          .lastUpdatedBy(currentUser)
          .terminalId(publicIp)
          .build();
      acctPdRegistMapper.insertAcctPdRegist(newData);
    }

    // 하나라도 CREATE가 실패했으면 중간에 예외 발생 및 Transaction 복구라서 결과적으로 원본 목록의 수와 같음.
    int resultCount = originalList.size();
    log.info("회계기간 등록 다음연도로 복사 완료: {}", resultCount);

    return new AcctPdRegistCopyNextYearResponse(resultCount);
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
