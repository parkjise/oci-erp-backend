/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCnncPopupSrchRequest.java (fcm-service)
 * 설명        : 부가세 연결 팝업 검색 요청 DTO
 * 변경이력    :
 * - 2026.01.27 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.ap.expense.popup.dto.request;

import java.math.BigDecimal;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "부가세 연결 팝업 검색 요청")
public class VatCnncPopupSrchRequest {

    @Schema(description = "사업장 ID", example = "1000")
    private String officeId;

    @Schema(description = "일자", example = "20240101")
    private String mkDate;

    @Schema(description = "금액", example = "10000")
    private BigDecimal amount;

    @Schema(description = "부가세 조직 ID")
    private String taxOrgId;

    @Schema(description = "거래처 번호")
    private String custNo;

    @Schema(description = "거래처 명")
    private String custName;
}
