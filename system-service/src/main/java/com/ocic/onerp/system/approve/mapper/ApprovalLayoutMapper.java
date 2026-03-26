/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApproveLayoutMapper.java (system-service)
 * 설명        : 전자결재 레이아웃 조회 Mapper (레이아웃 코드로 템플릿 행 조회)
 * 변경이력    :
 * - 2025.02.03 : 전자결재 HTML 조립 시 서비스 내 레이아웃 조회용 추가
 */
package com.ocic.onerp.system.approve.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.ocic.onerp.system.approve.dto.ApproveLayoutRowDto;

@Mapper
public interface ApprovalLayoutMapper {

  /**
   * 결재 레이아웃 조회 (AS_MCF_CODE1, AS_MCF_CODE2로 템플릿 행 목록 조회)
   *
   * @param asMcfCode1 레이아웃 코드1 (폼/문서 유형)
   * @param asMcfCode2 레이아웃 코드2 (세부 구분)
   * @return MCF_CODE_ID, MCF_CODE_NAME, MCF_EXEC 목록
   */
  List<ApproveLayoutRowDto> selectApproveLayout(
      @Param("asMcfCode1") String asMcfCode1,
      @Param("asMcfCode2") String asMcfCode2);
}
