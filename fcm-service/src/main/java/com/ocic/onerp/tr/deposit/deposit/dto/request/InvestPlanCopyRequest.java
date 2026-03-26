/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanCopyRequest.java
 * 설명        : 투자계획수립 문서 복사 요청 DTO
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0 uo_cpy::clicked (L1399~1538)
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 투자계획수립 문서 복사 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "투자계획수립 문서 복사 요청")
public class InvestPlanCopyRequest {

    @Schema(description = "원본 투자계획 ID")
    private Long sourceInvestId;

    @Schema(description = "회사ID")
    private String officeId;
}
