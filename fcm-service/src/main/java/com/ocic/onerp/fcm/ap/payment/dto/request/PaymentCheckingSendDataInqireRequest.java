/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PaymentCheckingSendDataInqireRequest.java (fcm-service)
 * 설명        : 당좌송부용자료 조회 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.19 : 최초 작성
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "당좌송부용자료 조회 검색 요청 DTO")
public class PaymentCheckingSendDataInqireRequest {

    /** 조직 ID */
    @Schema(description = "조직 ID")
    @JsonProperty("AS_ORG_ID")
    private String AS_ORG_ID;

    /** 지급일자 From */
    @Schema(description = "지급일자 From")
    @JsonProperty("AS_DATE_FR")
    private String AS_DATE_FR;

    /** 지급일자 To */
    @Schema(description = "지급일자 To")
    @JsonProperty("AS_DATE_TO")
    private String AS_DATE_TO;

    /** 지급조건 */
    @Schema(description = "지급조건")
    @JsonProperty("AS_TERMS")
    private String AS_TERMS;

    /** 지급방법 */
    @Schema(description = "지급방법")
    @JsonProperty("AS_PAY_MTH")
    private String AS_PAY_MTH;

    /** 화폐단위 */
    @Schema(description = "화폐단위")
    @JsonProperty("AS_CURR")
    private String AS_CURR;
}

