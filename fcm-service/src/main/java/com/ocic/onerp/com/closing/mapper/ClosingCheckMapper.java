/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosingCheckMapper.java (fcm-service)
 * 설명        : 마감 체크 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.06 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.com.closing.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.com.closing.dto.AutoPostCheckRequest;
import com.ocic.onerp.com.closing.dto.ClosingCheckRequest;

@Mapper
public interface ClosingCheckMapper {
  /**
   * 기초일자 조회
   */
  String selectBasicDate(String officeId);

  /**
   * 월 마감 여부 조회 (ACMTHTAG)
   */
  String selectMagam(ClosingCheckRequest request);

  /**
   * 모듈 마감 여부 조회 (ACMTHTAG_SUB_MODULE)
   */
  String selectMagamModule(ClosingCheckRequest request);

  /**
   * 전표의 자동 전기 여부 조회
   */
  String getAutoPostYn(AutoPostCheckRequest request);
}
