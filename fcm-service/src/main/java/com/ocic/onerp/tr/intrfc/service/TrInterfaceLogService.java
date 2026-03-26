/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TrInterfaceLogService.java (fcm-service)
 * 설명        : TR_INTERFACE_PKG to Java 서비스 (상태 저장용 독립 트랜잭션)
 * 변경이력    :
 * - 2026.03.17 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.intrfc.service;

import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.tr.intrfc.dto.TrInterfaceDto;
import com.ocic.onerp.tr.intrfc.mapper.TrInterfaceMapper;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class TrInterfaceLogService {

  private final TrInterfaceMapper trInterfaceMapper;

  @Transactional(readOnly = false, propagation = Propagation.REQUIRES_NEW)
  public void inserTrInterface(TrInterfaceDto trInterfaceDto) {
    trInterfaceMapper.insertTrInterface(trInterfaceDto);
    return;
  }

  @Transactional(readOnly = false, propagation = Propagation.REQUIRES_NEW, noRollbackFor = Exception.class)
  public void setTrInterfaceStatus(
      @NotNull String jobId,
      @NotBlank String status) {
    if (jobId == null) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"jobId"});
    }
    if (status == null || status.isEmpty()) {
      throw new OnerpBizException("MSG_CM_2482", new Object[] {"status"});
    }
    trInterfaceMapper.updateTrInterfaceStatus(jobId, status);
    if (status.equalsIgnoreCase("ERROR")) {
      throw new OnerpBizException("TR_INTERFACE 값 오류");
    }
  }

}
