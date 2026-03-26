/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MtlTranTypeRequest.java (fcm-service)
 * 설명        : 수불 트랜잭션 유형 조회 요청 DTO (공통)
 * 변경이력    :
 * - 2026.01.29 : LeeSangChan (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "수불 트랜잭션 유형 조회 요청")
public class MtlTranTypeRequest {

    @Schema(description = "회사 코드", example = "OSE")
    private String officeId;

    @Schema(description = "액션 ID", example = "%")
    private String asActionId;

    @Schema(description = "소스 유형 ID", example = "all")
    private String asSourceTypeId;

    @Schema(description = "사용 유형", example = "%")
    private String useType;
}
