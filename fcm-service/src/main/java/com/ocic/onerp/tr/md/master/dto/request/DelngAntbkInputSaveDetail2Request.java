package com.ocic.onerp.tr.md.master.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "거래처계좌신고서입력 상세2 저장 요청")
public class DelngAntbkInputSaveDetail2Request {

    @Schema(description = "상세2 저장 목록")
    private List<DelngAntbkInputDetail2SaveRow> detail2List;
}
