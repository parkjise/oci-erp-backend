/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyUserMapper.java (system-service)
 * 설명        : 회사사용자 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.companyuser.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.system.org.companyuser.dto.CompanyUserHeaderDto;
import com.ocic.onerp.system.org.companyuser.dto.CompanyUserDetailDto;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserHeaderSearchRequest;
import com.ocic.onerp.system.org.companyuser.dto.request.CompanyUserDetailSearchRequest;

@Mapper
public interface CompanyUserMapper {

  /**
   * 회사사용자 헤더 목록 조회 (사용자 목록)
   * 
   * @param request 검색 조건
   * @return 사용자 목록
   */
  List<CompanyUserHeaderDto> selectCompanyUserHeaderList(CompanyUserHeaderSearchRequest request);

  /**
   * 회사사용자 상세 목록 조회 (사용자별 회사 목록)
   * 
   * @param request 검색 조건
   * @return 회사사용자 상세 목록
   */
  List<CompanyUserDetailDto> selectCompanyUserDetailList(CompanyUserDetailSearchRequest request);

  /**
   * 회사사용자 상세 등록
   * 
   * @param detail 상세 정보
   * @return 등록된 행 수
   */
  int insertCompanyUserDetail(CompanyUserDetailDto detail);

  /**
   * 회사사용자 상세 수정
   * 
   * @param detail 상세 정보
   * @return 수정된 행 수
   */
  int updateCompanyUserDetail(CompanyUserDetailDto detail);

  /**
   * 회사사용자 상세 삭제
   * 
   * @param officeId     회사코드
   * @param empCode      사용자코드
   * @param authOfficeId 권한회사코드
   * @return 삭제된 행 수
   */
  int deleteCompanyUserDetail(@Param("officeId") String officeId,
      @Param("empCode") String empCode,
      @Param("authOfficeId") String authOfficeId);
}
