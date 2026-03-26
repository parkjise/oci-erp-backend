package com.ocic.onerp.fcm.md.other.mapper;

import com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctListRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctMenuRequest;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageTrvSaveData;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageAcctListResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageAcctMenuResponse;
import com.ocic.onerp.fcm.md.other.dto.response.PrufManageTrvListResponse;
import com.ocic.onerp.fcm.md.other.dto.request.PrufManageTrvSrchRequest;

import org.apache.ibatis.annotations.Mapper;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 증빙관리등록 MyBatis Mapper
 */
@Mapper
public interface PrufManageRegistMapper {


    /**
     * 계정설정 메뉴트리 조회
     *
     * @param request 계정설정 메뉴트리 검색 조건 DTO
     * @return 계정설정 메뉴트리 목록
     */
    List<PrufManageAcctMenuResponse> selectListAcctMenu(PrufManageAcctMenuRequest request);

    /**
     * 계정설정 상세 조회
     *
     * @param request 계정설정 상세 검색 조건 DTO
     * @return 계정설정 상세 목록
     */
    List<PrufManageAcctListResponse> selectListAcct(PrufManageAcctListRequest request);

    /**
     * 출장비 목록 조회
     *
     * @param request 출장비 검색 조건 DTO
     * @return 출장비 목록
     */
    List<PrufManageTrvListResponse> selectTrvList(PrufManageTrvSrchRequest request);
    /**
     * 출장비 신규 등록
     *
     * @param data 출장비 등록 데이터
     */
    void insertWage(PrufManageTrvSaveData data);

    /**
     * 출장비 수정
     *
     * @param data 출장비 수정 데이터
     */
    void updateWage(PrufManageTrvSaveData data);

    /**
     * 출장비 삭제
     *
     * @param data 출장비 삭제 데이터
     */
    void deleteWage(PrufManageTrvSaveData data);

    /**
     * 출장비 추가항목 목록 조회
     *
     * @param request 출장비 추가항목 조회 요청
     * @return 출장비 추가항목 목록
     */
    List<com.ocic.onerp.fcm.md.other.dto.response.WagOptionListResponse> selectWagOptionList(
            com.ocic.onerp.fcm.md.other.dto.request.WagOptionListSrchRequest request);

    /**
     * 출장비 추가항목 신규 등록
     *
     * @param data 출장비 추가항목 등록 데이터
     */
    void insertWagOptionList(com.ocic.onerp.fcm.md.other.dto.request.WagOptionListData data);

    /**
     * 출장비 추가항목 수정
     *
     * @param data 출장비 추가항목 수정 데이터
     */
    void updateWagOptionList(com.ocic.onerp.fcm.md.other.dto.request.WagOptionListData data);

    /**
     * 출장비 추가항목 삭제
     *
     * @param data 출장비 추가항목 삭제 데이터
     */
    void deleteWagOptionList(com.ocic.onerp.fcm.md.other.dto.request.WagOptionListData data);

    /**
     * 운영담당자 권한 여부 조회
     *
     * @param request 운영담당자 권한 조회 요청
     * @return 권한 여부 (0보다 크면 권한 있음)
     */
    int getRoleValid(com.ocic.onerp.fcm.md.other.dto.request.GetRoleValidRequest request);

    /**
     * 증빙계정 트리 이동
     *
     * @param request 트리 이동 요청
     * @return 업데이트된 행 수
     */
    int moveTree(com.ocic.onerp.fcm.md.other.dto.request.MoveTreeRequest request);

    /**
     * 증빙계정 신규 등록
     *
     * @param data 증빙계정 등록 데이터
     */
    void insertAccount(com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctSaveData data);

    /**
     * 증빙계정 수정
     *
     * @param data 증빙계정 수정 데이터
     */
    void updateAccount(com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctSaveData data);

    /**
     * 증빙계정 삭제
     *
     * @param data 증빙계정 삭제 데이터
     */
    void deleteAccount(com.ocic.onerp.fcm.md.other.dto.request.PrufManageAcctSaveData data);

    /**
     * 최대 계정코드 조회 (summary == "Y"일 때 사용)
     *
     * @return 최대 계정코드 + 100
     */
    String getMaxAccCode();

    /**
     * 부모 계정코드 기준 최대 계정코드 조회 (summary != "Y"일 때 사용)
     *
     * @param parentAcctCode 부모 계정코드
     * @return 최대 계정코드 + 100
     */
    String getMaxAccCodeByParent(String parentAcctCode);

    /**
     * 증빙계정 메뉴 추가
     *
     * @param request 메뉴 추가 요청
     */
    void insertMenu(com.ocic.onerp.fcm.md.other.dto.request.InsertMenuRequest request);

    /**
     * 증빙계정 메뉴 삭제
     *
     * @param request 메뉴 삭제 요청
     * @return 삭제된 행 수
     */
    int deleteMenu(com.ocic.onerp.fcm.md.other.dto.request.DeleteMenuRequest request);

    /**
     * 삭제 전 부모 계정코드 조회
     *
     * @param request 메뉴 삭제 요청
     * @return 부모 계정코드
     */
    String getParentAcctCodeBeforeDelete(com.ocic.onerp.fcm.md.other.dto.request.DeleteMenuRequest request);

}
