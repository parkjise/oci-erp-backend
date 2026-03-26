/*
 * Project     : ONERP
 * File Name   : ErnCalcInputSearchRequest.java
 * Description : 수익률재계산 입력 - 목록 조회 요청 DTO
 * AS-IS Ref   : W_TR_BA204E0 (dw_s 검색 파라미터)
 * History     :
 * - 2026.03.19 : (최초 작성)
 */
package com.ocic.onerp.tr.deposit.deposit.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "수익률재계산 입력 - 목록 조회 요청")
public class ErnCalcInputSearchRequest {

    @Schema(description = "사업장 ID", requiredMode = Schema.RequiredMode.REQUIRED)
    private String officeId;

    @Schema(description = "금융기관 코드 (LIKE 패턴, bank_code_d 기준)")
    private String bankCode;

    @Schema(description = "상품구분 (LIKE 패턴)")
    private String bkGubun;

    @Schema(description = "날짜 Type: D=예치일, W=만기일", requiredMode = Schema.RequiredMode.REQUIRED)
    private String dateType;

    @Schema(description = "시작일 (YYYYMMDD)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String dateFr;

    @Schema(description = "종료일 (YYYYMMDD)", requiredMode = Schema.RequiredMode.REQUIRED)
    private String dateTo;
}
