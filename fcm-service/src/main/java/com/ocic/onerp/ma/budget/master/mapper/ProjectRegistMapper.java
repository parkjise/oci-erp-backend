/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistMapper.java
 * 설명        : 프로젝트 등록 MyBatis Mapper
 * AS-IS      : ACAC108E0Dao
 * 변경이력    :
 * - 2026.02.11 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.mapper;

import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistCostCodeSrchRequest;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistData;
import com.ocic.onerp.ma.budget.master.dto.request.ProjectRegistSrchRequest;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistCostCodeListResponse;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistListResponse;
import com.ocic.onerp.ma.budget.master.dto.response.ProjectRegistTreeResponse;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 프로젝트 등록 MyBatis Mapper
 */
@Mapper
public interface ProjectRegistMapper {

    /**
     * 프로젝트 트리 조회
     *
     * @param request 조회 조건
     * @return 트리 목록
     */
    List<ProjectRegistTreeResponse> selectListTree(ProjectRegistSrchRequest request);

    /**
     * 프로젝트 목록 조회
     *
     * @param request 조회 조건
     * @return 프로젝트 목록
     */
    List<ProjectRegistListResponse> selectListHeader(ProjectRegistSrchRequest request);

    /**
     * 공정코드 목록 조회
     *
     * @param request 조회 조건
     * @return 공정코드 목록
     */
    List<ProjectRegistCostCodeListResponse> selectCostCodeList(ProjectRegistCostCodeSrchRequest request);

    /**
     * 프로젝트 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertHeader(@Param("data") ProjectRegistData data);

    /**
     * 프로젝트 수정
     *
     * @param data 수정 데이터
     */
    void updateHeader(@Param("data") ProjectRegistData data);

    /**
     * 프로젝트 삭제
     *
     * @param data 삭제 데이터
     */
    void deleteHeader(@Param("data") ProjectRegistData data);
}

