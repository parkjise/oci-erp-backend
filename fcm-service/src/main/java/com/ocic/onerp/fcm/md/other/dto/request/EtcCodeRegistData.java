/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EtcCodeRegistData.java
 * 설명        : 기타코드등록 저장 데이터 DTO
 *              (EtcCodeRegistListResponse + rowStatus)
 * 변경이력    :
 * - 2026.01.21 : 박지연
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "기타코드등록 저장 데이터 DTO")
public class EtcCodeRegistData {

    // ======================
    // 제어 필드
    // ======================

    @Schema(
            description = "행 상태 (C: 생성, U: 수정, D: 삭제)",
            example = "C",
            requiredMode = Schema.RequiredMode.REQUIRED
    )
    @NotBlank(message = "rowStatus는 필수입니다.")
    @Pattern(regexp = "^([CUD])$", message = "rowStatus는 C/U/D 중 하나여야 합니다.")
    private String rowStatus;

    // ======================
    // EtcCodeRegistListResponse 동일 필드
    // ======================

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

    @Schema(description = "모듈", example = "GL")
    private String module;

    @Schema(description = "유형", example = "TAX")
    private String type;

    @Schema(description = "코드", example = "VAT10")
    private String code;

    @Schema(description = "코드명", example = "부가세10%")
    private String name1;

    @Schema(description = "코드설명", example = "일반 과세 10%")
    private String nameDesc;

    @Schema(description = "기본여부(Y/N)", example = "N")
    private String defaultYn;

    @Schema(description = "세그먼트1")
    private String segment1;

    @Schema(description = "세그먼트2")
    private String segment2;

    @Schema(description = "세그먼트3")
    private String segment3;

    @Schema(description = "세그먼트4")
    private String segment4;

    @Schema(description = "세그먼트5")
    private String segment5;

    @Schema(description = "세그먼트6")
    private String segment6;

    @Schema(description = "생성자")
    private String createdBy;

    @Schema(description = "생성일시")
    private String creationDate;

    @Schema(description = "사용자유형")
    private String userType;

    @Schema(description = "코드설명(보조)")
    private String codeDec;

    @Schema(description = "사용가능여부(Y/N)")
    private String enabledFlag;

    @Schema(description = "정렬순서")
    private String orderSeq;

    // ======================
    // 저장 공통 필드 (서비스에서 세팅)
    // ======================

    @JsonIgnore
    @Schema(description = "최종변경자ID")
    private String lastUpdatedBy;

    @JsonIgnore
    @Schema(description = "작업자IP")
    private String terminalId;

    @JsonIgnore
    @Schema(description = "프로그램ID")
    private String programId = "FCM-SERVICE";
}
