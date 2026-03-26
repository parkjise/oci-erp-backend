package com.ocic.onerp.tr.settlement.slip.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "유동성대체전표 취소 목록 조회 응답")
public class LqdtyTrnsferSlipCancelListResponse {
    
    @Schema(description = "선택 여부")
    private String chk;
    
    @Schema(description = "전표 헤더 ID")
    private Long slpHeaderId;
    
    @Schema(description = "전표 번호")
    private String slpNumber;
    
    @Schema(description = "건수")
    private Integer cnt;
    
    @Schema(description = "대표 차입금 번호")
    private String masterNumber;
}
