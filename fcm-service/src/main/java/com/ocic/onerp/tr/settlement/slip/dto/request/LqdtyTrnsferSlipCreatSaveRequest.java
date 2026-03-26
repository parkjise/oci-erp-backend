package com.ocic.onerp.tr.settlement.slip.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "유동성대체전표 생성 요청")
public class LqdtyTrnsferSlipCreatSaveRequest {
    
    @Schema(description = "선택된 전표 조정 항목 리스트")
    private List<LqdtyTrnsferSlipCreatAdjSaveRequest> adjList;

    @Schema(description = "사업장 ID", example = "HO")
    private String asOfficeId;

    @Schema(description = "배치 ID")
    private Long asBatchId;

    @Schema(description = "GL Date (YYYYMM)", example = "20231031")
    private String asYyyymm;

    @Schema(description = "사용자 ID", example = "admin")
    private String asUserId;
}
