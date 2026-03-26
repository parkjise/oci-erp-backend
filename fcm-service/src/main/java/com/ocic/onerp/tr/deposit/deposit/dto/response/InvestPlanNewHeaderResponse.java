/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanNewHeaderResponse.java
 * 설명        : 투자계획수립 신규 헤더 정보 응답 DTO
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0 dw_4.insertrowend (L1033~1060)
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * 투자계획수립 신규 헤더 정보 응답 DTO
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "투자계획수립 신규 헤더 정보 응답 DTO")
public class InvestPlanNewHeaderResponse {

    @Schema(description = "시퀀스 생성 investId")
    private Long investId;

    @Schema(description = "오늘 날짜 (YYYYMMDD)")
    private String dateH;

    @Schema(description = "동일 날짜 내 작성번호")
    private String dateNum;
}
