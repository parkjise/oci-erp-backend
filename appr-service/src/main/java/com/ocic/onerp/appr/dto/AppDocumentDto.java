/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocumentDto.java (appr-service)
 * 설명        : 결재 문서 마스터 및 통합 DTO
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.dto;

import java.time.LocalDateTime;
import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "결재 문서 통합 DTO")
public class AppDocumentDto {

    @Schema(description = "문서ID", example = "202601120001")
    private Long docId;

    @Schema(description = "양식ID", example = "1001")
    private Long formId;

    @Schema(description = "사업장ID (DOC_NO 생성용)", example = "OSE")
    private String officeId;

    @Schema(description = "문서분류코드 (DOC_NO 생성용)", example = "326")
    private String docCategoryCode;

    // Join 정보
    @Schema(description = "양식명", example = "휴가신청서")
    private String formName;

    @Schema(description = "단독결재허용여부 (Y:허용, N:불허)", example = "Y")
    private String allowSingleSign;

    @Schema(description = "수신부서코드 (양식설정)", example = "DEPT02")
    private String receiveDeptCode;

    @Schema(description = "수신부서명 (양식설정)", example = "인사팀")
    private String receiveDeptName;

    @Schema(description = "문서번호", example = "HR-2026-0001")
    private String docNo;

    @Schema(description = "문서제목", example = "1월 정기 휴가 신청")
    private String docTitle;

    @Schema(description = "문서내용 (HTML/Editor)", example = "<p>휴가 신청합니다.</p>")
    private String docContent;

    @JsonProperty("mDocContent")
    @Schema(description = "모바일 문서내용", example = "<p>모바일 본문...</p>")
    private String mDocContent;

    @Schema(description = "상신자GUID", example = "user-guid-001")
    private String writerGuid;

    @Schema(description = "상신자명", example = "강개발")
    private String writerName;

    @Schema(description = "발의부서코드", example = "DEV01")
    private String writerDeptCode;

    @Schema(description = "발의부서명", example = "개발팀")
    private String writerDeptName;

    @Schema(description = "현재/최종 결재자명", example = "이부장")
    private String currApproverName;

    @Schema(description = "결재상태코드 (0:임시, 1:취소, 2:진행, 3:완료, 4:반려, 9:삭제)", example = "2")
    private String statusCode;

    @Schema(description = "긴급결재여부", example = "N")
    private String isUrgent;

    @Schema(description = "삭제여부", example = "N")
    private String isDeleted;

    @Schema(description = "상신일시")
    private LocalDateTime submittedAt;

    @Schema(description = "결재완료일시")
    private LocalDateTime completedAt;

    @Schema(description = "지급예정일")
    private LocalDateTime paymentPlanDate;

    @Schema(description = "보존년한", example = "5Y")
    private String retentionYears;

    @Schema(description = "보안등급", example = "S")
    private String securityLevel;

    @Schema(description = "첨부파일키 (공통 파일 서비스)", example = "123456789")
    private Long fileKey;

    @Schema(description = "파일수", example = "2")
    private Integer fileCount;

    @Schema(description = "생성자")
    private String createdBy;
    @Schema(description = "생성일시")
    private LocalDateTime createdAt;
    @Schema(description = "수정자")
    private String updatedBy;
    @Schema(description = "수정일시")
    private LocalDateTime updatedAt;

    // --- Detail Lists ---
    @Schema(description = "결재선 정보 목록")
    private List<AppApproverDto> approverList;

    @Schema(description = "수신자 목록")
    private List<AppReceiverDto> receiverList;

    @Schema(description = "회람자 목록")
    private List<AppReceiverDto> refereeList;

    @Schema(description = "관련문서 목록")
    private List<AppDocAttachDto> relatedDocList;

    @Schema(description = "검색년도 (조회조건)", example = "2026", hidden = true)
    private String year;

    @Schema(description = "행 상태 (C, U, D)", hidden = true)
    private String rowStatus;
    
    @Schema(description = "양식")
    private String formTemplate;
}
