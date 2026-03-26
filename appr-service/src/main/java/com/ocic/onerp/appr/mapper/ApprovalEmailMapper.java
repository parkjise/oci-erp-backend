/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalEmailMapper.java (appr-service)
 * 설명        : 메일 발송에 필요한 쿼리를 정의하는 MyBatis Mapper 인터페이스
 * 변경이력    :
 * - 2026.02.13 : AI Assistant (신규 작성)
 */
package com.ocic.onerp.appr.mapper;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

/**
 * 결재 메일 발송을 위한 다양한 조회 쿼리를 정의합니다.
 * 수신자, 신청자, 결재 관련 정보를 조회합니다.
 */
@Mapper
public interface ApprovalEmailMapper {
    
    /**
     * 권한신청 수신자 조회
     * 특정 문서의 권한신청 승인자들 정보를 조회합니다
     * 
     * @param officeId 부지사무소 ID
     * @param docId 결재 문서 ID
     * @return 수신자 목록 (emailId, empName 포함)
     */
    List<Map<String, Object>> selectApprovalRoleRecipients(
        @Param("officeId") String officeId,
        @Param("docId") Long docId
    );
    
    /**
     * 구매요청 수신자 조회
     * 구매담당자와 입고담당자를 조회합니다
     * 
     * @param docId 결재 문서 ID
     * @return 구매담당자, 입고담당자 목록
     */
    List<Map<String, Object>> selectPurreqRecipients(
        @Param("docId") Long docId
    );
    
    /**
     * 신청자 정보 조회 (반려 메일용)
     * 반려 시 신청자에게 메일을 발송하기 위해 신청자 정보를 조회합니다
     * 
     * @param docId 결재 문서 ID
     * @return 신청자 정보 (emailId, empName, empCode 포함)
     */
    Map<String, Object> selectRequesterByDocId(
        @Param("docId") Long docId
    );
    
    /**
     * 구매요청 정보 조회 (메일 본문용)
     * 요청번호, 요청자, 품목 정보를 조회합니다
     * 
     * @param docId 결재 문서 ID
     * @return 구매요청 정보 (reqNo, requester, matName 포함)
     */
    Map<String, Object> selectPurreqByDocId(
        @Param("docId") Long docId
    );

    /**
     * 공통 수신자 이메일 목록 조회
     * 
     * @param empCodes 대상자 사번(GUID) 목록
     * @return 수신자 목록 (userGuid, empName, emailId 포함)
     */
    List<Map<String, Object>> selectEmployeeEmails(
        @Param("empCodes") List<String> empCodes
    );
}
