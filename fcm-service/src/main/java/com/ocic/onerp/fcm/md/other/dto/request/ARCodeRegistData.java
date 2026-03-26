/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistData.java
 * 설명        : 코드등록 저장 데이터 DTO
 *              (ARCodeRegistDetailResponse + rowStatus)
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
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
@Schema(description = "코드등록 저장 데이터 DTO")
public class ARCodeRegistData {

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
    // ARCodeRegistDetailResponse 동일 필드
    // ======================

    @Schema(description = "사업장ID", example = "OSE")
    private String officeId;

    @Schema(description = "타입, 부모코드", example = "ACCDMG")
    private String type;

    @Schema(description = "코드", example = "01")
    private String code;

    @Schema(description = "코드명1", example = "계정손상1")
    private String name1;

    @Schema(description = "코드약명", example = "ACCDMG01")
    private String nameAbbrv;

    @Schema(description = "사용여부", example = "Y")
    private String enabledFlag;

    @Schema(description = "추가컬럼1")
    private String segment1;

    @Schema(description = "추가컬럼2")
    private String segment2;

    @Schema(description = "추가컬럼3")
    private String segment3;

    @Schema(description = "추가컬럼4")
    private String segment4;

    @Schema(description = "수정자타입 A : Admin, U : User", example = "A")
    private String userType;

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

