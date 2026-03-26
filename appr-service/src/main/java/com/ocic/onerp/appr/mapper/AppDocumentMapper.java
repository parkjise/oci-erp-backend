/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocumentMapper.java (appr-service)
 * 설명        : 결재 문서 관리 Mapper 인터페이스
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import com.ocic.onerp.appr.dto.AppApproverDto;
import com.ocic.onerp.appr.dto.AppDocAttachDto;
import com.ocic.onerp.appr.dto.AppDocumentDto;
import com.ocic.onerp.appr.dto.AppErpLinkDto;

@Mapper
public interface AppDocumentMapper {

    // Document Master
    List<AppDocumentDto> selectAppDocumentList(AppDocumentDto param); // 내 문서함 등 조회용 (파라미터 확장 필요시 DTO수정)

    // 결재 대기 문서 (Inbox)
    List<AppDocumentDto> selectInboxList(@Param("userGuid") String userGuid, @Param("docTitle") String docTitle, @Param("year") String year);

    // 기안 문서 (Draft)
    List<AppDocumentDto> selectDraftList(@Param("userGuid") String userGuid, @Param("docTitle") String docTitle, @Param("year") String year);

    // 결재한 문서 (Completed)
    List<AppDocumentDto> selectCompletedList(@Param("userGuid") String userGuid, @Param("docTitle") String docTitle, @Param("year") String year);

    // 수신/참조 문서 (Received)
    // 수신/참조 문서 (Received) 조회
    List<AppDocumentDto> selectReceivedList(@Param("userGuid") String userGuid, @Param("userDeptCode") String userDeptCode, @Param("docTitle") String docTitle, @Param("year") String year);

    // 관련 문서 검색 (첨부 팝업용)
    List<AppDocumentDto> searchAttachTargetList(
        @Param("userGuid") String userGuid,
        @Param("userDeptCode") String userDeptCode,
        @Param("docTitle") String docTitle,
        @Param("docNo") String docNo,
        @Param("writerName") String writerName,
        @Param("startDate") String startDate,
        @Param("endDate") String endDate
    );

    AppDocumentDto selectAppDocumentDetail(Long docId);

    int insertAppDocument(AppDocumentDto param);

    int updateAppDocument(AppDocumentDto param);

    int deleteAppDocument(Long docId);

    // Approvers
    List<AppApproverDto> selectAppApproverList(Long docId);

    int insertAppApprover(AppApproverDto param);

    int updateAppApprover(AppApproverDto param); // New

    int deleteAppApprovers(Long docId); // 문서 수정 시 기존 결재선 삭제 후 재등록용

    // Attachments (Related Docs)
    List<AppDocAttachDto> selectAppDocAttachList(Long docId);

    int insertAppDocAttach(AppDocAttachDto param);

    int deleteAppDocAttaches(Long docId);

    // Receivers
    List<com.ocic.onerp.appr.dto.AppReceiverDto> selectAppReceiverList(Long docId);

    int countReceivers(Long docId); // New

    int insertAppReceiver(com.ocic.onerp.appr.dto.AppReceiverDto param);

    int deleteAppReceivers(Long docId);

    // Referees
    List<com.ocic.onerp.appr.dto.AppReceiverDto> selectAppRefereeList(Long docId);

    int insertAppReferee(com.ocic.onerp.appr.dto.AppReceiverDto param);

    int deleteAppReferees(Long docId);

    // 참조자 읽음 처리
    int updateRefereeReadStatus(@Param("docId") Long docId, @Param("userGuid") String userGuid);

    // Distributors
    List<com.ocic.onerp.appr.dto.AppReceiverDto> selectAppDistributorList(Long docId);

    int insertAppDistributor(com.ocic.onerp.appr.dto.AppReceiverDto param);

    int deleteAppDistributors(Long docId);

    // Read Log
    int insertReadLog(@Param("docId") Long docId, @Param("userGuid") String userGuid, @Param("deviceInfo") String deviceInfo, @Param("userAgent") String userAgent);

    // ERP Link
    AppErpLinkDto selectAppErpLink(Long erpLinkId);

    AppErpLinkDto selectAppErpLinkByDocId(Long docId);

    int updateAppErpLinkDocId(@Param("erpLinkId") Long erpLinkId, @Param("docId") Long docId);

    /** DOC_ID로 매핑된 ERP 링크의 ERP_HTML 갱신 (재상신 시 본문 반영) */
    int updateAppErpLinkHtmlByDocId(@Param("docId") Long docId, @Param("erpHtml") String erpHtml, @Param("erpHtmlM") String erpHtmlM);

    int insertAppErpLink(AppErpLinkDto param);

    void callErpProcedureForSignEnd(java.util.Map<String, Object> params);

    // Hard Delete
    int removeAppReadLogs(Long docId);

    void removeAppErpLinks(Long docId);

    // 부서명 조회
    String selectDeptName(String deptCode);

    void removeAppDocumentPermanently(Long docId);
}
