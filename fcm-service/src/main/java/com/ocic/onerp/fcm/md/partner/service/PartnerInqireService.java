/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerInqireService.java (fcm-service)
 * 설명        : 거래처 조회 서비스 (거래처등록과 분리)
 * 변경이력    :
 * - 2026.03.03 : 김혜미 (PartnerInqire 전용 Service 분리)
 */
package com.ocic.onerp.fcm.md.partner.service;

import com.ocic.onerp.common.constants.OnerpConstants;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.fcm.md.partner.dto.request.PartnerInqireSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerInqireListResponse;
import com.ocic.onerp.fcm.md.partner.mapper.PartnerInqireMapper;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class PartnerInqireService {

  private final PartnerInqireMapper partnerInqireMapper;

  /**
   * 거래처 조회 목록 조회
   */
  @Transactional(readOnly = true)
  public List<PartnerInqireListResponse> selectPartnerInqireList(PartnerInqireSrchRequest request) {
    if (request == null) {
      throw new OnerpBizException(ErrorCode.INVALID_INPUT);
    }
    // asOfficeId 기본값 설정
    if (request.getAsOfficeId() == null || request.getAsOfficeId().isEmpty()) {
      request.setAsOfficeId(OnerpConstants.DEFAULT_OFFICE_ID);
    }
    return partnerInqireMapper.selectPartnerInqireList(request);
  }
}
