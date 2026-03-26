/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AppErpLinkDto.java
 * 설명        : ERP 연동 정보를 위한 DTO (ONERP_APP_ERP_LINK)
 * 변경이력    :
 * - 2026.01.12 : ckkim (최초 작성)
 */
package com.ocic.onerp.appr.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Schema(description = "ERP 연동 정보")
public class AppErpLinkDto {

    @Schema(description = "ERP 연동 ID (PK)", example = "1001")
    private Long erpLinkId;

    @Schema(description = "문서 ID (FK)", example = "20240101001")
    private Long docId;

    @Schema(description = "양식 ID (FK)", example = "FORM_001")
    private Long formId;

    @Schema(description = "테이블 명", example = "ACC_SLIP_HEADER")
    private String tableNm;

    @Schema(description = "ERP 결재 연동 ID", example = "1000")
    private String eatKey;

    @Schema(description = "ERP 제목", example = "1월 지출결의서")
    private String erpTitle;

    @Schema(description = "ERP 내용", example = "지출결의 내용...")
    private String erpContent;

    @Schema(description = "ERP HTML 본문")
    private String erpHtml;

    @Schema(description = "ERP 모바일 HTML 본문")
    private String erpHtmlM;

    @Schema(description = "수신 부서 코드", example = "DEPT_001")
    private String receiveDeptCode;

    @Schema(description = "긴급 결재 여부 (Y/N)", example = "N")
    private String isUrgent;

    @Schema(description = "지급 예정일", example = "2024-01-31")
    private LocalDateTime paymentPlanDate;

    @Schema(description = "첨부파일 키", example = "FILE_KEY_123")
    private Long fileKey;

    @Schema(description = "ERP 결과값")
    private String erpResult;

    @Schema(description = "ERP 오류 메시지")
    private String erpError;

    @Schema(description = "생성자 GUID")
    private String createdBy;

    @Schema(description = "작성자명", example = "홍길동")
    private String writerName;

    @Schema(description = "사업장 ID", example = "OSE")
    private String officeId;

    @Schema(description = "생성 일시")
    private LocalDateTime createdAt;

    @Schema(description = "수정 일시")
    private LocalDateTime updatedAt;

}
