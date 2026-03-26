/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageService.java (fcm-service)
 * 설명        : 회계달력 관리 서비스
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.common.util.IpUtil;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageCaldrData;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageCaldrSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageDateRangeTarget;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageRestdeData;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageRestdeSaveRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageSrchRequest;
import com.ocic.onerp.fcm.md.other.dto.request.AcctCaldrManageStrDateRangeTarget;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageCaldrIdResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageCaldrListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageRestdeListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageSolcDateData;
import com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageSolcDateResponse;
import com.ocic.onerp.fcm.md.other.mapper.AcctCaldrManageMapper;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import static com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageRestdeListResponse.SOLAR_LUNAR_TYPE___LUNAR;
import static com.ocic.onerp.fcm.md.other.dto.response.AcctCaldrManageRestdeListResponse.SOLAR_LUNAR_TYPE___SOLAR;

@Slf4j
@Service
@RequiredArgsConstructor
public class AcctCaldrManageService {

  private final AcctCaldrManageMapper acctCaldrManageMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 회계달력 관리 달력 목록 조회
   * 
   * @param request 조회 요청
   * @return 달력 목록
   */
  @Transactional(readOnly = true)
  public List<AcctCaldrManageCaldrListResponse> selectAcctCaldrManageCaldrList(
      AcctCaldrManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return acctCaldrManageMapper.selectAcctCaldrManageCaldrList(request);
  }

  /**
   * 회계달력 관리 휴일 목록 조회
   * 
   * @param request 조회 요청
   * @return 휴일 목록
   */
  @Transactional(readOnly = true)
  public List<AcctCaldrManageRestdeListResponse> selectAcctCaldrManageRestdeList(
      AcctCaldrManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    // 휴일 목록 조회는 기준일의 전체 년도를 보여줌.
    LocalDate startDateOfYear = LocalDate
        .of(request.getDateAsStndDate().getYear(), Month.JANUARY, 1);
    request.setAsStndDate(startDateOfYear.format(DateTimeFormatter.ISO_LOCAL_DATE));
    return acctCaldrManageMapper.selectAcctCaldrManageRestdeList(request);
  }

  /**
   * 회계달력 관리 달력ID 조회
   * 
   * @param request 조회 요청
   * @return 달력ID
   */
  @Transactional(readOnly = true)
  public AcctCaldrManageCaldrIdResponse selectAcctCaldrManageCaldrId(
      AcctCaldrManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return acctCaldrManageMapper.selectAcctCaldrManageCaldrId(request);
  }

  /**
   * 회계달력 관리 음력일자 조회
   * 
   * @param request 조회 요청
   * @return 음력일자
   */
  @Transactional(readOnly = true)
  public AcctCaldrManageSolcDateResponse selectAcctCaldrManageSolcDate(
      AcctCaldrManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return acctCaldrManageMapper.selectAcctCaldrManageSolcDate(request);
  }

  /**
   * 회계달력 관리 달력 생성
   * 프로시저 P_GL_CALENDAR_CREATE를 Java로 변환
   * 
   * @param request 생성 요청
   */
  @Transactional
  public void createAcctCaldrManageCaldr(
      HttpServletRequest httpServletRequest,
      AcctCaldrManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    if (request.getAsStndDate() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asStndDate"});
    }
    
    log.info("회계달력 관리 달력 생성 시작");

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    if (request.getTransCalendarId() == null) {
      // 달력ID 조회
      AcctCaldrManageCaldrIdResponse cldrIdResponse =
          acctCaldrManageMapper.selectAcctCaldrManageCaldrId(request);
      if (cldrIdResponse == null || cldrIdResponse.getGlCalendarId() == null) {
        throw new OnerpBizException(ErrorCode.INVALID_INPUT, "달력ID를 찾을 수 없습니다.");
      }
      String glCalendarId = String.valueOf(cldrIdResponse.getGlCalendarId());
      request.setTransCalendarId(glCalendarId);
    }

    AcctCaldrManageDateRangeTarget dateRangeTarget = new AcctCaldrManageDateRangeTarget(
        request.getTransCalendarId(), request.getDateAsStndDate()
    );

    {
      // 기존 데이터 삭제
      acctCaldrManageMapper.deleteAcctCaldrManageCaldrByDateRange(dateRangeTarget);
    }

    // 기준일 년도 휴일들 가져와 둠
    List<AcctCaldrManageRestdeListResponse> holidayList =
        acctCaldrManageMapper.selectAcctCaldrManageRestdeList(request);
    HashMap<LocalDate, AcctCaldrManageRestdeListResponse> holidayMap = new HashMap<>();
    for (AcctCaldrManageRestdeListResponse holiday : holidayList) {
      holidayMap.put(holiday.getOffDate(), holiday);
    }

    // 기준일부터 12월 31일까지 매일 증가시키며 정보 생성(휴일 존재하면 휴일 정보 삽입)
    LocalDate thisDate = dateRangeTarget.getFromDate();
    LocalDate lastDate = dateRangeTarget.getToDate();
    while (thisDate.isBefore(lastDate)) {
      AcctCaldrManageRestdeListResponse holidayOrNull = holidayMap.get(thisDate);
      AcctCaldrManageCaldrData cldrData = new AcctCaldrManageCaldrData(
          dateRangeTarget.getTransCalendarId(),
          thisDate,
          holidayOrNull
      );
      cldrData.setLastUpdatedBy(currentUser);
      cldrData.setTerminalId(publicIp);
      acctCaldrManageMapper.insertAcctCaldrManageCaldr(cldrData);

      thisDate = thisDate.plusDays(1);
    }
    
    log.info("회계달력 관리 달력 생성 완료");

    return;
  }

