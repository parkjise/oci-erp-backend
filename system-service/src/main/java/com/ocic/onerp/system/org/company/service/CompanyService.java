/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyService.java (system-service)
 * 설명        : 법인(회사) 관리 서비스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.company.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.org.company.dto.CompanyDto;
import com.ocic.onerp.system.org.company.dto.request.CompanySearchRequest;
import com.ocic.onerp.system.org.company.dto.request.CompanySaveRequest;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.org.company.mapper.CompanyMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyService {

  private final CompanyMapper companyMapper;

  /**
   * 법인 목록 조회
   */
  @Transactional(readOnly = true)
  public List<CompanyDto> selectCompanyList(CompanySearchRequest request) {
    if (request == null) {
      request = CompanySearchRequest.builder().build();
    }
    return companyMapper.selectCompanyList(request);
  }

  /**
   * 법인 상세 조회
   */
  @Transactional(readOnly = true)
  public CompanyDto selectCompanyById(String officeId) {
    if (officeId == null || officeId.trim().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    CompanyDto company = companyMapper.selectCompanyById(officeId);
    if (company == null) {
      throw new OnerpBizException(ErrorCode.DATA_NOT_FOUND);
    }
    return company;
  }

  /**
   * 법인 저장 (등록/수정/삭제 배치 처리)
   */
  @Transactional
  public SaveResponse saveCompanyList(CompanySaveRequest request) {
    if (request == null || request.getCompanyList() == null || request.getCompanyList().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    int insertCount = 0;
    int updateCount = 0;
    int deleteCount = 0;

    for (CompanyDto company : request.getCompanyList()) {
      String rowStatus = company.getRowStatus();
      if (rowStatus == null) {
        rowStatus = "U"; // 기본값은 수정
      }

      // 감사 필드는 인터셉터에서 자동 설정

      if ("C".equals(rowStatus)) {
        // 등록
        int result = companyMapper.insertCompany(company);
        if (result > 0) {
          insertCount++;
        }
      } else if ("U".equals(rowStatus)) {
        // 수정
        int result = companyMapper.updateCompany(company);
        if (result > 0) {
          updateCount++;
        }
      } else if ("D".equals(rowStatus)) {
        // 삭제
        int result = companyMapper.deleteCompany(company.getOfficeId());
        if (result > 0) {
          deleteCount++;
        }
      }
    }

    return SaveResponse.builder()
        .result("S")
        .insertCount(insertCount)
        .updateCount(updateCount)
        .deleteCount(deleteCount)
        .message("저장 성공")
        .build();
  }
}

