/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppFormReceiverDto.java (appr-service)
 * 설명        : 결재 양식 수신결재자 DTO
 */
package com.ocic.onerp.appr.dto;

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
@Schema(description = "결재 양식 수신결재자 DTO")
public class AppFormReceiverDto {

    @Schema(description = "양식ID", example = "1001", hidden = true)
    private Long formId;

    @Schema(description = "수신자ID (사용자GUID/부서코드)", example = "user-guid-001")
    private String receiverId;

    @Schema(description = "수신자구분 (U:사용자, D:부서)", example = "U")
    private String receiverType;

    @Schema(description = "수신자명", example = "홍길동")
    private String receiverName;

    @Schema(description = "수신자부서코드", example = "DEPT01")
    private String receiverDeptCode;

    @Schema(description = "수신자부서명", example = "개발팀")
    private String receiverDeptName;

    @Schema(description = "수신자직위", example = "사원")
    private String receiverPosition;

    @Schema(description = "수신자직위명", example = "사원")
    private String receiverPositionName;

    @Schema(description = "정렬순서", example = "1")
    private Integer sortOrder;

    @Schema(description = "생성자", example = "user1")
    private String createdBy;
}
