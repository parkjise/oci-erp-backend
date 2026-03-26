/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceUserService.java (system-service)
 * 설명        : 사업장사용자 관리 서비스
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplaceuser.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.org.workplaceuser.dto.WorkplaceUserHeaderDto;
import com.ocic.onerp.system.org.workplaceuser.dto.WorkplaceUserDetailDto;
import com.ocic.onerp.system.org.workplaceuser.dto.request.WorkplaceUserHeaderSearchRequest;
import com.ocic.onerp.system.org.workplaceuser.dto.request.WorkplaceUserDetailSearchRequest;
import com.ocic.onerp.system.org.workplaceuser.dto.request.WorkplaceUserDetailSaveRequest;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.org.workplaceuser.mapper.WorkplaceUserMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class WorkplaceUserService {

  private final WorkplaceUserMapper workplaceUserMapper;

  /**
   * 사업장사용자 헤더 목록 조회 (사용자 목록)
   */
  @Transactional(readOnly = true)
  public List<WorkplaceUserHeaderDto> selectWorkplaceUserHeaderList(WorkplaceUserHeaderSearchRequest request) {
    if (request == null || request.getOfficeId() == null || request.getOfficeId().trim().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // useYn이 "%"인 경우 null로 변환 (전체 조회를 위해)
    if (request.getUseYn() != null && "%".equals(request.getUseYn())) {
      request.setUseYn(null);
    }
    return workplaceUserMapper.selectWorkplaceUserHeaderList(request);
  }

  /**
   * 사업장사용자 상세 목록 조회 (사용자별 사업장 목록)
   */
  @Transactional(readOnly = true)
  public List<WorkplaceUserDetailDto> selectWorkplaceUserDetailList(WorkplaceUserDetailSearchRequest request) {
    if (request == null || request.getOfficeId() == null || request.getOfficeId().trim().isEmpty()
        || request.getEmpyId() == null || request.getEmpyId().trim().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    return workplaceUserMapper.selectWorkplaceUserDetailList(request);
  }

  /**
   * 사업장사용자 상세 저장 (등록/수정/삭제 배치 처리)
   */
  @Transactional
  public SaveResponse saveWorkplaceUserDetailList(WorkplaceUserDetailSaveRequest request) {
    if (request == null || request.getDetailList() == null || request.getDetailList().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    // 비즈니스 검증
    validateWorkplaceUserDetail(request.getDetailList());

    int insertCount = 0;
    int updateCount = 0;
    int deleteCount = 0;

    for (WorkplaceUserDetailDto detail : request.getDetailList()) {
      String rowStatus = detail.getRowStatus();
      if (rowStatus == null) {
        rowStatus = "U"; // 기본값은 수정
      }

      // 감사 필드는 인터셉터에서 자동 설정

      if ("C".equals(rowStatus)) {
        // 등록
        // 원본 사업장코드 설정 (등록 시에는 현재 사업장코드와 동일)
        if (detail.getOriOrgId() == null || detail.getOriOrgId().trim().isEmpty()) {
          detail.setOriOrgId(detail.getOrgId());
        }
        int result = workplaceUserMapper.insertWorkplaceUserDetail(detail);
        if (result > 0) {
          insertCount++;
        }
      } else if ("U".equals(rowStatus)) {
        // 수정
        // 원본 사업장코드가 없으면 현재 사업장코드로 설정
        if (detail.getOriOrgId() == null || detail.getOriOrgId().trim().isEmpty()) {
          detail.setOriOrgId(detail.getOrgId());
        }
        int result = workplaceUserMapper.updateWorkplaceUserDetail(detail);
        if (result > 0) {
          updateCount++;
        }
      } else if ("D".equals(rowStatus)) {
        // 삭제
        // 원본 사업장코드가 없으면 현재 사업장코드로 설정
        if (detail.getOriOrgId() == null || detail.getOriOrgId().trim().isEmpty()) {
          detail.setOriOrgId(detail.getOrgId());
        }
        int result = workplaceUserMapper.deleteWorkplaceUserDetail(
            detail.getOfficeId(), 
            detail.getEmpyId(), 
            detail.getOriOrgId());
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
   * 사업장사용자 상세 데이터 검증
   * - 중복된 사업장코드 체크
   * - Primary 사업장은 반드시 하나 존재해야 함
   * - 사업장코드 null 체크
   */
  private void validateWorkplaceUserDetail(List<WorkplaceUserDetailDto> detailList) {
    if (detailList == null || detailList.isEmpty()) {
      return;
    }

    // 삭제되지 않은 데이터만 검증
    List<WorkplaceUserDetailDto> activeList = detailList.stream()
        .filter(detail -> !"D".equals(detail.getRowStatus()))
        .collect(Collectors.toList());

    if (activeList.isEmpty()) {
      return;
    }

    // 사업장코드 null 체크
    boolean hasNull = activeList.stream()
        .anyMatch(detail -> detail.getOrgId() == null || detail.getOrgId().trim().isEmpty());
    if (hasNull) {
      throw new OnerpBizException("MSG_SY_0118");
    }

    // 중복된 사업장코드 체크
    List<String> orgIds = activeList.stream()
        .map(WorkplaceUserDetailDto::getOrgId)
        .filter(orgId -> orgId != null && !orgId.trim().isEmpty())
        .collect(Collectors.toList());

    long distinctCount = orgIds.stream().distinct().count();
    if (orgIds.size() != distinctCount) {
      throw new OnerpBizException("MSG_SY_0106");
    }

    // Primary 사업장은 반드시 하나 존재해야 함
    long primaryCount = activeList.stream()
        .filter(detail -> "Y".equals(detail.getPrimary()))
        .count();
    if (primaryCount != 1) {
      throw new OnerpBizException("MSG_SY_0107");
    }

    // 다중사업장 여부 설정 (단일: S, 다중: M)
    if (activeList.size() == 1) {
      activeList.forEach(detail -> detail.setMultiOrgYno("S"));
    } else {
      activeList.forEach(detail -> detail.setMultiOrgYno("M"));
    }
  }
}

