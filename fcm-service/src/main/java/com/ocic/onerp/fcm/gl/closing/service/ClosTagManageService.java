/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageService.java (fcm-service)
 * 설명        : 마감 TAG 관리 서비스
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import com.ocic.onerp.fcm.gl.closing.dto.ClosTagManageDetailData;
import com.ocic.onerp.fcm.gl.closing.dto.ClosTagManageHderData;
import com.ocic.onerp.fcm.gl.closing.dto.request.ClosTagManageCreatRequest;
import com.ocic.onerp.fcm.gl.closing.dto.request.ClosTagManageSaveRequest;
import com.ocic.onerp.fcm.gl.closing.dto.request.ClosTagManageSrchRequest;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageDetailListResponse;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageListResponse;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageProcResponse;
import com.ocic.onerp.fcm.gl.closing.mapper.ClosTagManageMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClosTagManageService {

  private final ClosTagManageMapper closTagManageMapper;
  private final SecurityContextUtils securityContextUtils;

  /**
   * 마감 TAG 관리 목록 조회
   */
  @Transactional(readOnly = true)
  public List<ClosTagManageListResponse> selectClosTagManageList(ClosTagManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return closTagManageMapper.selectClosTagManageList(request);
  }

  /**
   * 마감 TAG 관리 상세 목록 조회
   */
  @Transactional(readOnly = true)
  public List<ClosTagManageDetailListResponse> selectClosTagManageDetailList(ClosTagManageSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return closTagManageMapper.selectClosTagManageDetailList(request);
  }

  /**
   * 마감 TAG 관리 헤더/상세 저장
   * P_CRT_MTGTAG 프로시저를 Java로 변환한 createClosTagManageTag 메서드와 함께 사용
   */
  @Transactional
  public ClosTagManageProcResponse saveClosTagManageHderDetail(ClosTagManageSaveRequest request) {
    ClosTagManageProcResponse response = new ClosTagManageProcResponse();

    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Request is null");
    }

    String currentUser = getCurrentUser();
    String programId = "ClosTagManage";
    String terminalId = "SYSTEM";

    // 헤더 처리
    if (request.getHeaderList() != null) {
      for (ClosTagManageHderData header : request.getHeaderList()) {
        if (header.getRowStatus() == null) {
          header.setRowStatus("U");
        }

        header.setLastUpdatedBy(currentUser);
        header.setProgramId(programId);
        header.setTerminalId(terminalId);

        if ("C".equals(header.getRowStatus())) {
          header.setCreatedBy(currentUser);
          closTagManageMapper.insertClosTagManageHeader(header);
        } else if ("U".equals(header.getRowStatus())) {
          closTagManageMapper.updateClosTagManageHeader(header);
        }
      }
    }

    // 상세 처리
    if (request.getDetailList() != null) {
      for (ClosTagManageDetailData detail : request.getDetailList()) {
        if (detail.getRowStatus() == null) {
          detail.setRowStatus("U");
        }

        detail.setLastUpdatedBy(currentUser);
        detail.setProgramId(programId);
        detail.setTerminalId(terminalId);

        if ("C".equals(detail.getRowStatus())) {
          detail.setCreatedBy(currentUser);
          closTagManageMapper.insertClosTagManageDetail(detail);
        } else if ("U".equals(detail.getRowStatus())) {
          closTagManageMapper.updateClosTagManageDetail(detail);
        }
      }
    }

    response.setPResult("S");
    response.setPErrbuff(null);

    return response;
  }

  /**
   * 마감 TAG 관리 GL 업데이트
   */
  @Transactional
  public ClosTagManageProcResponse updateClosTagManageGL(ClosTagManageHderData header) {
    ClosTagManageProcResponse response = new ClosTagManageProcResponse();

    if (header == null || header.getOfficeId() == null || header.getYear() == null || header.getMth() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Required fields are missing");
    }

    String currentUser = getCurrentUser();
    String programId = "ClosTagManage";
    String terminalId = "SYSTEM";

    header.setLastUpdatedBy(currentUser);
    header.setProgramId(programId);
    header.setTerminalId(terminalId);

    closTagManageMapper.updateClosTagManageGL(header);

    response.setPResult("S");
    response.setPErrbuff(null);

    return response;
  }

  /**
   * 마감 TAG 관리 TAG 생성
   * P_CRT_MTGTAG 프로시저를 Java로 변환
   * 
   * 프로시저 로직:
   * 1. 1~12월까지 반복하여 ACMTHTAG 테이블에 데이터 삽입
   * 2. AUTO_ACCOUNTING 테이블에서 TAG 목록 조회
   * 3. ACMTHTAG_SUB_MODULE 테이블에 서브모듈 데이터 삽입
   */
  @Transactional
  public ClosTagManageProcResponse createClosTagManageTag(ClosTagManageCreatRequest request) {
    ClosTagManageProcResponse response = new ClosTagManageProcResponse();

    if (request == null || request.getAsOfficeId() == null || request.getAsYear() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT, "Request is null or required fields are missing");
    }

    log.info("마감 TAG 생성 시작: officeId={}, year={}", request.getAsOfficeId(), request.getAsYear());

    String officeId = request.getAsOfficeId();
    String year = request.getAsYear();
    String userId = request.getAsUser() != null ? request.getAsUser() : getCurrentUser();
    String programId = "ClosTagManage";
    String terminalId = "SYSTEM";

    // 1. 1~12월까지 반복하여 ACMTHTAG 테이블에 데이터 삽입
    for (int i = 1; i <= 12; i++) {
      String mth = String.format("%02d", i); // 01, 02, ..., 12

      ClosTagManageHderData header = new ClosTagManageHderData();
      header.setOfficeId(officeId);
      header.setYear(year);
      header.setMth(mth);
      header.setTag("N");
      header.setSubModule("Not Completed!");
      header.setAttribute1(null);
      header.setCreatedBy(userId);
      header.setLastUpdatedBy(userId);
      header.setProgramId(programId);
      header.setTerminalId(terminalId);
      header.setRowStatus("C");

      closTagManageMapper.insertClosTagManageHeader(header);
    }

    // 2. AUTO_ACCOUNTING 테이블에서 TAG 목록 조회
    List<String> tagList = closTagManageMapper.selectAutoAccountingTagList(officeId);

    // 3. ACMTHTAG_SUB_MODULE 테이블에 서브모듈 데이터 삽입
    if (tagList != null && !tagList.isEmpty()) {
      for (int i = 1; i <= 12; i++) {
        String mth = String.format("%02d", i);

        for (String subModule : tagList) {
          ClosTagManageDetailData detail = new ClosTagManageDetailData();
          detail.setOfficeId(officeId);
          detail.setYear(year);
          detail.setMth(mth);
          detail.setSubModule(subModule);
          detail.setTag("N");
          detail.setCreatedBy(userId);
          detail.setLastUpdatedBy(userId);
          detail.setProgramId(programId);
          detail.setTerminalId(terminalId);
          detail.setRowStatus("C");

          closTagManageMapper.insertClosTagManageDetail(detail);
        }
      }
    }

    response.setPResult("S");
    response.setPErrbuff(null);
    log.info("마감 TAG 생성 완료: officeId={}, year={}", officeId, year);

    return response;
  }

  /**
   * 현재 사용자 조회
   */
  private String getCurrentUser() {
    return securityContextUtils.getCurrentEmpCode()
        .orElse("SYSTEM");
  }
}