  /**
   * 회계달력 관리 전년도 휴일 복사
   * 프로시저 P_GL_HOLIDAY_COPY를 Java로 변환
   * 
   * @param request 복사 요청
   */
  @Transactional
  public void copyAcctCaldrManageRestde(
      HttpServletRequest httpServletRequest,
      AcctCaldrManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // asOfficeId 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    if (request.getAsStndDate() == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"asStndDate"});
    }
    
    log.info("회계달력 관리 전년도 휴일 복사 시작");

    if (request.getTransCalendarId() == null) {
      // 달력ID 조회
      AcctCaldrManageCaldrIdResponse cldrIdResponse =
          acctCaldrManageMapper.selectAcctCaldrManageCaldrId(request);
      if (cldrIdResponse == null || cldrIdResponse.getGlCalendarId() == null) {
        throw new OnerpBizException(ErrorCode.INVALID_INPUT, "달력ID를 찾을 수 없습니다.");
      }
      String glCalendarId = String.valueOf(cldrIdResponse.getGlCalendarId());
      request.setTransCalendarId(glCalendarId);
    }

    // 기준일 년도에 존재하는 휴일 데이터 삭제
    {
      LocalDate startDateOfYear = LocalDate
          .of(request.getDateAsStndDate().getYear(), Month.JANUARY, 1);
      AcctCaldrManageDateRangeTarget dateRangeTarget = new AcctCaldrManageDateRangeTarget(
          request.getTransCalendarId(), startDateOfYear
      );
      acctCaldrManageMapper.deleteAcctCaldrManageRestdeByDateRange(dateRangeTarget);
    }

    // 전년도 휴일 조회
    AcctCaldrManageSrchRequest prevYearSrchRequest = AcctCaldrManageSrchRequest.builder()
        .asOfficeId(request.getAsOfficeId())
        .asStndDate(request.getDateAsStndDate().minusYears(1L)
            .format(DateTimeFormatter.ISO_LOCAL_DATE))
        .build();
    List<AcctCaldrManageRestdeListResponse> prevYearRestdeList =
        acctCaldrManageMapper.selectAcctCaldrManageRestdeList(prevYearSrchRequest);

    // 기준일 년도 음력 모두(01-01 ~ 12-31) 조회
    AcctCaldrManageStrDateRangeTarget strDateRangeTarget =
        new AcctCaldrManageStrDateRangeTarget(request.getDateAsStndDate().getYear());
    List<AcctCaldrManageSolcDateData> lunarList =
        acctCaldrManageMapper.selectAcctCaldrManageSolcDateByStrDateRange(strDateRangeTarget);
    HashMap<String, LocalDate> lunarMap = new HashMap<>();
    for (AcctCaldrManageSolcDateData data : lunarList) {
      lunarMap.put(data.getLuncDate(), data.getDateSolcDate());
    }

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    
    // 전년도 휴일을 올해로 복사
    for (AcctCaldrManageRestdeListResponse prevRestde : prevYearRestdeList) {
      AcctCaldrManageRestdeData restdeData = new AcctCaldrManageRestdeData();
      restdeData.setLastUpdatedBy(currentUser);
      restdeData.setTerminalId(publicIp);

      restdeData.setTransCalendarId(
          prevRestde.getTransCalendarId() != null
              ? String.valueOf(prevRestde.getTransCalendarId())
              : null
      );
      restdeData.setSolarLunarType(prevRestde.getSolarLunarType());
      restdeData.setOffDateName(prevRestde.getOffDateName());

      /*
        양력/음력에 따라 날짜 계산
        양력/음력 모두 basicDate는 작년에서 기준일 년도로 변경
       */
      String prevBasicDate = prevRestde.getBasicDate();
      // 2024-12-29 -> 2024
      String prevBasicYear = prevBasicDate.substring(0, 4);
      // 2024-12-29 -> 2025-12-29
      String basicDate = String.format("%04d%s",
          Integer.parseInt(prevBasicYear) + 1,
          prevBasicDate.substring(4)
      );
      restdeData.setBasicDate(basicDate);
      if (SOLAR_LUNAR_TYPE___SOLAR.equals(prevRestde.getSolarLunarType())) {
        // 양력인 경우: offDate가 basicDate와 동일
        restdeData.setOffDate(basicDate);
      } else if (SOLAR_LUNAR_TYPE___LUNAR.equals(prevRestde.getSolarLunarType())) {
        // 음력인 경우: 가져와 둔 음력일자 사용
        String lunarDateString = basicDate.replaceAll("-", "");
        LocalDate offDate = lunarMap.get(lunarDateString);
        if (offDate == null) {
          /*
            음력 기준 양력 일자를 찾을 수 없다면 해당 데이터는 복사해오지 않음.
            전체 복사 이후 수동으로 보정할 때 직접 추가하여 사용.
           */
          continue;
        }
        restdeData.setOffDate(offDate.format(DateTimeFormatter.ISO_LOCAL_DATE));
      }
      acctCaldrManageMapper.insertAcctCaldrManageRestde(restdeData);
    }
    
