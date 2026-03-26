/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppFormDto.java (appr-service)
 * 설명        : 결재 양식 마스터 정보 DTO
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.dto;

import java.time.LocalDateTime;
import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "결재 양식 마스터 정보 DTO")
public class AppFormDto {

    @Schema(description = "양식ID", example = "1001")
    private Long formId;

    @Schema(description = "양식그룹코드", example = "HR")
    private String formGroupCode;

    @Schema(description = "양식명", example = "휴가신청서")
    private String formName;

    @Schema(description = "제목헤더", example = "휴가신청서")
    private String formTitleHeader;

    @Schema(description = "기본제목", example = "{YYYY}년 휴가신청서")
    private String formDefaultTitle;

    @Schema(description = "양식내용 (HTML)", example = "<html>...</html>")
    private String formContent;

    @Schema(description = "사용여부 (Y:사용, N:미사용)", example = "Y")
    private String isUse;

    @Schema(description = "숨김여부", example = "N")
    private String isHide;

    @Schema(description = "에디터사용여부", example = "Y")
    private String isEditor;

    @Schema(description = "공지사항등록여부", example = "N")
    private String isNotice;

    @Schema(description = "보존년한", example = "5Y")
    private String retentionYears;

    @Schema(description = "비고", example = "인사팀 휴가 신청 양식")
    private String remark;

    @Schema(description = "수신부서코드", example = "DEPT02")
    private String receiveDeptCode;

    @Schema(description = "문서분류코드", example = "GENERAL")
    private String docCategoryCode;

    @Schema(description = "양식종류코드", example = "TYPE_A")
    private String formCategoryCode;

    @Schema(description = "보안등급", example = "S")
    private String securityLevel;

    @Schema(description = "공전소대상여부 (Y:대상, N:미대상)", example = "N")
    private String isArchive;

    @Schema(description = "단독결재허용여부 (Y:허용, N:불허)", example = "Y")
    private String allowSingleSign;

    @Schema(description = "수신결재자자동지정여부 (Y:자동, N:수동)", example = "Y")
    private String autoAssignReceiver;

    @Schema(description = "공개여부", example = "Y")
    private String isPublic;

    @Schema(description = "생성자GUID", example = "user-guid-001")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @Schema(description = "수정자GUID")
    private String updatedBy;

    @Schema(description = "수정일시")
    private LocalDateTime updatedAt;

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
    private String rowStatus;

    @Schema(description = "수신결재자 목록")
    private java.util.List<AppFormReceiverDto> receiverList;
}
