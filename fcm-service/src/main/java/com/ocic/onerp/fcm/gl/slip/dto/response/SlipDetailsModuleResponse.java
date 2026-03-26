package com.ocic.onerp.fcm.gl.slip.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표 상세(모듈별) 조회 응답 DTO")
public class SlipDetailsModuleResponse {

    /** 계정코드 */
    @Schema(description = "계정코드")
    private String accCode;

    /** 계정명 */
    @Schema(description = "계정명")
    private String accName;

    /** 계정 */
    @Schema(description = "계정")
    private String accOutName4;

    /** 차변 */
    @Schema(description = "차변합계")
    private BigDecimal drAmt;

    /** 대변 */
    @Schema(description = "대변합계")
    private BigDecimal crAmt;

    /** 차이금액 */
    @Schema(description = "차이금액")
    private BigDecimal diff;

    /** 이체모듈 */
    @Schema(description = "이체모듈")
    private String slipTypeName;

    /** 기준통화 */
    @Schema(description = "기준통화")
    private String gCurr;

    /** 기준통화 소수점 자리수 */
    @Schema(description = "기준통화 소수점 자리수")
    private String gCurrDeci;

    /** 기준통화 포맷 */
    @Schema(description = "기준통화 포맷")
    private String gCurrFormat;

}
