/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SalesConfirmCreditListSrchRequest.java (fcm-service)
 * 설명        : 매출 확정 Credit 리스트 조회 요청 DTO
 * 변경이력    :
 * - 2026.01.28 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Schema(description = "매출 확정 Credit 리스트 조회 요청")
public class SalesConfirmCreditListSrchRequest {

    @Schema(description = "문서 ID (AS-IS: AS_DOC_ID)", example = "12345", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long asDocId;
}
