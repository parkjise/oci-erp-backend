/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyMapper.java (system-service)
 * 설명        : 법인(회사) 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.company.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.system.org.company.dto.CompanyDto;
import com.ocic.onerp.system.org.company.dto.request.CompanySearchRequest;

@Mapper
public interface CompanyMapper {
  
  /**
   * 법인 목록 조회
   * @param request 검색 조건
   * @return 법인 목록
   */
  List<CompanyDto> selectCompanyList(CompanySearchRequest request);
  
  /**
   * 법인 상세 조회
   * @param officeId 회사코드
   * @return 법인 정보
   */
  CompanyDto selectCompanyById(@Param("officeId") String officeId);
  
  /**
   * 법인 등록
   * @param company 법인 정보
   * @return 등록된 행 수
   */
  int insertCompany(CompanyDto company);
  
  /**
   * 법인 수정
   * @param company 법인 정보
   * @return 수정된 행 수
   */
  int updateCompany(CompanyDto company);
  
  /**
   * 법인 삭제
   * @param officeId 회사코드
   * @return 삭제된 행 수
   */
  int deleteCompany(@Param("officeId") String officeId);
}

