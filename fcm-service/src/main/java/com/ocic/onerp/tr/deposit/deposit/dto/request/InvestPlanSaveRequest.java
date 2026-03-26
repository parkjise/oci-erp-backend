/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InvestPlanSaveRequest.java
 * 설명        : 투자계획수립 저장 요청 DTO (헤더 + 상세 통합)
 * AS-IS Ref   : PowerBuilder W_TR_BA201E0 ue_save (L424)
 * 변경이력    :
 * - 2026.03.05 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import java.util.List;

import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanDetailResponse;
import com.ocic.onerp.tr.deposit.deposit.dto.response.InvestPlanHeaderResponse;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 투자계획수립 저장 요청 DTO (헤더 + 상세 통합)
 */
@Getter
@Setter
@ToString
@Schema(description = "투자계획수립 저장 요청")
public class InvestPlanSaveRequest {

    @Valid
    @Schema(description = "헤더 목록")
    private List<InvestPlanHeaderResponse> headers;

    @Valid
    @Schema(description = "상세 목록")
    private List<InvestPlanDetailResponse> details;
}
