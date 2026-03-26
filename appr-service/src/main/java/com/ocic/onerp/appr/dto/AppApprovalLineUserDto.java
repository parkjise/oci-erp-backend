/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppApprovalLineUserDto.java (appr-service)
 * 설명        : 즐겨찾기 결재선 결재자 정보 DTO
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
@Schema(description = "즐겨찾기 결재선 결재자 정보 DTO")
public class AppApprovalLineUserDto {

    @Schema(description = "결재선ID", example = "100", hidden = true)
    private Long lineId;

    @Schema(description = "결재자GUID", example = "approver-guid-001")
    private String approverGuid;

    @Schema(description = "결재자명", example = "홍길동")
    private String approverName;

    @Schema(description = "결재자부서코드", example = "DEPT01")
    private String approverDeptCode;

    @Schema(description = "결재자부서명", example = "인사팀")
    private String approverDeptName;

    @Schema(description = "결재자직위", example = "팀장")
    private String approverPosition;

    @Schema(description = "결재순서", example = "1")
    private Integer approverOrder;

    @Schema(description = "결재유형코드 (0:회람, 1:검토, 2:합의, 3:결재, 4:경유, 5:수신, 6:배포, 7:발의, 8:후결, 9:기타)", example = "3")
    private String approvalTypeCode;

    @Schema(description = "대상구분 (U:개인, D:부서)", example = "U")
    private String targetType;

    @Schema(description = "결재선변경가능여부 (Y:가능, N:불가)", example = "N")
    private String canEditLine;

    @Schema(description = "내용변경가능여부 (Y:가능, N:불가)", example = "N")
    private String canEditContent;

    @Schema(description = "등록일시")
    private LocalDateTime createdAt;

    @Schema(description = "사업장ID (자동주입)", hidden = true)
    private String officeId;

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
    private String rowStatus;
}
