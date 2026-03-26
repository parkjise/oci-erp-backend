/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppReceiverDto.java (appr-service)
 * 설명        : 결재 문서 수신자/회람자/배포자 공통 DTO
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
@Schema(description = "결재 문서 수신/회람/배포자 정보 DTO")
public class AppReceiverDto {

    @Schema(description = "문서ID", hidden = true)
    private Long docId;

    @Schema(description = "대상자ID (PK)", example = "user-guid-002")
    private String receiverId; // Table column matches: RECEIVER_ID, REFEREE_ID, DISTRIBUTOR_ID

    @Schema(description = "대상자명", example = "이수신")
    private String receiverName;

    @Schema(description = "수신자부서코드", example = "DEPT01")
    private String receiverDeptCode;

    @Schema(description = "수신자부서명", example = "영업팀")
    private String receiverDeptName;

    @Schema(description = "수신자직위", example = "팀장")
    private String receiverPosition;

    @Schema(description = "대상구분 (U:개인, D:부서)", example = "U")
    private String targetType;

    @Schema(description = "처리/확인여부 (Y/N)", example = "N")
    private String isProcessed; // or IS_READ

    @Schema(description = "처리/확인일시")
    private LocalDateTime processedAt; // or READ_AT

    @Schema(description = "생성자GUID")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;

    @Schema(description = "행 상태")
    private String rowStatus;
}
