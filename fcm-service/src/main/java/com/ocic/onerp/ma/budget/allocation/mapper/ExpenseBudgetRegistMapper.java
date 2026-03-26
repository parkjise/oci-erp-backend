/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExpenseBudgetRegistMapper.java
 * 설명        : 비용예산 등록 MyBatis Mapper
 * 변경이력    :
 * - 2026.02.19 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.allocation.mapper;

import com.ocic.onerp.ma.budget.allocation.dto.request.*;
import com.ocic.onerp.ma.budget.allocation.dto.response.*;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 비용예산 등록 MyBatis Mapper
 *
 * @reference AS-IS: BGAB101E0Dao (bgab101e0_mapper.xml)
 */
@Mapper
public interface ExpenseBudgetRegistMapper {

    /**
     * 초기화: 통제코드 조회 (주예산 + 비용예산)
     *
     * @param request 초기화 요청
     * @return 통제코드 정보
     */
    ExpenseBudgetRegistInitResponse init(ExpenseBudgetRegistInitRequest request);

    /**
     * 통제코드 ID 조회
     *
     * @param request 통제코드 ID 조회 요청
     * @return 통제코드 ID 정보
     */
    ExpenseBudgetRegistBgCodeIdResponse selectBgCodeId(ExpenseBudgetRegistBgCodeIdRequest request);

    /**
     * 비용예산 목록 조회
     *
     * @param request 조회 조건
     * @return 비용예산 목록
     */
    List<ExpenseBudgetRegistListResponse> selectListHeader(ExpenseBudgetRegistSrchRequest request);

    /**
     * 통제코드 목록 조회 (비용예산용)
     *
     * @param request 통제코드 목록 조회 요청
     * @return 통제코드 목록
     */
    List<ExpenseBudgetRegistControlCodeResponse> selectControlCodeList(ExpenseBudgetRegistControlCodeRequest request);

    /**
     * 연도복사 중복 확인
     *
     * @param request 중복 확인 요청
     * @return 카운트 정보
     */
    ExpenseBudgetRegistCountInfoResponse selectCountInfo(ExpenseBudgetRegistCountInfoRequest request);

    /**
     * 연도복사: To년도 기존 데이터를 BG_DETAIL_DELETE로 백업
     *
     * @param request 연도복사 요청
     */
    void backupCopyCurToDelete(ExpenseBudgetRegistCopyCurRequest request);

    /**
     * 연도복사: To년도 기존 데이터 삭제
     *
     * @param request 연도복사 요청
     */
    void deleteCopyCur(ExpenseBudgetRegistCopyCurRequest request);

    /**
     * 연도복사: From년도 데이터를 To년도로 복사
     *
     * @param request 연도복사 요청
     */
    void insertCopyCur(ExpenseBudgetRegistCopyCurRequest request);

    /**
     * 비용예산 신규 등록
     *
     * @param data 등록 데이터
     */
    void insertHeader(@Param("data") ExpenseBudgetRegistData data);

    /**
     * 비용예산 수정
     *
     * @param data 수정 데이터
     */
    void updateHeader(@Param("data") ExpenseBudgetRegistData data);

    /**
     * 비용예산 삭제 전 BG_DETAIL_DELETE로 백업
     *
     * @param data 삭제 대상 데이터
     */
    void backupBeforeDelete(@Param("data") ExpenseBudgetRegistData data);

    /**
     * 비용예산 삭제
     *
     * @param data 삭제 대상 데이터
     */
    void deleteHeader(@Param("data") ExpenseBudgetRegistData data);
}

