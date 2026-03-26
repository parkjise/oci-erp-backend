/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostMapper.java (fcm-service)
 * 설명        : 전표 전기를 위한 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2025.12.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.mapper;

import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostHderRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostDetailRequest;
import com.ocic.onerp.fcm.gl.slip.dto.request.SlipPostSrchRequest;
import com.ocic.onerp.fcm.gl.slip.dto.response.SlipPostListResponse;
import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

@Mapper
@Repository
public interface SlipPostMapper {

  /**
   * <pre>
   * 1. MethodName : selectSlipPostList
   * 2. Description: 전표 전기 목록을 조회합니다.
   * </pre>
   *
   * @param request 검색 요청 DTO
   * @return 전표 전기 목록
   */
  List<SlipPostListResponse> selectSlipPostList(SlipPostSrchRequest request);

  /**
   * <pre>
   * 1. MethodName : updateSlipPostHeader
   * 2. Description: 전표 전기 헤더를 수정합니다.
   * </pre>
   *
   * @param request 헤더 요청 DTO
   * @return 수정된 행 수
   */
  int updateSlipPostHeader(SlipPostHderRequest request);

  /**
   * <pre>
   * 1. MethodName : updateSlipPostDetail
   * 2. Description: 전표 전기 디테일을 수정합니다.
   * </pre>
   *
   * @param request 디테일 요청 DTO
   * @return 수정된 행 수
   */
  int updateSlipPostDetail(SlipPostDetailRequest request);
}