    log.info("회계달력 관리 전년도 휴일 복사 완료");

    return;
  }

  /**
   * 회계달력 관리 달력 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveAcctCaldrManageCaldr(
      HttpServletRequest httpServletRequest,
      AcctCaldrManageCaldrSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    log.info("회계달력 관리 달력 저장 시작");

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);
    
    for (AcctCaldrManageCaldrData cldrData : request.getList()) {
      cldrData.setLastUpdatedBy(currentUser);
      cldrData.setTerminalId(publicIp);

      acctCaldrManageMapper.updateAcctCaldrManageCldr(cldrData);
    }
    
    log.info("회계달력 관리 달력 저장 완료");
  }

  /**
   * 회계달력 관리 휴일 저장
   * 
   * @param request 저장 요청
   */
  @Transactional
  public void saveAcctCaldrManageRestde(
      HttpServletRequest httpServletRequest,
      AcctCaldrManageRestdeSaveRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    
    log.info("회계달력 관리 휴일 저장 시작");

    String currentUser = getCurrentUser();
    String publicIp = IpUtil.getPublicIp(httpServletRequest);

    int listSize = request.getList().size();
    ArrayList<AcctCaldrManageRestdeData> insertList = new ArrayList<>(listSize);
    ArrayList<AcctCaldrManageRestdeData> updateList = new ArrayList<>(listSize);
    ArrayList<AcctCaldrManageRestdeData> deleteList = new ArrayList<>(listSize);

    for (AcctCaldrManageRestdeData restdeData : request.getList()) {
      restdeData.setLastUpdatedBy(currentUser);
      restdeData.setTerminalId(publicIp);

      if ("C".equals(restdeData.getRowStatus())) {
        // 생성(C)은 새로 생길 키 정보 필수.
        if (restdeData.getOffDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].offDate"});
        }
        if (restdeData.getBasicDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].basicDate"});
        }
        if (restdeData.getSolarLunarType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].solarLunarType"});
        }
        insertList.add(restdeData);
      } else if ("U".equals(restdeData.getRowStatus())) {
        // 수정(U)은 기존 식별 키와 변경될(혹은 유지될) 키 정보 필수.
        if (restdeData.getOriOffDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].oriOffDate"});
        }
        if (restdeData.getOriBasicDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].oriBasicDate"});
        }
        if (restdeData.getOriSolarLunarType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].oriSolarLunarType"});
        }
        if (restdeData.getOffDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].offDate"});
        }
        if (restdeData.getBasicDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].basicDate"});
        }
        if (restdeData.getSolarLunarType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].solarLunarType"});
        }
        updateList.add(restdeData);
      } else if ("D".equals(restdeData.getRowStatus())) {
        // 삭제(D)는 기존 식별 키 정보 필수.
        if (restdeData.getOriOffDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].oriOffDate"});
        }
        if (restdeData.getOriBasicDate() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].oriBasicDate"});
        }
        if (restdeData.getOriSolarLunarType() == null) {
          throw new OnerpBizException("MSG_CM_2482", new Object[] {"list[].oriSolarLunarType"});
        }
        deleteList.add(restdeData);
      }
    }

    for (AcctCaldrManageRestdeData restdeData : deleteList) {
      acctCaldrManageMapper.deleteAcctCaldrManageRestde(restdeData);
    }
    for (AcctCaldrManageRestdeData restdeData : updateList) {
      // PK 구성 요소를 변경하는 경우에만 중복 여부를 검토
      if (!restdeData.getOriOffDate().equals(restdeData.getOffDate())
          || !restdeData.getOriBasicDate().equals(restdeData.getBasicDate())
          || !restdeData.getOriSolarLunarType().equals(restdeData.getSolarLunarType())) {
        /*
          수정할 항목과 동일한 PK로 항목이 존재하면
          UPDATE는 0건 수행되지만 예외가 발생하지 않아 성공으로 오해할 수 있어,
          직접 중복 오류 예외 발생.
        */
        Integer countExist = acctCaldrManageMapper.selectCountAcctCaldrManageRestde(restdeData);
        if (countExist != null && countExist > 0) {
          throw new OnerpBizException(ErrorCode.DUPLICATE_ENTRY);
        }
      }

      acctCaldrManageMapper.updateAcctCaldrManageRestde(restdeData);
    }
    for (AcctCaldrManageRestdeData restdeData : insertList) {
      acctCaldrManageMapper.insertAcctCaldrManageRestde(restdeData);
    }
    
    log.info("회계달력 관리 휴일 저장 완료");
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

