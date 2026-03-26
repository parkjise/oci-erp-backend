package com.ocic.onerp.fcm.md.other.dto.response;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "증빙관리등록 출장비 목록 응답 DTO")
public class PrufManageTrvListResponse {
    @Schema(description = "출장비임금ID")
    private Long bizTripWageId;

    @Schema(description = "사무소ID")
    private String officeId;

    @Schema(description = "임금구분")
    private String wageClass;

    @Schema(description = "임금유형")
    private String wageType;

    @Schema(description = "지역")
    private String area;

    @Schema(description = "직원유형")
    private String employeeType;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "기본금액")
    private BigDecimal basicAmount;

    @Schema(description = "지급유형")
    private String payType;

    @Schema(description = "비고")
    private String remark;
}