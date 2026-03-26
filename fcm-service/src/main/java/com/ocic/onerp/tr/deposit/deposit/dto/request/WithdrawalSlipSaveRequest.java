/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WithdrawalSlipSaveRequest.java
 * 설명        : 출금전표 입력 수정 저장 요청 DTO (출금은행 관련 필드)
 * AS-IS Ref   : PowerBuilder W_TR_BA205E0 (update=yes 컬럼: BANK_CODE_D, BANK_NAME_D,
 *               ACC_NBR_CODE_D, ACC_NBR_NAME_D, ACC_CODE_D, EAT_KEY2)
 * 변경이력    :
 * - 2026.03.13 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 출금전표 입력 수정 저장 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "출금전표 입력 수정 저장 요청")
public class WithdrawalSlipSaveRequest {

    @Valid
    @Schema(description = "수정 항목 목록")
    private List<WithdrawalItem> deposits;

    /**
     * 출금전표 수정 항목 (출금은행 관련 5개 필드 + 첨부파일키 + 감사 필드)
     */
    @Getter
    @Setter
    @ToString
    @Schema(description = "출금전표 수정 항목")
    public static class WithdrawalItem {

        @Schema(description = "행상태 (U)")
        private String rowStatus;

        @Schema(description = "예금 ID (PK)")
        private Long depositId;

        @Schema(description = "출금은행코드")
        private String bankCodeD;

        @Schema(description = "출금은행명")
        private String bankNameD;

        @Schema(description = "출금계좌번호")
        private String accNbrCodeD;

        @Schema(description = "출금계좌명")
        private String accNbrNameD;

        @Schema(description = "출금계정")
        private String accCodeD;

        @Schema(description = "첨부파일키 (출금전표용, AS-IS eat_key2)")
        private Long eatKey2;

        @Schema(description = "최종수정자")
        private String lastUpdatedBy;

        @Schema(description = "프로그램ID")
        private String programId;

        @Schema(description = "단말기ID")
        private String terminalId;
    }
}
