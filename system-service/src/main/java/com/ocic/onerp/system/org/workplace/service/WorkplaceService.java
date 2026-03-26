/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceService.java (system-service)
 * 설명        : 사업장 관리 서비스
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplace.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.system.org.workplace.dto.WorkplaceDto;
import com.ocic.onerp.system.org.workplace.dto.request.WorkplaceSearchRequest;
import com.ocic.onerp.system.org.workplace.dto.request.WorkplaceSaveRequest;
import com.ocic.onerp.common.response.SaveResponse;
import com.ocic.onerp.system.org.workplace.mapper.WorkplaceMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class WorkplaceService {

  private final WorkplaceMapper workplaceMapper;

  /**
   * 사업장 목록 조회
   */
  @Transactional(readOnly = true)
  public List<WorkplaceDto> selectWorkplaceList(WorkplaceSearchRequest request) {
    if (request == null) {
      request = WorkplaceSearchRequest.builder().build();
    }
    return workplaceMapper.selectWorkplaceList(request);
  }

  /**
   * 사업장 저장 (등록/수정/삭제 배치 처리)
   */
  @Transactional
  public SaveResponse saveWorkplaceList(WorkplaceSaveRequest request) {
    if (request == null || request.getWorkplaceList() == null || request.getWorkplaceList().isEmpty()) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }

    int insertCount = 0;
    int updateCount = 0;
    int deleteCount = 0;

    for (WorkplaceDto workplace : request.getWorkplaceList()) {
      String rowStatus = workplace.getRowStatus();
      if (rowStatus == null) {
        rowStatus = "U"; // 기본값은 수정
      }

      // 감사 필드는 인터셉터에서 자동 설정

      if ("C".equals(rowStatus)) {
        // 등록
        int result = workplaceMapper.insertWorkplace(workplace);
        if (result > 0) {
          insertCount++;
        }
      } else if ("U".equals(rowStatus)) {
        // 수정
        int result = workplaceMapper.updateWorkplace(workplace);
        if (result > 0) {
          updateCount++;
        }
      } else if ("D".equals(rowStatus)) {
        // 삭제
        int result = workplaceMapper.deleteWorkplace(workplace.getOfficeId(), workplace.getOrgId());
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

