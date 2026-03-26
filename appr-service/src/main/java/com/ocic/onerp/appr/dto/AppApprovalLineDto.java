/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppApprovalLineDto.java (appr-service)
 * 설명        : 즐겨찾기 결재선 마스터 DTO
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.dto;

import java.time.LocalDateTime;
import java.util.List;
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
@Schema(description = "즐겨찾기 결재선 DTO")
public class AppApprovalLineDto {

    @Schema(description = "결재선ID", example = "100")
    private Long lineId;

    @Schema(description = "소유자GUID", example = "user-guid-001")
    private String ownerGuid;

    @Schema(description = "결재선명", example = "팀장 전결 라인")
    private String lineName;

    @Schema(description = "기본결재선여부 (Y:기본, N:일반)", example = "N")
    private String isDefault;

    @Schema(description = "비고", example = "자주 사용하는 라인")
    private String remark;

    @Schema(description = "정렬순서", example = "1")
    private Integer sortOrder;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @Schema(description = "수정일시")
    private LocalDateTime updatedAt;

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", hidden = true)
    private String rowStatus;

    @Schema(description = "결재선 결재자 목록")
    private List<AppApprovalLineUserDto> approvers;
}
