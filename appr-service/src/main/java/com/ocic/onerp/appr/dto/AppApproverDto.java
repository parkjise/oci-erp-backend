/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppApproverDto.java (appr-service)
 * 설명        : 결재 문서 결재자 정보 DTO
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
@Schema(description = "결재 문서 결재자 정보 DTO")
public class AppApproverDto {

    @Schema(description = "문서ID", example = "202601120001", hidden = true)
    private Long docId;

    @Schema(description = "결재자ID (GUID 등 식별자)", example = "approver-guid-001")
    private String approverId;

    @Schema(description = "결재자GUID", example = "approver-guid-001")
    private String approverGuid;

    @Schema(description = "결재자명", example = "김철수")
    private String approverName;

    @Schema(description = "결재자부서코드", example = "DEPT02")
    private String approverDeptCode;

    @Schema(description = "결재자부서명", example = "재무팀")
    private String approverDeptName;

    @Schema(description = "결재자직위", example = "차장")
    private String approverPosition;

    @Schema(description = "결재순서", example = "2")
    private Integer approverOrder;

    @Schema(description = "결재유형코드 (0~9)", example = "3")
    private String approvalTypeCode;

    @Schema(description = "결재구분코드 (I:발의, P:경유, S:수신)", example = "P")
    private String approvalGbCode;

    @Schema(description = "수신부서ID", example = "DEPT02")
    private String receiveDeptId;

    @Schema(description = "결재처리결과코드 (1:승인, 2:반려)", example = "1")
    private String approvalResultCode;

    @Schema(description = "결재의견", example = "승인합니다.")
    private String approvalComment;

    @Schema(description = "결재의견(Alias)", example = "승인합니다.")
    private String comment; // Added to match service usage

    @Schema(description = "결재일시")
    private LocalDateTime approvedAt;

    @Schema(description = "열람여부 (Y:열람, N:미열람)", example = "Y")
    private String isRead;

    @Schema(description = "열람일시")
    private LocalDateTime readAt;

    @Schema(description = "결재선변경가능여부", example = "N")
    private String canEditLine;

    @Schema(description = "내용변경가능여부", example = "N")
    private String canEditContent;

    @Schema(description = "실제결재자GUID (대결 시)", example = "delegate-guid")
    private String actualApproverGuid;

    @Schema(description = "실제결재자명 (대결 시)", example = "이대리")
    private String actualApproverName;

    @Schema(description = "대결여부", example = "N")
    private String isDelegated;

    @Schema(description = "생성자GUID")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;
    


    @Schema(description = "행 상태")
    private String rowStatus;
}
