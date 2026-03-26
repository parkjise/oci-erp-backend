/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerInqireMapper.java (fcm-service)
 * 설명        : 거래처 조회 MyBatis Mapper 인터페이스 (거래처등록과 분리)
 * 변경이력    :
 * - 2026.03.03 : 김혜미 (PartnerInqire 전용 Mapper 분리)
 */
package com.ocic.onerp.fcm.md.partner.mapper;

import com.ocic.onerp.fcm.md.partner.dto.request.PartnerInqireSrchRequest;
import com.ocic.onerp.fcm.md.partner.dto.response.PartnerInqireListResponse;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface PartnerInqireMapper {

  /**
   * 거래처 조회 목록을 조회합니다.
   */
  List<PartnerInqireListResponse> selectPartnerInqireList(PartnerInqireSrchRequest request);
}
