/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosingCheckService.java (fcm-service)
 * 설명        : 마감 체크 비즈니스 로직 처리 (구시스템 chkGlDate 로직 반영)
 * 변경이력    :
 * - 2026.01.06 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.closing.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ocic.onerp.com.closing.dto.AutoPostCheckRequest;
import com.ocic.onerp.com.closing.mapper.ClosingCheckMapper;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.com.closing.dto.ClosingCheckRequest;
import com.ocic.onerp.com.closing.dto.ClosingCheckResponse;
import com.ocic.onerp.common.message.CommonMessageService;

@Service
public class ClosingCheckService {

  @Autowired
  private ClosingCheckMapper closingCheckMapper;

  @Autowired
  private CommonMessageService commonMessageService;

  /**
   * 마감 여부 체크 로직 수행 (구시스템 com.biz.chkGlDate 로직 이식)
   */
  public ClosingCheckResponse checkClosingStatus(ClosingCheckRequest request) {

    // 1. 기초일자 체크 (date < gs_Basic_Date)
    String basicDate = closingCheckMapper.selectBasicDate(request.getOfficeId());
    if (basicDate != null && request.getGlDate().compareTo(basicDate) < 0) {
      // [수정] OnerpBizException 사용 (MSG_CM_1563: 회계일자가 기초일자보다 이전입니다.)
      throw OnerpBizException.withCombinedMessages("MSG_CM_1563");
    }

    // 2. 모듈 마감 여부 체크 (chkMagamModule == 'Y')
    String moduleTag = closingCheckMapper.selectMagamModule(request);
    if ("Y".equals(moduleTag)) {
      // [수정] OnerpBizException 사용 (MSG_CM_1986: 모듈이 마감되었습니다. Open 후 작업하세요!)
      // 구시스템 로직에 따라 모듈명을 인자로 전달
      throw OnerpBizException.withCombinedMessages("MSG_CM_1986", null,
          new Object[] {request.getModule()}, null);
    }

    // 3. 회계 작업 마감 여부 체크 (TAG == 'Y' 이면 마감)
    String magamTag = closingCheckMapper.selectMagam(request);
    if ("Y".equals(magamTag)) {
      // [수정] OnerpBizException 사용 (MSG_CM_0047: 회계작업이 마감되었습니다，수정할 수 없습니다!)
      throw OnerpBizException.withCombinedMessages("MSG_CM_0047", null,
          new Object[] {request.getModule()}, null);
    }

    return buildSuccessResponse();
  }

  /**
   * 마감 여부 체크 로직 수행 (구시스템 com.biz.chkGlDate 로직 이식)
   */
  public ClosingCheckResponse checkClosingStatusNotException(ClosingCheckRequest request) {

    // 1. 기초일자 체크 (date < gs_Basic_Date)
    String basicDate = closingCheckMapper.selectBasicDate(request.getOfficeId());
    if (basicDate != null && request.getGlDate().compareTo(basicDate) < 0) {
      // (MSG_CM_1563: 회계일자가 기초일자보다 이전입니다.)
      return ClosingCheckResponse.builder().allowed(false).level("PERIOD")
          .message(commonMessageService.getMessage("MSG_CM_1563")).build();
    }

    // 2. 모듈 마감 여부 체크 (chkMagamModule == 'Y')
    String moduleTag = closingCheckMapper.selectMagamModule(request);
    if ("Y".equals(moduleTag)) {
      // (MSG_CM_1986: 모듈이 마감되었습니다. Open 후 작업하세요!)
      return ClosingCheckResponse.builder().allowed(false).level("MODULE")
          .message(commonMessageService.getMessage("MSG_CM_1986")).build();
    }

    // 3. 회계 작업 마감 여부 체크 (TAG == 'Y' 이면 마감)
    String magamTag = closingCheckMapper.selectMagam(request);
    if ("Y".equals(magamTag)) {
      // (MSG_CM_0047: 회계작업이 마감되었습니다，수정할 수 없습니다!)
      return ClosingCheckResponse.builder().allowed(false).level("GL")
          .message(commonMessageService.getMessage("MSG_CM_0047")).build();
    }

    return buildSuccessResponse();
  }

  private ClosingCheckResponse buildSuccessResponse() {
    return ClosingCheckResponse.builder().allowed(true).level("OK").message("Available").build();
  }

  /**
   * 전표의 자동 전기 여부 조회
   */
  public String getAutoPostYn(AutoPostCheckRequest request) {
    String result = closingCheckMapper.getAutoPostYn(request);
    if (result == null) {
      result = "N";
    }
    return result;
  }
}
