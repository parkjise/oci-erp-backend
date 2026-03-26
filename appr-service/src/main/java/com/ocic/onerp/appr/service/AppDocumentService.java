/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocumentService.java (appr-service)
 * 설명        : 결재 문서 관리 서비스 구현체
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 * - 2026.02.10 : Refactoring (Enums, Stream API, Javadoc 보강)
 * - 2026.02.24 : Review: RestTemplate DI, URL 외부화, sendApprovalNotificationEmail 정리
 */
package com.ocic.onerp.appr.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.ocic.onerp.appr.dto.AppApproverDto;
import com.ocic.onerp.appr.dto.AppDocumentDto;
import com.ocic.onerp.appr.dto.AppFormDto;
import com.ocic.onerp.appr.dto.AppFormReceiverDto;
import com.ocic.onerp.appr.dto.AppReceiverDto;
import com.ocic.onerp.appr.enums.AppStatus;
import com.ocic.onerp.appr.enums.ApprovalAction;
import com.ocic.onerp.appr.enums.ApprovalOrigin;
import com.ocic.onerp.appr.enums.ApprovalType;
import com.ocic.onerp.appr.mapper.AppDocumentMapper;
import com.ocic.onerp.appr.service.email.ApprovalEmailService;
import com.ocic.onerp.appr.service.process.ApprovalPostProcessDispatcher;
import com.ocic.onerp.appr.dto.AppErpLinkDto;
import com.ocic.onerp.common.exception.ErrorCode;
import com.ocic.onerp.common.exception.OnerpBizException;
import com.ocic.onerp.common.security.SecurityContextUtils;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

