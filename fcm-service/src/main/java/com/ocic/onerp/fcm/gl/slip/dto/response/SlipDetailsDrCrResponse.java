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
@Schema(description = "전표 상세 차대불일치 조회 응답 DTO")
public class SlipDetailsDrCrResponse {
    /** 전표 ID */
    @Schema(description = "전표 ID")
    private String slpHeaderId;

    /** 회계일자 */
    @Schema(description = "회계일자")
    private String bltDateAckSlp;

    /** 귀속부서 */
    @Schema(description = "귀속부서")
    private String bltDeptAckSlp;

    /** 일련번호 */
    @Schema(description = "일련번호")
    private String serAckSlp;

    /** 전표번호 */
    @Schema(description = "전표번호")
    private String glNumber;

    /** 차변 */
    @Schema(description = "차변")
    private BigDecimal drSum;

    /** 대변 */
    @Schema(description = "대변")
    private BigDecimal crSum;

    /** 이체모듈 */
    @Schema(description = "이체모듈")
    private String slipType;

    /** 이체원천 */
    @Schema(description = "이체원천")
    private String slipExptnSrc;

    /** 이체 Key */
    @Schema(description = "이체 Key")
    private String sourceKey;

    /** 이체모듈명 */
    @Schema(description = "이체모듈명")
    private String slipTypeName;

    /** 이체원천명 */
    @Schema(description = "이체원천명")
    private String slipExptnSrcName;

    /** 전기여부 */
    @Schema(description = "전기여부")
    private String exptnTgt;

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
