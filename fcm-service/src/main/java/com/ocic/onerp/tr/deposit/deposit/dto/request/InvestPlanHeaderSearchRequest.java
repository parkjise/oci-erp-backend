/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanHeaderSearchRequest.java
 * 설명        : 투자계획수립 헤더 목록 조회 요청 DTO
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0 (d_tr_ba201e0_s.srd)
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 투자계획수립 헤더 목록 조회 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "투자계획수립 헤더 목록 조회 요청")
public class InvestPlanHeaderSearchRequest {

    @Schema(description = "회사ID")
    private String officeId;

    @Schema(description = "조회 시작일 (YYYYMMDD)")
    private String dateFr;

    @Schema(description = "조회 종료일 (YYYYMMDD)")
    private String dateTo;
}
