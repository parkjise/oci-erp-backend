/**
 * 프로젝트 명 : ONERP
 * 파일 명 : ExpenseVatPopupSrchRequest.java
 * 설명 : 지출결의 부가세 팝업 조회 요청 DTO
 * 변경이력 :
 * - 2026.02.09 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "지출결의 부가세 팝업 조회 요청")
public class ExpenseVatPopupSrchRequest {

    @Schema(description = "사업장ID")
    private String mkOfficeId;

    @Schema(description = "지결부서")
    private String mkDeptPayCertf;

    @Schema(description = "지결일자")
    private String mkDatePayCertf;

    @Schema(description = "지결일련번호")
    private Integer serPayCertf;
}
