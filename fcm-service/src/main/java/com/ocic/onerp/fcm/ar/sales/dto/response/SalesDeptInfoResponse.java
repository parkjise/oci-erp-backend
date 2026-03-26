/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesDeptInfoResponse.java (fcm-service)
 * 설명        : 영업부서 정보 응답 DTO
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
@Schema(description = "영업부서 정보 응답")
public class SalesDeptInfoResponse {

    @Schema(description = "사업장 ID")
    private String orgId;

    @Schema(description = "조직구분")
    private String dvs;

    @Schema(description = "귀속부서")
    private String pssnDept;

    @Schema(description = "귀속부서명")
    private String pssnDeptName;
}
