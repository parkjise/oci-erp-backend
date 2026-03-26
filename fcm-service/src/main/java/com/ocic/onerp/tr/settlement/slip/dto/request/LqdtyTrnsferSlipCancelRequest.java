package com.ocic.onerp.tr.settlement.slip.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "유동성대체전표 취소 및 삭제 요청")
public class LqdtyTrnsferSlipCancelRequest {

    @Schema(description = "전표 헤더 ID 리스트")
    private List<Long> asAccSlpIdList;
}
