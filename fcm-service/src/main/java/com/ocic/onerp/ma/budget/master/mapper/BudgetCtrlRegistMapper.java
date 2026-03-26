/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BudgetCtrlRegistMapper.java
 * 설명        : 예산통제 등록 MyBatis Mapper
 * 변경이력    :
 * - 2025.02.XX : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.mapper;

import com.ocic.onerp.ma.budget.master.dto.request.*;
import com.ocic.onerp.ma.budget.master.dto.response.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * 예산통제 등록 MyBatis Mapper
 */
@Mapper
public interface BudgetCtrlRegistMapper {

    /**
     * 부서 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCtrlRegistHierResponse> selectDeptHier(BudgetCtrlRegistHierSrchRequest request);

    /**
     * 계정 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCtrlRegistHierResponse> selectAcctHier(BudgetCtrlRegistHierSrchRequest request);

    /**
     * 프로젝트 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCtrlRegistHierResponse> selectProjectHier(BudgetCtrlRegistHierSrchRequest request);

    /**
     * 기간 계층 조회
     *
     * @param request 조회 조건
     * @return 계층 목록
     */
    List<BudgetCtrlRegistHierResponse> selectPeriodHier(BudgetCtrlRegistHierSrchRequest request);

    /**
     * 예산통제 목록 조회
     *
     * @param request 조회 조건
     * @return 예산통제 목록
     */
    List<BudgetCtrlRegistListResponse> selectListHeader(BudgetCtrlRegistSrchRequest request);

    /**
     * 예산통제 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertHeader(@Param("data") BudgetCtrlRegistData data);

    /**
     * 예산통제 수정
     *
     * @param data 수정 데이터
     */
    void updateHeader(@Param("data") BudgetCtrlRegistData data);

    /**
     * 예산통제 삭제
     *
     * @param data 삭제 데이터
     */
    void deleteHeader(BudgetCtrlRegistData data);

    /**
     * 예산 코드 조회
     */
    BudgetCtrlRegistBgCodeResponse selectBgCode(Long ctlId);

    /**
     * 예산 상세 업데이트
     */
    void updateBgDetail();

    /**
     * 예산 집계 고아 데이터 삭제
     */
    void deleteBgSummaryOrphans();

    /**
     * 예산 이력 고아 데이터 삭제
     */
    void deleteBgHistoryOrphans();

    /**
     * 예산 집계 삭제 (ID별)
     */
    void deleteBgSummaryByCtlId(Long ctlId);

    /**
     * 예산 이력 삭제 (ID별)
     */
    void deleteBgHistoryByCtlId(Long ctlId);

    /**
     * 예산 집계 생성
     */
    void insertBgSummary(Long ctlId);

    /**
     * 뷰로부터 예산 이력 생성
     */
    void insertBgHistoryFromView(BudgetCtrlRegistHistorySaveRequest request);

    /**
     * 예산 코드 상태 업데이트
     */
    void updateBgCodeStatus(Long ctlId);
}
