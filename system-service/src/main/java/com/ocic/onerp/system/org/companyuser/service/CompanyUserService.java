/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyUserService.java (system-service)
 * 설명        : 회사사용자 관리 서비스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.companyuser.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.org.companyuser.dto.CompanyUserHeaderDto;
import com.ocic.onerp.system.org.companyuser.dto.CompanyUserDetailDto;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserHeaderSearchRequest;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserDetailSearchRequest;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserDetailSaveRequest;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.org.companyuser.mapper.CompanyUserMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CompanyUserService {

  private final CompanyUserMapper companyUserMapper;

  /**
   * 회사사용자 헤더 목록 조회 (사용자 목록)
   */
  @Transactional(readOnly = true)
  public List<CompanyUserHeaderDto> selectCompanyUserHeaderList(CompanyUserHeaderSearchRequest request) {
    if (request == null || request.getOfficeId() == null || request.getOfficeId().trim().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // useYn이 "%"인 경우 null로 변환 (전체 조회를 위해)
    if (request.getUseYn() != null && "%".equals(request.getUseYn())) {
      request.setUseYn(null);
    }
    return companyUserMapper.selectCompanyUserHeaderList(request);
  }

  /**
   * 회사사용자 상세 목록 조회 (사용자별 회사 목록)
   */
  @Transactional(readOnly = true)
  public List<CompanyUserDetailDto> selectCompanyUserDetailList(CompanyUserDetailSearchRequest request) {
    if (request == null || request.getOfficeId() == null || request.getOfficeId().trim().isEmpty()
        || request.getEmpCode() == null || request.getEmpCode().trim().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return companyUserMapper.selectCompanyUserDetailList(request);
  }

  /**
   * 회사사용자 상세 저장 (등록/수정/삭제 배치 처리)
   */
  @Transactional
  public SaveResponse saveCompanyUserDetailList(CompanyUserDetailSaveRequest request) {
    if (request == null || request.getDetailList() == null || request.getDetailList().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 비즈니스 검증
    validateCompanyUserDetail(request.getDetailList());

    int insertCount = 0;
    int updateCount = 0;
    int deleteCount = 0;

    for (CompanyUserDetailDto detail : request.getDetailList()) {
      String rowStatus = detail.getRowStatus();
      if (rowStatus == null) {
        rowStatus = "U"; // 기본값은 수정
      }

      // 감사 필드는 인터셉터에서 자동 설정

      if ("C".equals(rowStatus)) {
        // 등록
        int result = companyUserMapper.insertCompanyUserDetail(detail);
        if (result > 0) {
          insertCount++;
        }
      } else if ("U".equals(rowStatus)) {
        // 수정
        int result = companyUserMapper.updateCompanyUserDetail(detail);
        if (result > 0) {
          updateCount++;
        }
      } else if ("D".equals(rowStatus)) {
        // 삭제
        int result = companyUserMapper.deleteCompanyUserDetail(
            detail.getOfficeId(),
            detail.getEmpCode(),
            detail.getAuthOfficeId());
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

  /**
   * 회사사용자 상세 데이터 검증
   * - 중복된 회사코드 체크
   * - Primary 회사는 반드시 하나 존재해야 함
   */
  private void validateCompanyUserDetail(List<CompanyUserDetailDto> detailList) {
    if (detailList == null || detailList.isEmpty()) {
      return;
    }

    // 삭제되지 않은 데이터만 검증
    List<CompanyUserDetailDto> activeList = detailList.stream()
        .filter(detail -> !"D".equals(detail.getRowStatus()))
        .collect(Collectors.toList());

    if (activeList.isEmpty()) {
      return;
    }

    // 중복된 회사코드 체크
    List<String> authOfficeIds = activeList.stream()
        .map(CompanyUserDetailDto::getAuthOfficeId)
        .filter(authOfficeId -> authOfficeId != null && !authOfficeId.trim().isEmpty())
        .collect(Collectors.toList());

    long distinctCount = authOfficeIds.stream().distinct().count();
    if (authOfficeIds.size() != distinctCount) {
      throw new OnerpBizException("MSG_SY_0114"); // 중복된 회사가 존재합니다.
    }

    // 회사코드 null 체크
    boolean hasNull = activeList.stream()
        .anyMatch(detail -> detail.getAuthOfficeId() == null || detail.getAuthOfficeId().trim().isEmpty());
    if (hasNull) {
      throw new OnerpBizException("MSG_SY_0113"); // 회사코드를 입력하세요.
    }

    // Primary 회사는 반드시 하나 존재해야 함
    long primaryCount = activeList.stream()
        .filter(detail -> "Y".equals(detail.getPrimeYn()))
        .count();
    if (primaryCount != 1) {
      throw new OnerpBizException("MSG_SY_0115"); // Primary 회사는 반드시 하나 존재해야합니다.
    }
  }
}
