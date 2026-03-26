/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrufManageTrvSaveData.java (fcm-service)
 * 설명        : 출장비 등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : (최초 작성) 박지연
 */

package com.ocic.onerp.fcm.md.other.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "출장비 등록 데이터 DTO")
public class PrufManageTrvSaveData {
    // ---------- 제어 필드 ----------

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
    @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String rowStatus;

    // ---------- Key / 필수 ----------

    @Schema(description = "출장비항목ID", example = "1001")
    private Long bizTripWageId;

    @Schema(description = "회사코드", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "officeId: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String officeId;

    // ---------- 항목/구분 ----------

    @Schema(description = "항목구분", example = "A", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "wageClass: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String wageClass;

    @Schema(description = "출장비항목", example = "MEAL", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "wageType: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String wageType;

    @Schema(description = "출장지역", example = "DOM", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "area: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String area;

    @Schema(description = "구분(직원구분)", example = "EMP", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "employeeType: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String employeeType;

    // ---------- 금액/통화 ----------

    @Schema(description = "통화", example = "KRW", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "currency: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String currency;

    @Schema(description = "기준금액", example = "50000", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "basicAmount: 필수 입력 항목입니다.")
    private BigDecimal basicAmount;

    @Schema(description = "지급옵션", example = "FIX", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "payType: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String payType;

    @Schema(description = "비고", example = "")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String remark;

    // ---------- 저장 공통 필드 (서비스에서 세팅) ----------

    @JsonIgnore
    @Schema(description = "최종변경자ID", example = "ADMIN")
    private String lastUpdatedBy;

    @JsonIgnore
    @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
    public LocalDateTime getLastUpdateDate() {
        return LocalDateTime.now();
    }

    @JsonIgnore
    @Schema(description = "작업자IP", example = "127.0.0.1")
    private String terminalId;

    @JsonIgnore
    @Schema(description = "프로그램ID", example = "FCM-SERVICE")
    private String programId = "FCM-SERVICE";

    @JsonIgnore
    public String getProgramId() {
        return (this.programId == null) ? "FCM-SERVICE" : this.programId;
    }
}