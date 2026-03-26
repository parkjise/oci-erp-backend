/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesPersonOrgDvsResponse.java (fcm-service)
 * 설명        : 영업사원 조직 구분 응답 DTO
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
@Schema(description = "영업사원 조직 구분 응답")
public class SalesPersonOrgDvsResponse {

    @Schema(description = "영업 조직구분")
    private String salesDvs;

    @Schema(description = "영업 사업장 ID")
    private String salesOrgId;
}
