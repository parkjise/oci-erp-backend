/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ClosTagManageMapper.java (fcm-service)
 * 설명        : 마감 TAG 관리 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.12 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.closing.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import com.ocic.onerp.fcm.gl.closing.dto.ClosTagManageDetailData;
import com.ocic.onerp.fcm.gl.closing.dto.ClosTagManageHderData;
import com.ocic.onerp.fcm.gl.closing.dto.request.ClosTagManageSrchRequest;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageDetailListResponse;
import com.ocic.onerp.fcm.gl.closing.dto.response.ClosTagManageListResponse;

@Mapper
@Repository
public interface ClosTagManageMapper {
  
  /**
   * <pre>
   * 1. MethodName : selectClosTagManageList
   * 2. Description: 마감 TAG 관리 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 마감 TAG 관리 목록
   */
  List<ClosTagManageListResponse> selectClosTagManageList(ClosTagManageSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : selectClosTagManageDetailList
   * 2. Description: 마감 TAG 관리 상세 목록을 조회합니다.
   * </pre>
   * 
   * @param searchRequest 검색 요청 DTO
   * @return 마감 TAG 관리 상세 목록
   */
  List<ClosTagManageDetailListResponse> selectClosTagManageDetailList(ClosTagManageSrchRequest searchRequest);
  
  /**
   * <pre>
   * 1. MethodName : updateClosTagManageHeader
   * 2. Description: 마감 TAG 관리 헤더를 업데이트합니다.
   * </pre>
   * 
   * @param headerData 헤더 데이터
   */
  void updateClosTagManageHeader(ClosTagManageHderData headerData);
  
  /**
   * <pre>
   * 1. MethodName : updateClosTagManageDetail
   * 2. Description: 마감 TAG 관리 상세를 업데이트합니다.
   * </pre>
   * 
   * @param detailData 상세 데이터
   */
  void updateClosTagManageDetail(ClosTagManageDetailData detailData);
  
  /**
   * <pre>
   * 1. MethodName : updateClosTagManageGL
   * 2. Description: 마감 TAG 관리 GL을 업데이트합니다.
   * </pre>
   * 
   * @param headerData 헤더 데이터
   */
  void updateClosTagManageGL(ClosTagManageHderData headerData);
  
  /**
   * <pre>
   * 1. MethodName : insertClosTagManageHeader
   * 2. Description: 마감 TAG 관리 헤더를 삽입합니다.
   * </pre>
   * 
   * @param headerData 헤더 데이터
   */
  void insertClosTagManageHeader(ClosTagManageHderData headerData);
  
  /**
   * <pre>
   * 1. MethodName : insertClosTagManageDetail
   * 2. Description: 마감 TAG 관리 상세를 삽입합니다.
   * </pre>
   * 
   * @param detailData 상세 데이터
   */
  void insertClosTagManageDetail(ClosTagManageDetailData detailData);
  
  /**
   * <pre>
   * 1. MethodName : selectAutoAccountingTagList
   * 2. Description: 자동계정 TAG 목록을 조회합니다.
   * </pre>
   * 
   * @param officeId 사무소ID
   * @return TAG 목록
   */
  List<String> selectAutoAccountingTagList(@Param("officeId") String officeId);
}

