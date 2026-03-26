package com.ocic.onerp.fcm.ap.expense.popup.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "지출결의 복사 응답 DTO")
public class ExpenseCopyPopupResponse {

    @Schema(description = "복사 결과 상태 (OK: 성공)")
    private String ok;

    @Schema(description = "신규 생성된 승인 전표 일자")
    private String mkDatePayCertf;

    @Schema(description = "신규 생성된 승인 전표 일련번호")
    private Integer serPayCertf;

    @Schema(description = "신규 생성된 승인 전표 작성부서")
    private String mkDeptPayCertf;
}
