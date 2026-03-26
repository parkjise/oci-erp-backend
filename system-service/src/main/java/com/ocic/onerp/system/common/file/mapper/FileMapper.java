/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FileMapper.java (system-service)
 * 설명        : 파일 관리 Mapper 인터페이스
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.common.file.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.system.common.file.dto.EatKeyRequest;
import com.ocic.onerp.system.common.file.dto.EatKeyResponse;
import com.ocic.onerp.system.common.file.dto.FileDto;
import com.ocic.onerp.system.common.file.dto.FileSearchRequest;
import com.ocic.onerp.system.common.file.dto.FileUploadRequest;

@Mapper
public interface FileMapper {
  
  /**
   * 파일 목록 조회
   * @param request 조회 조건
   * @return 파일 목록
   */
  List<FileDto> selectFile(FileSearchRequest request);
  
  /**
   * 파일 정보 등록
   * @param request 파일 정보
   * @return 등록된 행 수
   */
  int insertFile(FileUploadRequest request);
  
  /**
   * 파일 정보 삭제
   * @param request 삭제 조건
   * @return 삭제된 행 수
   */
  int deleteFile(FileSearchRequest request);
  
  /**
   * EAT_KEY 시퀀스 조회
   * @return EAT_KEY
   */
  EatKeyResponse selectEatKeySeq();
  
  /**
   * 파일 인덱스 등록
   * @param request 인덱스 정보
   * @return 등록된 행 수
   */
  int insertIndex(EatKeyRequest request);
  
  /**
   * 같은 EAT_KEY 내에서 최대 EAT_IDX 조회
   * @param eatKey EAT_KEY
   * @return 최대 EAT_IDX (없으면 null)
   */
  String selectMaxEatIdx(@Param("eatKey") Long eatKey);
}