/**
 * 결재 문서의 생성, 조회, 수정, 승인/반려 처리 등 핵심 비즈니스 로직을 담당하는 서비스 클래스입니다.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AppDocumentService {

    private final AppDocumentMapper appDocumentMapper;
    private final AppFormService appFormService;
    private final SecurityContextUtils securityContextUtils;
    private final ApprovalEmailService approvalEmailService;
    private final ApprovalPostProcessDispatcher approvalPostProcessDispatcher;

    /**
     * 조건에 맞는 결재 문서 목록을 조회합니다.
     * 
     * @param request 검색 조건 (문서제목, 상태코드, 작성자 등)
     * @return 조회된 결재 문서 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocumentDto> selectAppDocumentList(AppDocumentDto request) {
        return appDocumentMapper.selectAppDocumentList(request);
    }

    /**
     * 사용자가 결재해야 할 대기 문서(Inbox) 목록을 조회합니다.
     * 
     * @param userGuid 사용자 GUID
     * @param docTitle 문서 제목 검색어 (Optional)
     * @param year 조회 연도 (Optional)
     * @return 결재 대기 문서 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocumentDto> selectInboxList(String userGuid, String docTitle, String year) {
        return appDocumentMapper.selectInboxList(userGuid, docTitle, year);
    }

    /**
     * 사용자가 작성한 기안 문서(Draft) 목록을 조회합니다.
     * 임시저장 상태 및 진행 중인 문서를 포함합니다.
     * 
     * @param userGuid 사용자 GUID
     * @param docTitle 문서 제목 검색어 (Optional)
     * @param year 조회 연도 (Optional)
     * @return 기안 문서 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocumentDto> selectDraftList(String userGuid, String docTitle, String year) {
        return appDocumentMapper.selectDraftList(userGuid, docTitle, year);
    }

    /**
     * 사용자가 결재(승인 또는 반려)를 완료한 문서 목록을 조회합니다.
     * 
     * @param userGuid 사용자 GUID
     * @param docTitle 문서 제목 검색어 (Optional)
     * @param year 조회 연도 (Optional)
     * @return 결재 완료 문서 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocumentDto> selectCompletedList(String userGuid, String docTitle, String year) {
        return appDocumentMapper.selectCompletedList(userGuid, docTitle, year);
    }

    /**
     * 사용자가 수신자로 지정되거나 참조자로 포함된 문서 목록을 조회합니다.
     * 부서 수신 문서도 포함될 수 있습니다.
     * 
     * @param userGuid 사용자 GUID
     * @param docTitle 문서 제목 검색어 (Optional)
     * @param year 조회 연도 (Optional)
     * @return 수신/참조 문서 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocumentDto> selectReceivedList(String userGuid, String docTitle, String year) {
        String userDeptCode = securityContextUtils.getCurrentDeptCode().orElse("");
        return appDocumentMapper.selectReceivedList(userGuid, userDeptCode, docTitle, year);
    }

    /**
     * 첨부용 결재 문서 목록을 검색합니다. (통합 검색)
     * 
     * @param userGuid 사용자 GUID
     * @param docTitle 문서 제목
     * @param docNo 문서 번호
     * @param writerName 기안자명
     * @param startDate 검색 시작일 (YYYY-MM-DD)
     * @param endDate 검색 종료일 (YYYY-MM-DD)
     * @return 검색된 문서 목록
     */
    @Transactional(readOnly = true)
    public List<AppDocumentDto> searchAttachTargetList(String userGuid, String docTitle, String docNo, String writerName, String startDate, String endDate) {
        String userDeptCode = securityContextUtils.getCurrentDeptCode().orElse("");
        return appDocumentMapper.searchAttachTargetList(userGuid, userDeptCode, docTitle, docNo, writerName, startDate, endDate);
    }

    /**
     * 문서 ID로 결재 문서의 상세 정보를 조회합니다.
     * 결재선(Approvers), 수신자(Receivers), 참조자(Referees), 첨부파일(RelatedDocs) 정보를 모두 포함하여 반환합니다.
     * 조회 시 읽음 로그(Read Log)를 기록합니다.
     * 
     * @param docId 문서 ID
     * @param userGuid 요청자 GUID (읽음 처리를 위해 사용)
     * @return 상세 정보가 포함된 문서 DTO
     * @throws OnerpBizException 문서가 존재하지 않을 경우 발생
     */
    @Transactional
    public AppDocumentDto selectAppDocumentDetail(Long docId, String userGuid, String userAgent, String deviceInfo) {
        AppDocumentDto doc = Optional.ofNullable(appDocumentMapper.selectAppDocumentDetail(docId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        // 읽음 로그 기록 (트랜잭션 내 실행)
        if (userGuid != null) {
            // User-Agent 길이 제한 (Max 500)
            String safeUserAgent = userAgent;
            if (safeUserAgent != null && safeUserAgent.length() > 500) {
                safeUserAgent = safeUserAgent.substring(0, 500);
            }
            appDocumentMapper.insertReadLog(docId, userGuid, deviceInfo, safeUserAgent);
        }

        // DOC_CONTENT는 항상 본문만 반환 (화면에서 양식+본문 조립).
        // 과거 조립본이 저장된 경우 erpHtml 영역만 추출하여 본문만 내려준다.
        String rawContent = doc.getDocContent();
        if (rawContent != null && !rawContent.isEmpty()) {
            doc.setDocContent(extractBodyFromAssembledContent(rawContent));
        }

        // 연관 데이터 조립
        doc.setApproverList(appDocumentMapper.selectAppApproverList(docId));
        doc.setRelatedDocList(appDocumentMapper.selectAppDocAttachList(docId));
        doc.setReceiverList(appDocumentMapper.selectAppReceiverList(docId));
        doc.setRefereeList(appDocumentMapper.selectAppRefereeList(docId));

        // ERP 연동 콘텐츠 확인 (HTML 본문이 비어있을 경우 ERP Link 테이블에서 조회)
        if (doc.getDocContent() == null || doc.getDocContent().isEmpty()) {
            AppErpLinkDto erpLink = appDocumentMapper.selectAppErpLinkByDocId(docId);
            if (erpLink != null) {
                doc.setDocContent(erpLink.getErpHtml());
                doc.setMDocContent(erpLink.getErpHtmlM());
            }
        }

        return doc;
    }

    /**
     * 문서를 완전히 삭제합니다 (Hard Delete).
     * 외부 시스템(ERP 등)에서의 결재 취소나 관리자 권한에 의한 영구 삭제 시 사용됩니다.
     * 관련 데이터(결재선, 첨부파일 등)도 모두 Cascade 삭제됩니다.
     * 
     * @param docId 문서 ID
     * @param userId 요청자 ID
     */
    @Transactional
    public void cancelAppDocument(Long docId, String userId) {
        if (docId == null) return;

        // 관련 데이터 Cascade 삭제
        appDocumentMapper.deleteAppApprovers(docId);
        appDocumentMapper.deleteAppReceivers(docId);
        appDocumentMapper.deleteAppReferees(docId);
        appDocumentMapper.deleteAppDocAttaches(docId);
        appDocumentMapper.removeAppReadLogs(docId);
        appDocumentMapper.removeAppErpLinks(docId);

        // 문서 영구 삭제
        appDocumentMapper.removeAppDocumentPermanently(docId);
    }

    /**
     * 작성 중인 문서를 상신(Submit)하여 결재 진행 상태로 변경합니다.
     * Draft -> In Progress 상태 전환을 수행합니다.
     * 
     * @param docId 문서 ID
     * @param userId 요청자 ID
     * @throws OnerpBizException 문서 상태가 기안 불가능한 상태일 경우 발생
     */
    @Transactional
    public void submitDocument(Long docId, String userId) {
        AppDocumentDto doc = Optional.ofNullable(appDocumentMapper.selectAppDocumentDetail(docId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        AppStatus currentStatus = AppStatus.of(doc.getStatusCode());
        // 기안 가능 상태: 임시저장(Draft), 취소됨(Cancelled), 반려됨(Rejected), 수신반려(Receiver Returned)
        boolean isSubmittable = (currentStatus == AppStatus.DRAFT || currentStatus == AppStatus.CANCELLED 
                || currentStatus == AppStatus.REJECTED || currentStatus == AppStatus.RECEIVER_RETURNED);
        
        if (!isSubmittable) {
            throw new OnerpBizException("MSG_APPR_ERR_001", "기안 가능한 상태가 아닙니다.");
        }

        doc.setStatusCode(AppStatus.IN_PROGRESS.getCode());
        doc.setSubmittedAt(LocalDateTime.now());
        doc.setUpdatedBy(userId);
        appDocumentMapper.updateAppDocument(doc);
        
        // 🆕 기안 시 메일 발송 (첫 결재자 및 참조자)
        try {
            List<AppApproverDto> approvers = appDocumentMapper.selectAppApproverList(docId);
            List<String> firstApprovers = approvers.stream()
                .filter(a -> ApprovalOrigin.INTERNAL.getCode().equals(a.getApprovalGbCode()))
                .filter(a -> a.getApprovalResultCode() == null)
                .min(Comparator.comparingInt(AppApproverDto::getApproverOrder))
                .map(a -> a.getApproverGuid())
                .map(List::of).orElse(new ArrayList<>());
            
            if (!firstApprovers.isEmpty()) {
                approvalEmailService.sendGenericEmail(doc, firstApprovers, "DRAFT_REQ", null);
            }
            
            List<AppReceiverDto> referees = appDocumentMapper.selectAppRefereeList(docId);
            if (referees != null && !referees.isEmpty()) {
                List<String> refIds = referees.stream().map(AppReceiverDto::getReceiverId).toList();
                approvalEmailService.sendGenericEmail(doc, refIds, "REFERENCE", null);
            }
        } catch (Exception e) {
            log.warn("기안 메일 발송 중 에러 발생: docId={}, error={}", doc.getDocId(), e.getMessage());
        }
    }

    /**
     * 상신된 문서를 회수(Cancel Draft)하여 임시저장 상태로 되돌립니다.
     * 결재가 아직 진행되지 않은 경우에만 가능합니다.
     * 
     * @param docId 문서 ID
     * @param userId 요청자 ID
     * @throws OnerpBizException 이미 결재가 진행되었거나 취소 불가능한 상태일 경우 발생
     */
    @Transactional
    public void cancelDraft(Long docId, String userId) {
        AppDocumentDto doc = Optional.ofNullable(appDocumentMapper.selectAppDocumentDetail(docId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        if (AppStatus.of(doc.getStatusCode()) != AppStatus.IN_PROGRESS) {
            throw new OnerpBizException("MSG_APPR_ERR_002", "취소 가능한 상태가 아닙니다.");
        }

        // 결재 진행 여부 확인 (한 명이라도 승인/반려 했는지 체크)
        boolean hasApproval = appDocumentMapper.selectAppApproverList(docId).stream()
                .anyMatch(a -> a.getApprovalResultCode() != null);

        if (hasApproval) {
            throw new OnerpBizException("MSG_APPR_ERR_003", "이미 결재가 진행되어 취소할 수 없습니다.");
        }

        doc.setStatusCode(AppStatus.CANCELLED.getCode());
        doc.setUpdatedBy(userId);
        appDocumentMapper.updateAppDocument(doc);
    }

    /**
     * 문서를 삭제(Logical Delete) 처리합니다.
     * 임시저장 상태이거나 회수된 문서만 삭제 가능합니다.
     * 
     * @param docId 문서 ID
     * @param userId 요청자 ID
     * @throws OnerpBizException 삭제 가능한 상태가 아닐 경우 발생
     */
    @Transactional
    public void deleteDocument(Long docId, String userId) {
        AppDocumentDto doc = Optional.ofNullable(appDocumentMapper.selectAppDocumentDetail(docId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        AppStatus currentStatus = AppStatus.of(doc.getStatusCode());
        if (currentStatus != AppStatus.DRAFT && currentStatus != AppStatus.CANCELLED) {
            throw new OnerpBizException("MSG_APPR_ERR_004", "삭제 가능한 상태가 아닙니다.");
        }

        doc.setStatusCode(AppStatus.DELETED.getCode());
        doc.setUpdatedBy(userId);
        appDocumentMapper.updateAppDocument(doc);
    }

    /**
     * 문서를 저장합니다 (임시저장, 수정, 상신 포함).
     * 문서의 마스터 데이터와 함께 결재선, 수신자, 첨부파일 등 연관 데이터를 일괄 저장합니다.
     * 
     * @param docDto 저장할 문서 DTO
     * @return 저장된 문서 ID
     * @throws OnerpBizException 필수 입력값 누락 시 발생
     */
    @Transactional
    public Long saveAppDocument(AppDocumentDto docDto) {
        if (docDto == null) throw new OnerpBizException(ErrorCode.INVALID_INPUT);

        String rowStatus = Optional.ofNullable(docDto.getRowStatus())
                .orElse((docDto.getDocId() == null || docDto.getDocId() == 0) ? "C" : "U");

        // [Preparation] 문서 기본 정보 설정 (Category, Office)
        prepareDocumentMetadata(docDto);

        // [Persistence] Master Data 처리
        processMasterData(docDto, rowStatus);

        if ("D".equals(rowStatus)) return null;

        Long docId = docDto.getDocId();
        String userId = Optional.ofNullable(docDto.getUpdatedBy()).orElse(docDto.getCreatedBy());

        // [Persistence] Detail Data 처리
        saveApprovers(docDto, docId, userId);
        syncReceivers(docDto, docId, userId);
        saveAttachments(docDto, docId, userId);
        saveReferees(docDto, docId, userId);

        // [State Check] 수신 대기 상태 승격 체크
        checkAndPromoteReceiverStatus(docDto);

        return docId;
    }

    /**
     * HTML 특수문자를 이스케이프합니다 (XSS 방지).
     */
    private String escapeHtml(String raw) {
        if (raw == null) return "";
        return raw.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&#39;");
    }

    /**
     * 과거에 조립본(양식+본문)이 DOC_CONTENT에 저장된 경우, 본문(erpHtml 영역)만 추출합니다.
     * 조립본이 아니면 입력값을 그대로 반환합니다.
     */
    private String extractBodyFromAssembledContent(String docContent) {
        if (docContent == null || docContent.isEmpty()) return docContent;
        String marker = "<div class=\"erpHtml\">";
        int startIdx = docContent.indexOf(marker);
        if (startIdx < 0) return docContent;
        int contentStart = startIdx + marker.length();
        int depth = 1;
        int i = contentStart;
        while (i < docContent.length() && depth > 0) {
            if (i + 6 <= docContent.length() && docContent.startsWith("</div>", i)) {
                depth--;
                if (depth == 0) return docContent.substring(contentStart, i).trim();
                i += 6;
            } else if (i + 4 <= docContent.length() && docContent.startsWith("<div", i)) {
                depth++;
                int gt = docContent.indexOf('>', i);
                i = (gt >= 0) ? gt + 1 : docContent.length();
            } else {
                i++;
            }
        }
        return docContent;
    }

    /**
     * 문서 저장 전 필수 메타데이터(분류코드, 사업장ID)를 준비합니다.
     *
     * @param docDto 대상 문서 DTO
     */
    private void prepareDocumentMetadata(AppDocumentDto docDto) {
        if ((docDto.getDocCategoryCode() == null || docDto.getDocCategoryCode().isEmpty()) && docDto.getFormId() != null) {
            try {
                AppFormDto formDto = appFormService.selectAppFormDetail(docDto.getFormId());
                if (formDto != null) {
                    docDto.setDocCategoryCode(formDto.getDocCategoryCode());
                }
            } catch (Exception e) {
                log.warn("Failed to fetch AppFormDetail for CategoryCode", e);
            }
        }
        if (docDto.getDocCategoryCode() == null || docDto.getDocCategoryCode().isEmpty()) {
            throw new OnerpBizException("MSG_APPR_0010", "문서 분류 코드를 찾을 수 없습니다.");
        }
        if (docDto.getOfficeId() == null || docDto.getOfficeId().isEmpty()) {
            docDto.setOfficeId(securityContextUtils.getCurrentOfficeId()
                    .orElseThrow(() -> new OnerpBizException(ErrorCode.UNAUTHORIZED)));
        }

        // [Fix] 기안자 정보(부서 포함) 강제 주입 또는 보완
        if (docDto.getWriterGuid() == null || docDto.getWriterGuid().isEmpty()) {
            docDto.setWriterGuid(securityContextUtils.getCurrentUserId()
                    .orElseThrow(() -> new OnerpBizException(ErrorCode.UNAUTHORIZED)));
        }
        if (docDto.getWriterName() == null || docDto.getWriterName().isEmpty()) {
            docDto.setWriterName(securityContextUtils.getCurrentUserName().orElse(""));
        }
        
        // 부서 정보 처리
        String currentDeptCode = securityContextUtils.getCurrentDeptCode().orElse("");
        if (docDto.getWriterDeptCode() == null || docDto.getWriterDeptCode().isEmpty()) {
            docDto.setWriterDeptCode(currentDeptCode);
        }
        // 부서명이 없고 부서코드는 있을 때 조회하여 설정
        if ((docDto.getWriterDeptName() == null || docDto.getWriterDeptName().isEmpty()) 
                && docDto.getWriterDeptCode() != null && !docDto.getWriterDeptCode().isEmpty()) {
            String deptName = appDocumentMapper.selectDeptName(docDto.getWriterDeptCode());
            docDto.setWriterDeptName(deptName);
        }
    }

    /**
     * 문서 마스터 데이터의 등록(Create), 수정(Update), 삭제(Delete)를 처리합니다.
     * 
     * @param docDto 문서 DTO
     * @param rowStatus 행 상태 ("C", "U", "D")
     */
    private void processMasterData(AppDocumentDto docDto, String rowStatus) {
        if ("C".equals(rowStatus)) {
            if (!AppStatus.DRAFT.getCode().equals(docDto.getStatusCode()) && docDto.getSubmittedAt() == null) {
                docDto.setSubmittedAt(LocalDateTime.now());
            }
            appDocumentMapper.insertAppDocument(docDto);
        } else if ("U".equals(rowStatus)) {
            if (!AppStatus.DRAFT.getCode().equals(docDto.getStatusCode()) && docDto.getSubmittedAt() == null) {
                docDto.setSubmittedAt(LocalDateTime.now());
            }
            appDocumentMapper.updateAppDocument(docDto);
            
            // 수정 시 기존 연관 데이터 삭제 (Full Update 전략: 삭제 후 재생성)
            Long docId = docDto.getDocId();
            appDocumentMapper.deleteAppApprovers(docId);
            appDocumentMapper.deleteAppDocAttaches(docId);
            appDocumentMapper.deleteAppReceivers(docId);
            appDocumentMapper.deleteAppReferees(docId);
        } else if ("D".equals(rowStatus)) {
            appDocumentMapper.deleteAppDocument(docDto.getDocId());
        }
    }

    /**
     * 결재선(Approvers) 정보를 저장합니다.
     * 
     * @param docDto 문서 DTO
     * @param docId 문서 ID
     * @param userId 생성자 ID
     */
    private void saveApprovers(AppDocumentDto docDto, Long docId, String userId) {
        if (docDto.getApproverList() == null) return;

        AtomicInteger order = new AtomicInteger(1);
        docDto.getApproverList().forEach(approver -> {
            approver.setDocId(docId);
            // GUID/ID 표준화 및 생성
            if (approver.getApproverGuid() == null && approver.getApproverId() != null) {
                approver.setApproverGuid(approver.getApproverId());
            }
            approver.setApproverId(UUID.randomUUID().toString());
            approver.setApproverOrder(order.getAndIncrement());
            
            if (approver.getApprovalGbCode() == null) {
                approver.setApprovalGbCode(ApprovalOrigin.INTERNAL.getCode());
            }
            approver.setCreatedBy(userId);
            appDocumentMapper.insertAppApprover(approver);
        });
    }

    /**
     * 수신결재자(S 타입)를 별도의 수신자 테이블(ONERP_APP_RECEIVER)에 동기화합니다.
     * 
     * @param docDto 문서 DTO
     * @param docId 문서 ID
     * @param userId 생성자 ID
     */
    private void syncReceivers(AppDocumentDto docDto, Long docId, String userId) {
        if (docDto.getApproverList() == null) return;

        // 수신결재자(S) -> AppReceiver(U type: User) 동기화
        docDto.getApproverList().stream()
            .filter(a -> ApprovalOrigin.RECEIVER.getCode().equals(a.getApprovalGbCode()))
            .forEach(approver -> {
                AppReceiverDto receiver = AppReceiverDto.builder()
                        .docId(docId)
                        .receiverId(approver.getApproverGuid())
                        .receiverName(approver.getApproverName())
                        .receiverDeptCode(approver.getApproverDeptCode())
                        .receiverDeptName(approver.getApproverDeptName())
                        .receiverPosition(approver.getApproverPosition())
                        .targetType("U") // User Type
                        .createdBy(userId)
                        .build();
                appDocumentMapper.insertAppReceiver(receiver);
            });
    }

    /**
     * 첨부파일 및 관련 문서 정보를 저장합니다.
     * 
     * @param docDto 문서 DTO
     * @param docId 문서 ID
     * @param userId 생성자 ID
     */
    private void saveAttachments(AppDocumentDto docDto, Long docId, String userId) {
        if (docDto.getRelatedDocList() == null) return;

        AtomicInteger order = new AtomicInteger(1);
        docDto.getRelatedDocList().forEach(attach -> {
            attach.setDocId(docId);
            if (attach.getAttachOrder() == null) {
                attach.setAttachOrder(order.getAndIncrement());
            }
            attach.setCreatedBy(userId);
            appDocumentMapper.insertAppDocAttach(attach);
        });
    }

    /**
     * 참조자 정보를 저장합니다.
     * 
     * @param docDto 문서 DTO
     * @param docId 문서 ID
     * @param userId 생성자 ID
     */
    private void saveReferees(AppDocumentDto docDto, Long docId, String userId) {
        if (docDto.getRefereeList() == null) return;

        docDto.getRefereeList().forEach(item -> {
            item.setDocId(docId);
            item.setCreatedBy(userId);
            appDocumentMapper.insertAppReferee(item);
        });
    }

    /**
     * 문서 상태가 '수신대기(5)'일 때, 실제 수신자가 존재하면 '수신진행(6)'으로 승격시킵니다.
     * 
     * @param docDto 문서 DTO
     */
    private void checkAndPromoteReceiverStatus(AppDocumentDto docDto) {
        if (AppStatus.RECEIVER_WAITING.getCode().equals(docDto.getStatusCode())) {
            boolean hasReceiverApprover = false;
            String firstReceiverId = null;

            // 1. 수신 결재자 라인 확인
            if (docDto.getApproverList() != null) {
                Optional<AppApproverDto> firstReceiver = docDto.getApproverList().stream()
                        .filter(a -> ApprovalOrigin.RECEIVER.getCode().equals(a.getApprovalGbCode()))
                        .min(Comparator.comparingInt(a -> a.getApproverOrder() != null ? a.getApproverOrder() : 999));
                
                if (firstReceiver.isPresent()) {
                    hasReceiverApprover = true;
                    firstReceiverId = firstReceiver.get().getApproverGuid();
                }
            }
            
            // 2. 명시적 수신자 리스트 확인 (Fallback)
            if (!hasReceiverApprover && docDto.getReceiverList() != null && !docDto.getReceiverList().isEmpty()) {
                hasReceiverApprover = true;
                firstReceiverId = docDto.getReceiverList().get(0).getReceiverId(); // 첫 번째 수신자
            }

            if (hasReceiverApprover) {
                docDto.setStatusCode(AppStatus.RECEIVER_IN_PROGRESS.getCode());
                appDocumentMapper.updateAppDocument(docDto);
                
                // 🆕 수동 수신자 지정 후 승격 시, 첫 번째 수신결재자에게 메일 발송
                if (firstReceiverId != null) {
                    try {
                        approvalEmailService.sendGenericEmail(docDto, List.of(firstReceiverId), "RECEIVER_REQ", null);
                    } catch (Exception e) {
                        log.warn("수신자 수동 지정 후 메일 발송 중 에러 발생: docId={}, error={}", docDto.getDocId(), e.getMessage());
                    }
                }
            }
        }
    }

    /**
     * ERP 연동 정보를 수신하여 문서를 생성하거나 업데이트합니다.
     * 
     * @param erpLinkDto ERP 연동 DTO
     * @param userId 요청자 ID
     * @return 생성되거나 수정된 문서 ID
     */
    @Transactional
    public Long importFromErp(AppErpLinkDto erpLinkDto, String userId) {
        if (erpLinkDto == null) throw new OnerpBizException(ErrorCode.INVALID_INPUT);

        // 1. 기존 연동 문서 확인 및 업데이트
        if (erpLinkDto.getDocId() != null && erpLinkDto.getDocId() > 0) {
            Long docId = erpLinkDto.getDocId();
            if (erpLinkDto.getErpHtml() != null && !erpLinkDto.getErpHtml().isEmpty()) {
                AppDocumentDto doc = appDocumentMapper.selectAppDocumentDetail(docId);
                if (doc != null) {
                    doc.setDocContent(erpLinkDto.getErpHtml());
                    doc.setMDocContent(erpLinkDto.getErpHtmlM());
                    doc.setUpdatedBy(userId);
                    doc.setDocTitle(erpLinkDto.getErpTitle());
                    appDocumentMapper.updateAppDocument(doc);
                    appDocumentMapper.updateAppErpLinkHtmlByDocId(docId, erpLinkDto.getErpHtml(), erpLinkDto.getErpHtmlM());
                    return docId;
                }
            }
        }
        
        // 2. 신규 문서 객체 생성
        AppDocumentDto docDto = new AppDocumentDto();
        docDto.setDocTitle(erpLinkDto.getErpTitle());
        docDto.setDocContent(erpLinkDto.getErpHtml());
        docDto.setMDocContent(erpLinkDto.getErpHtmlM());
        docDto.setFormId(erpLinkDto.getFormId());
        docDto.setIsUrgent(erpLinkDto.getIsUrgent());
        docDto.setPaymentPlanDate(erpLinkDto.getPaymentPlanDate());
        docDto.setOfficeId(erpLinkDto.getOfficeId());
        
        if (erpLinkDto.getFileKey() != null) {
            docDto.setFileKey(erpLinkDto.getFileKey());
            docDto.setFileCount(1);
        }

        docDto.setStatusCode(AppStatus.DRAFT.getCode()); // 기본값: Draft
        docDto.setCreatedBy(userId);
        docDto.setWriterGuid(userId);
        docDto.setWriterName(Optional.ofNullable(erpLinkDto.getWriterName()).orElse("ERP User"));

        // 3. 문서 저장 실행
        Long docId = saveAppDocument(docDto);
        
        // 4. ERP 연동 정보 신규 저장 (eatKey 콤마 구분 시 각각 1건씩 insert)
        erpLinkDto.setCreatedBy(userId);
        String eatKeys = erpLinkDto.getEatKey() != null ? erpLinkDto.getEatKey() : "";
        for (String eatKeyValue : eatKeys.split(",")) {
            String trimmed = eatKeyValue != null ? eatKeyValue.trim() : "";
            if (trimmed.isEmpty()) continue;
            erpLinkDto.setEatKey(trimmed);
            erpLinkDto.setDocId(docId);
            appDocumentMapper.insertAppErpLink(erpLinkDto);
        }       

        // 5. Link 테이블에 생성된 DocID 업데이트
        //appDocumentMapper.updateAppErpLinkDocId(erpLinkDto.getErpLinkId(), docId);

        return docId;
    }

    /**
     * 결재 행위(승인, 반려, 전결 등)를 처리합니다.
     * 결재 순서를 검증하고, 결재 상태를 업데이트하며, 최종 승인 시 후속 처리를 수행합니다.
     * 
     * @param docId 문서 ID
     * @param userId 결재자 ID
     * @param actionCode 결재 액션 코드 (승인, 반려 등)
     * @param comment 결재 의견
     */
    @Transactional
    public void processSign(Long docId, String userId, String actionCode, String comment) {
        AppDocumentDto doc = Optional.ofNullable(appDocumentMapper.selectAppDocumentDetail(docId))
                .orElseThrow(() -> new OnerpBizException(ErrorCode.DATA_NOT_FOUND));

        List<AppApproverDto> approvers = appDocumentMapper.selectAppApproverList(docId);
        
        // 1. 사용자 식별 및 권한 체크 (미결재 상태인 내 차례의 결재선 우선 찾기)
        AppApproverDto me = approvers.stream()
                .filter(a -> a.getApproverGuid().equals(userId))
                .filter(a -> ApprovalOrigin.INTERNAL.getCode().equals(a.getApprovalGbCode()) || 
                             ApprovalOrigin.RECEIVER.getCode().equals(a.getApprovalGbCode()))
                .filter(a -> a.getApprovalResultCode() == null) // 아직 결재 전인 상태만 대상
                .min(Comparator.comparingInt(AppApproverDto::getApproverOrder)) // 그 중 순서가 가장 빠른 것
                .orElseThrow(() -> new OnerpBizException(ErrorCode.ACCESS_DENIED, "결재할 대상이 아니거나 이미 처리되었습니다."));

        // 2. 순서 유효성 체크 (Blocking Check)
        validateApprovalSequence(me, approvers);

        // 3. 결재 상태 및 정보 업데이트
        me.setApprovalResultCode(actionCode);
        me.setApprovedAt(LocalDateTime.now());
        me.setComment(comment);
        appDocumentMapper.updateAppApprover(me);

        log.info("사용자 {} 가 문서 {} 에 대해 {} 처리를 수행했습니다.", userId, docId, actionCode);

        ApprovalAction action = ApprovalAction.of(actionCode);

        // 4. 반려 처리 (Reject)
        if (action == ApprovalAction.REJECT) {
            handleReject(doc, me, userId);
            return;
        }

        // 5. 승인 처리 (Approve)의 후속 작업
        if (ApprovalOrigin.INTERNAL.getCode().equals(me.getApprovalGbCode())) {
            handleInternalApproval(doc, approvers, userId);
        } else if (ApprovalOrigin.RECEIVER.getCode().equals(me.getApprovalGbCode())) {
            handleReceiverApproval(doc, approvers, userId);
        }
    }

    /**
     * 참조자가 문서를 확인(읽음) 처리합니다.
     * 
     * @param docId 문서 ID
     * @param userId 참조자 ID
     */
    @Transactional
    public void confirmReference(Long docId, String userId) {
        int updated = appDocumentMapper.updateRefereeReadStatus(docId, userId);
        // 이미 읽었거나 대상이 아닌 경우 에러를 낼지, 조용히 넘어갈지 결정 (여기선 0건이면 무시하거나 로그만)
        if (updated == 0) {
            log.warn("참조 확인 처리 대상이 아니거나 이미 처리됨. DocId: {}, User: {}", docId, userId);
        }
    }

    /**
     * 결재 순서의 유효성을 검증합니다.
     * 이전 순번의 결재자가 아직 승인하지 않은 경우 예외를 발생시킵니다.
     * 
     * @param me 현재 결재자 정보
     * @param approvers 전체 결재자 목록
     * @throws OnerpBizException 순서 위반 시 발생
     */
    private void validateApprovalSequence(AppApproverDto me, List<AppApproverDto> approvers) {
        String myGbCode = me.getApprovalGbCode();
        boolean isBlocked = approvers.stream()
                .filter(a -> myGbCode.equals(a.getApprovalGbCode())) // 동일 그룹(내부/수신) 내에서만 비교
                .filter(a -> a.getApproverOrder() < me.getApproverOrder())
                // 합의(3)나 참조(8) 등 병렬 처리 가능한 유형은 제외하고 체크
                .anyMatch(a -> a.getApprovalResultCode() == null && 
                             !ApprovalType.AGREEMENT.getCode().equals(a.getApprovalTypeCode()) && 
                             !ApprovalType.REFERENCE.getCode().equals(a.getApprovalTypeCode()));

        if (isBlocked) {
            String msg = ApprovalOrigin.RECEIVER.getCode().equals(myGbCode) ? 
                    "이전 수신 결재자가 아직 승인하지 않았습니다." : "이전 결재자가 아직 승인하지 않았습니다.";
            throw new OnerpBizException("MSG_APPR_ERR_SEQ", msg);
        }
    }

    /**
     * 문서 반려 처리를 수행합니다.
     * 
     * @param doc 문서 DTO
     * @param me 반려한 결재자 정보
     * @param userId 처리자 ID
     */
    private void handleReject(AppDocumentDto doc, AppApproverDto me, String userId) {
        if (ApprovalOrigin.RECEIVER.getCode().equals(me.getApprovalGbCode())) {
            doc.setStatusCode(AppStatus.RECEIVER_RETURNED.getCode()); // 수신반려 (8)
        } else {
            doc.setStatusCode(AppStatus.REJECTED.getCode()); // 일반반려 (4)
        }
        doc.setUpdatedBy(userId);
        appDocumentMapper.updateAppDocument(doc);
        
        // 🆕 반려 메일 발송 (공통)
        try {
            String comment = me.getComment() != null ? me.getComment() : "반려";
            approvalEmailService.sendGenericEmail(doc, List.of(doc.getWriterGuid()), "REJECTED", comment);
        } catch (Exception e) {
            log.warn("반려 메일 발송 중 에러 발생: docId={}, error={}", doc.getDocId(), e.getMessage());
        }
    }

    /**
     * 내부 결재(Internal) 완료 여부를 확인하고, 최종 승인 시 처리 로직을 호출합니다.
     * 
     * @param doc 문서 DTO
     * @param approvers 결재자 목록
     * @param userId 처리자 ID
     */
    private void handleInternalApproval(AppDocumentDto doc, List<AppApproverDto> approvers, String userId) {
        boolean allApproved = approvers.stream()
                .filter(a -> ApprovalOrigin.INTERNAL.getCode().equals(a.getApprovalGbCode()))
                .filter(a -> !ApprovalType.REFERENCE.getCode().equals(a.getApprovalTypeCode()))
                .allMatch(a -> a.getApprovalResultCode() != null);

        if (allApproved) {
            processFinalApproval(doc, approvers, userId);
        } else {
            // 다음 결재자에게 알림 발송 
            notifyNextApprover(doc, approvers);
        }
    }

    /**
     * 내부 결재가 모두 완료되었을 때, 문서 상태를 최종 승인(Completed)하거나 수신처로 이관합니다.
     * 
     * @param doc 문서 DTO
     * @param approvers 결재자 목록
     * @param userId 처리자 ID
     */
    private void processFinalApproval(AppDocumentDto doc, List<AppApproverDto> approvers, String userId) {
        AppFormDto formDto = appFormService.selectAppFormDetail(doc.getFormId());
        String receiveDeptCode = formDto != null ? formDto.getReceiveDeptCode() : null;
        boolean autoAssign = formDto != null && "Y".equals(formDto.getAutoAssignReceiver());

        boolean isFinalComplete = false;

        if (receiveDeptCode != null && !receiveDeptCode.isEmpty()) {
            if (autoAssign) {
                // 수신자 자동 지정 및 수신 진행 상태로 전환
                doc.setStatusCode(AppStatus.RECEIVER_IN_PROGRESS.getCode());
                createAutoAssignedReceivers(doc, approvers, userId);
            } else {
                // 수신 담당자 지정 대기 상태로 전환
                doc.setStatusCode(AppStatus.RECEIVER_WAITING.getCode());
            }
        } else {
            // 수신처가 없으면 최종 완료 처리
            doc.setStatusCode(AppStatus.COMPLETED.getCode());
            doc.setCompletedAt(LocalDateTime.now());
            isFinalComplete = true; // 최종완료 플래그
        }

        doc.setUpdatedBy(userId);
        appDocumentMapper.updateAppDocument(doc);
        
        // 최종 결재완료(3) 시에만 후처리 로직 실행
        if (isFinalComplete) {
            // 업무 서비스 콜백 호출
            try {
                approvalPostProcessDispatcher.dispatch(doc, userId);
            } catch (Exception e) {
                log.warn("승인 후처리 디스패치 오류: docId={}, formId={}, error={}",
                        doc.getDocId(), doc.getFormId(), e.getMessage());
            }
            
            // 승인 완료 메일 발송
            try {
                sendApprovalNotificationEmail(doc);
            } catch (Exception e) {
                log.warn("승인 메일 발송 중 에러 발생: docId={}, error={}", doc.getDocId(), e.getMessage());
            }
        }
    }
    
    /**
     * 🆕 승인 완료 메일을 공통 포맷으로 발송합니다
     * 
     * @param doc 완료된 문서
     */
    private void sendApprovalNotificationEmail(AppDocumentDto doc) {
        if (doc == null || doc.getWriterGuid() == null) {
            return;
        }
        approvalEmailService.sendGenericEmail(doc, List.of(doc.getWriterGuid()), "COMPLETED", null);
    }

    /**
     * 양식에 지정된 수신처 정보를 기반으로 수신 결재자와 수신자 정보를 자동 생성합니다.
     * 
     * @param doc 문서 DTO
     * @param approvers 기존 결재자 목록
     * @param userId 처리자 ID
     */
    private void createAutoAssignedReceivers(AppDocumentDto doc, List<AppApproverDto> approvers, String userId) {
        List<AppFormReceiverDto> formReceivers = appFormService.selectAppFormReceiverList(doc.getFormId());
        if (formReceivers == null || formReceivers.isEmpty()) {
             doc.setStatusCode(AppStatus.RECEIVER_WAITING.getCode()); // 수신자가 없으면 대기 상태로 Fallback
             return;
        }

        int startOrder = approvers.stream()
                .mapToInt(AppApproverDto::getApproverOrder)
                .max().orElse(0) + 1;
        AtomicInteger order = new AtomicInteger(startOrder);

        for (AppFormReceiverDto fr : formReceivers) {
            // 1. 수신자 테이블(ONERP_APP_RECEIVER)에 추가
            AppReceiverDto receiver = AppReceiverDto.builder()
                .docId(doc.getDocId())
                .receiverId(fr.getReceiverId())
                .targetType(fr.getReceiverType())
                .receiverName(fr.getReceiverName())
                .receiverDeptCode(fr.getReceiverDeptCode())
                .receiverDeptName(fr.getReceiverDeptName())
                .receiverPosition(fr.getReceiverPosition())
                .createdBy(userId)
                .build();
            appDocumentMapper.insertAppReceiver(receiver);

            // 2. 수신 결재 라인(ONERP_APP_APPROVER)에 추가
            AppApproverDto recvAppr = new AppApproverDto();
            recvAppr.setDocId(doc.getDocId());
            recvAppr.setApproverId(UUID.randomUUID().toString());
            recvAppr.setApproverGuid(fr.getReceiverId());
            recvAppr.setApproverName(fr.getReceiverName());
            recvAppr.setApproverDeptCode(fr.getReceiverDeptCode());
            recvAppr.setApproverDeptName(fr.getReceiverDeptName());
            recvAppr.setApproverPosition(fr.getReceiverPosition());
            recvAppr.setApproverOrder(order.getAndIncrement());
            recvAppr.setApprovalTypeCode(ApprovalType.AUDIT.getCode()); // 감사(4) 또는 수신전용 타입 사용
            recvAppr.setApprovalGbCode(ApprovalOrigin.RECEIVER.getCode());
            recvAppr.setCreatedBy(userId);
            appDocumentMapper.insertAppApprover(recvAppr);
        }
        
        // 🆕 수신자 자동지정 시 첫 번째 수신결재자에게 메일 발송
        try {
            if (!formReceivers.isEmpty()) {
                String firstReceiverId = formReceivers.get(0).getReceiverId();
                if (firstReceiverId != null) {
                    approvalEmailService.sendGenericEmail(doc, List.of(firstReceiverId), "RECEIVER_REQ", null);
                }
            }
        } catch (Exception e) {
            log.warn("자동지정 수신 메일 발송 중 에러 발생: docId={}, error={}", doc.getDocId(), e.getMessage());
        }
    }

    /**
     * 수신 결재자가 승인했을 때의 로직을 처리합니다. All Approved 시 수신완료 처리합니다.
     * 
     * @param doc 문서 DTO
     * @param approvers 결재자 목록
     * @param userId 처리자 ID
     */
    private void handleReceiverApproval(AppDocumentDto doc, List<AppApproverDto> approvers, String userId) {
        AppStatus currentStatus = AppStatus.of(doc.getStatusCode());
        if (currentStatus != AppStatus.RECEIVER_IN_PROGRESS && currentStatus != AppStatus.RECEIVER_COMPLETED) {
            doc.setStatusCode(AppStatus.RECEIVER_IN_PROGRESS.getCode());
        }

        boolean allReceiversApproved = approvers.stream()
                .filter(a -> ApprovalOrigin.RECEIVER.getCode().equals(a.getApprovalGbCode()))
                .allMatch(a -> a.getApprovalResultCode() != null);

        if (allReceiversApproved) {
            doc.setStatusCode(AppStatus.RECEIVER_COMPLETED.getCode());
            // doc.setCompletedAt(LocalDateTime.now()); // 필요 시 완료일시 업데이트
        }
        
        doc.setUpdatedBy(userId);
        appDocumentMapper.updateAppDocument(doc);
        
        if (allReceiversApproved) {
            // 🆕 수신완료(7) 시 업무 서비스 콜백 호출 및 메일 발송 수행
            try {
                approvalPostProcessDispatcher.dispatch(doc, userId);
            } catch (Exception e) {
                log.warn("수신 승인 후처리 디스패치 오류: docId={}, formId={}, error={}",
                        doc.getDocId(), doc.getFormId(), e.getMessage());
            }

            try {
                sendApprovalNotificationEmail(doc);
            } catch (Exception e) {
                log.warn("수신 승인 완료 메일 발송 중 에러 발생: docId={}, error={}", doc.getDocId(), e.getMessage());
            }
        } else {
            // 🆕 다중 수신자일 경우, 다음 수신 결재자에게 메일 발송
            notifyNextReceiverApprover(doc, approvers);
        }
    }

    /**
     * 다중 수신 결재 시 다음 순서의 미결재 수신 결재자에게 알림 메일을 발송합니다.
     * 
     * @param doc 문서 DTO
     * @param approvers 전체 결재자 목록
     */
    private void notifyNextReceiverApprover(AppDocumentDto doc, List<AppApproverDto> approvers) {
        approvers.stream()
                .filter(a -> ApprovalOrigin.RECEIVER.getCode().equals(a.getApprovalGbCode()))
                .filter(a -> a.getApprovalResultCode() == null)
                .min(Comparator.comparingInt(AppApproverDto::getApproverOrder))
                .ifPresent(next -> {
                    log.info("[NOTIFICATION] 다음 수신결재자({})에게 알림을 발송합니다. DocId={}", next.getApproverName(), doc.getDocId());
                    approvalEmailService.sendGenericEmail(doc, List.of(next.getApproverGuid()), "NEXT_APPR", null);
                });
    }


    /**
     * 다음 순서의 미결재 결재자에게 알림 메일을 발송합니다.
     * 
     * @param doc 문서 DTO
     * @param approvers 전체 결재자 목록
     */
    private void notifyNextApprover(AppDocumentDto doc, List<AppApproverDto> approvers) {
        approvers.stream()
                .filter(a -> ApprovalOrigin.INTERNAL.getCode().equals(a.getApprovalGbCode()))
                .filter(a -> a.getApprovalResultCode() == null)
                .min(Comparator.comparingInt(AppApproverDto::getApproverOrder))
                .ifPresent(next -> {
                    log.info("[NOTIFICATION] 다음 결재자({})에게 알림을 발송합니다. DocId={}", next.getApproverName(), doc.getDocId());
                    approvalEmailService.sendGenericEmail(doc, List.of(next.getApproverGuid()), "NEXT_APPR", null);
                });
    }


}
