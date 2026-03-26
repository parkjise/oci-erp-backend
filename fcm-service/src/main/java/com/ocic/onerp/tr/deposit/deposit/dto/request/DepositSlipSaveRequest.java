/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DepositSlipSaveRequest.java
 * 설명        : 입금전표 입력 수정 저장 요청 DTO (입금은행 관련 필드)
 * AS-IS Ref   : PowerBuilder W_TR_BA203E0 dw_1.updatestart (L774)
 * 변경이력    :
 * - 2026.03.09 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 입금전표 입력 수정 저장 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "입금전표 입력 수정 저장 요청")
public class DepositSlipSaveRequest {

    @Valid
    @Schema(description = "수정 항목 목록")
    private List<DepositItem> deposits;

    /**
     * 입금전표 수정 항목 (입금은행 관련 5개 필드 + 감사 필드)
     */
    @Getter
    @Setter
    @ToString
    @Schema(description = "입금전표 수정 항목")
    public static class DepositItem {

        @Schema(description = "행상태 (U)")
        private String rowStatus;

        @Schema(description = "예금 ID (PK)")
        private Long depositId;

        @Schema(description = "입금은행코드")
        private String bankCodeD;

        @Schema(description = "입금은행명")
        private String bankNameD;

        @Schema(description = "입금계좌번호")
        private String accNbrCodeD;

        @Schema(description = "입금계좌명")
        private String accNbrNameD;

        @Schema(description = "입금계정")
        private String accCodeD;

        @Schema(description = "첨부파일키")
        private Long eatKey;

        @Schema(description = "최종수정자")
        private String lastUpdatedBy;

        @Schema(description = "프로그램ID")
        private String programId;

        @Schema(description = "단말기ID")
        private String terminalId;
    }
}
