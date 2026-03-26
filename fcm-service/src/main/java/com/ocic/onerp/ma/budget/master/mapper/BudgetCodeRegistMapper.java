/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCodeRegistMapper.java
 * 설명        : 예산코드 등록 MyBatis Mapper
 * 변경이력    :
 * - 2025.01.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.mapper;

import com.ocic.onerp.ma.budget.master.dto.request.*;
import com.ocic.onerp.ma.budget.master.dto.response.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 예산코드 등록 MyBatis Mapper
 */
@Mapper
public interface BudgetCodeRegistMapper {

    /**
     * 부서 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCodeRegistHierResponse> selectDeptHier(BudgetCodeRegistHierSrchRequest request);

    /**
     * 계정 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCodeRegistHierResponse> selectAcctHier(BudgetCodeRegistHierSrchRequest request);

    /**
     * 프로젝트 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCodeRegistHierResponse> selectProjectHier(BudgetCodeRegistHierSrchRequest request);

    /**
     * 기간 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCodeRegistHierResponse> selectPeriodHier(BudgetCodeRegistHierSrchRequest request);

    /**
     * 부서 탭 목록 조회
     *
     * @param request 조회 조건
     * @return 부서 목록
     */
    List<BudgetCodeRegistDeptListResponse> selectListTabDept(BudgetCodeRegistSrchRequest request);

    /**
     * 계정 탭 목록 조회
     *
     * @param request 조회 조건
     * @return 계정 목록
     */
    List<BudgetCodeRegistAccountListResponse> selectListTabAccount(BudgetCodeRegistSrchRequest request);

    /**
     * 프로젝트 탭 목록 조회
     *
     * @param request 조회 조건
     * @return 프로젝트 목록
     */
    List<BudgetCodeRegistProjectListResponse> selectListTabProject(BudgetCodeRegistSrchRequest request);

    /**
     * 기간 탭 목록 조회
     *
     * @param request 조회 조건
     * @return 기간 목록
     */
    List<BudgetCodeRegistPeriodListResponse> selectListTabPeriod(BudgetCodeRegistSrchRequest request);

    /**
     * 미할당부서 탭 목록 조회
     *
     * @param request 조회 조건
     * @return 미할당부서 목록
     */
    List<BudgetCodeRegistUnassignedListResponse> selectListTabUnassigned(BudgetCodeRegistSrchRequest request);

    /**
     * 부서 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertDeptHeader(@Param("data") BudgetCodeRegistDeptData data);

    /**
     * 부서 수정
     *
     * @param data 수정 데이터
     */
    void updateDeptHeader(@Param("data") BudgetCodeRegistDeptData data);

    /**
     * 부서 삭제
     *
     * @param data 삭제 데이터
     */
    void deleteDeptHeader(BudgetCodeRegistDeptData data);

    /**
     * 계정 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertAccountHeader(@Param("data") BudgetCodeRegistAccountData data);

    /**
     * 계정 수정
     *
     * @param data 수정 데이터
     */
    void updateAccountHeader(@Param("data") BudgetCodeRegistAccountData data);

    /**
     * 계정 삭제
     *
     * @param data 삭제 데이터
     */
    void deleteAccountHeader(BudgetCodeRegistAccountData data);

    /**
     * 프로젝트 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertProjectHeader(@Param("data") BudgetCodeRegistProjectData data);

    /**
     * 프로젝트 수정
     *
     * @param data 수정 데이터
     */
    void updateProjectHeader(@Param("data") BudgetCodeRegistProjectData data);

    /**
     * 프로젝트 삭제
     *
     * @param data 삭제 데이터
     */
    void deleteProjectHeader(BudgetCodeRegistProjectData data);

    /**
     * 기간 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertPeriodHeader(@Param("data") BudgetCodeRegistPeriodData data);

    /**
     * 기간 수정
     *
     * @param data 수정 데이터
     */
    void updatePeriodHeader(@Param("data") BudgetCodeRegistPeriodData data);

    /**
     * 기간 삭제
     *
     * @param data 삭제 데이터
     */
    void deletePeriodHeader(BudgetCodeRegistPeriodData data);
}

