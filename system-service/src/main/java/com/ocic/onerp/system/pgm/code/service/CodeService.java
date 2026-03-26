/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CodeService.java (system-service)
 * 설명        : 공통코드 관리 서비스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.pgm.code.dto.CodeDto;
import com.ocic.onerp.system.pgm.code.dto.CodeDetailSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeSaveRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeTypeSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.OnerpCodeDto;
import com.ocic.onerp.system.pgm.code.dto.OnerpCodeSearchRequest;
import com.ocic.onerp.system.pgm.code.mapper.CodeMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CodeService {

  private final CodeMapper codeMapper;

  /**
   * 공통코드 목록 조회 (여러 타입)
   */
  @Transactional(readOnly = true)
  public List<CodeDto> selectCodeList(CodeSearchRequest request) {
    if (request == null || request.getModule() == null || request.getTypes() == null || request.getTypes().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 회사코드 자동 설정
    request.setOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);

    // 기본값 설정
    if (request.getCheckDateRange() == null) {
      request.setCheckDateRange(true);
    }

    return codeMapper.selectCodeList(request);
  }

  /**
   * 공통코드 상세 조회 (헤더 + 상세)
   */
  @Transactional(readOnly = true)
  public List<CodeDto> selectCodeDetailList(CodeDetailSearchRequest request) {
    if (request == null || request.getModule() == null || request.getType() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 회사코드 자동 설정
    request.setOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);

    // 기본값 설정
    if (request.getCheckDateRange() == null) {
      request.setCheckDateRange(true);
    }

    return codeMapper.selectCodeDetailList(request);
  }

  /**
   * 공통코드 타입 목록 조회 (모듈별 타입 헤더)
   */
  @Transactional(readOnly = true)
  public List<CodeDto> selectCodeTypeList(CodeTypeSearchRequest request) {
    if (request == null || request.getModule() == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 회사코드 자동 설정
    request.setOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);

    // 기본값 설정
    if (request.getCheckDateRange() == null) {
      request.setCheckDateRange(true);
    }

    return codeMapper.selectCodeTypeList(request);
  }

  /**
   * 공통코드 저장 (등록/수정/삭제)
   */
  @Transactional
  public CodeSaveResult saveCodeList(CodeSaveRequest request) {
    if (request == null || request.getCodeList() == null || request.getCodeList().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    int insertCount = 0;
    int updateCount = 0;
    int deleteCount = 0;

    for (CodeDto code : request.getCodeList()) {
      String rowStatus = code.getRowStatus();
      if (rowStatus == null) {
        rowStatus = "U";
      }

      // 기본값 설정
      if (code.getOfficeId() == null) {
        code.setOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
      }
      if (code.getOrgId() == null) {
        code.setOrgId("MHD");
      }
      if (code.getEnabledFlag() == null) {
        code.setEnabledFlag("Y");
      }
      if (code.getStartDate() == null) {
        code.setStartDate(LocalDate.of(2025, 1, 1));
      }
      if (code.getEndDate() == null) {
        code.setEndDate(LocalDate.of(2999, 1, 1));
      }
      if (code.getUserType() == null) {
        code.setUserType("U");
      }
      if (code.getDefaultYn() == null) {
        code.setDefaultYn("N");
      }

      if ("C".equals(rowStatus)) {
        int result = codeMapper.insertCode(code);
        if (result > 0) {
          insertCount++;
        }
      } else if ("U".equals(rowStatus)) {
        int result = codeMapper.updateCode(code);
        if (result > 0) {
          updateCount++;
        }
      } else if ("D".equals(rowStatus)) {
        int result;
        // CODE가 '##'이거나, null/empty인 경우(마스터 목록에서 넘어온 경우) 타입 전체 삭제 시도
        if ("##".equals(code.getCode()) || code.getCode() == null || code.getCode().trim().isEmpty()) {
          result = codeMapper.deleteCodeByType(code.getOfficeId(), code.getModule(), code.getType());
        } else {
          result = codeMapper.deleteCode(code.getOfficeId(), code.getModule(), code.getType(), code.getCode());
        }

        if (result > 0) {
          deleteCount += result;
        }
      }
    }

    return CodeSaveResult.builder()
        .status("S")
        .insertCount(insertCount)
        .updateCount(updateCount)
        .deleteCount(deleteCount)
        .build();
  }

  /**
   * ONERP_CODE 목록 조회
   */
  @Transactional(readOnly = true)
  public List<OnerpCodeDto> selectOnerpCodeList(OnerpCodeSearchRequest request) {
    if (request == null || request.getParentCodes() == null || request.getParentCodes().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    return codeMapper.selectOnerpCodeList(request);
  }

  /**
   * 코드 저장 결과 DTO
   */
  @lombok.Getter
  @lombok.Setter
  @lombok.Builder
  @lombok.NoArgsConstructor
  @lombok.AllArgsConstructor
  public static class CodeSaveResult {
    private String status;
    private int insertCount;
    private int updateCount;
    private int deleteCount;
  }
}
