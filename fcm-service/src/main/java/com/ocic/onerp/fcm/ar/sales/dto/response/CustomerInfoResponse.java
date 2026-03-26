/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CustomerInfoResponse.java (fcm-service)
 * 설명        : 매출처 정보 응답 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출처 정보 응답")
public class CustomerInfoResponse {

    @Schema(description = "배송처 코드")
    private String shipCustno;

    @Schema(description = "사업자등록번호")
    private String regtno;

    @Schema(description = "배송처 주소")
    private String shipAddr;

    @Schema(description = "결제조건")
    private String term;

    @Schema(description = "채널코드")
    private String channel;

    @Schema(description = "채널명")
    private String channelName;

    @Schema(description = "부가세코드")
    private String vatCode;

    @Schema(description = "영업사원")
    private String salesMan;

    @Schema(description = "통화")
    private String currency;

    @Schema(description = "수금예정일 (YYYYMMDD)")
    private String dueDate;
}
