/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CodeMapper.java (system-service)
 * 설명        : 공통코드 관리 Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.system.pgm.code.dto.CodeDto;
import com.ocic.onerp.system.pgm.code.dto.CodeDetailSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.CodeTypeSearchRequest;
import com.ocic.onerp.system.pgm.code.dto.OnerpCodeDto;
import com.ocic.onerp.system.pgm.code.dto.OnerpCodeSearchRequest;

@Mapper
public interface CodeMapper {

  /**
   * 공통코드 목록 조회 (여러 타입)
   * 
   * @param request 검색 조건
   * @return 코드 목록
   */
  List<CodeDto> selectCodeList(CodeSearchRequest request);

  /**
   * 공통코드 상세 조회 (헤더 + 상세)
   * 
   * @param request 검색 조건
   * @return 코드 목록 (헤더 + 상세)
   */
  List<CodeDto> selectCodeDetailList(CodeDetailSearchRequest request);

  /**
   * 공통코드 타입 목록 조회 (모듈별 타입 헤더)
   * 
   * @param request 검색 조건
   * @return 타입 목록
   */
  List<CodeDto> selectCodeTypeList(CodeTypeSearchRequest request);

  /**
   * 공통코드 등록
   * 
   * @param code 코드 정보
   * @return 등록된 행 수
   */
  int insertCode(CodeDto code);

  /**
   * 공통코드 수정
   * 
   * @param code 코드 정보
   * @return 수정된 행 수
   */
  int updateCode(CodeDto code);

  /**
   * 공통코드 삭제
   * 
   * @param officeId 회사코드
   * @param module   모듈
   * @param type     타입
   * @param code     코드
   * @return 삭제된 행 수
   */
  int deleteCode(@Param("officeId") String officeId,
      @Param("module") String module,
      @Param("type") String type,
      @Param("code") String code);

  /**
   * 특정 타입의 모든 코드 삭제 (하위 코드 포함)
   * 
   * @param officeId 회사코드
   * @param module   모듈
   * @param type     타입
   * @return 삭제된 행 수
   */
  int deleteCodeByType(@Param("officeId") String officeId,
      @Param("module") String module,
      @Param("type") String type);

  /**
   * ONERP_CODE 목록 조회
   * 
   * @param request 검색 조건
   * @return 코드 목록
   */
  List<OnerpCodeDto> selectOnerpCodeList(OnerpCodeSearchRequest request);
}
