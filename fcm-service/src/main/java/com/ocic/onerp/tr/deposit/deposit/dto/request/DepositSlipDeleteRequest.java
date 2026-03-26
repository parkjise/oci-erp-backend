/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DepositSlipDeleteRequest.java
 * 설명        : 입금전표 삭제 요청 DTO
 * AS-IS Ref   : PowerBuilder W_TR_BA203E0 ue_updateend → wf_delete_d_slip (L1296)
 * 변경이력    :
 * - 2026.03.10 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

/**
 * 입금전표 삭제 요청 DTO
 */
@Getter
@Setter
@ToString
@Schema(description = "입금전표 삭제 요청")
public class DepositSlipDeleteRequest {

    @NotNull
    @Schema(description = "예금 ID")
    private Long depositId;
}
