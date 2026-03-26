/*
 * 프로젝트 명  : ONERP
 * 파일 명     : DisposalOrgInfoResponse.java (fcm-service)
 * 설명        : 종사업장 정보 응답 DTO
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
@Schema(description = "종사업장 정보 응답")
public class DisposalOrgInfoResponse {

    @Schema(description = "부가세 귀속부서")
    private String defaultVatDept;

    @Schema(description = "부가세 귀속부서명")
    private String vatDeptName;

    @Schema(description = "라인 사업장 ID")
    private String lineOrgId;
}
