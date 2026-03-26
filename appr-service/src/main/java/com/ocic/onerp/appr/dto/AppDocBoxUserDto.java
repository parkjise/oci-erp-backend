/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppDocBoxUserDto.java (appr-service)
 * 설명        : 문서함 사용자 권한 DTO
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
@Schema(description = "문서함 사용자 권한 DTO")
public class AppDocBoxUserDto {

    @Schema(description = "문서함ID", example = "10")
    private Long docBoxId;

    @Schema(description = "사용자GUID", example = "user-guid-001")
    private String userGuid;

    @Schema(description = "사용자명", example = "홍길동")
    private String userName;

    @Schema(description = "생성자GUID")
    private String createdBy;

    @Schema(description = "생성일시")
    private LocalDateTime createdAt;
}
