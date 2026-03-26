/*
 * 프로젝트 명  : ONERP
 * 파일 명     : InputSalesRegistSaveRequest.java (fcm-service)
 * 설명        : 입력매출 등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.14 :  (최초 작성)
 */
package com.ocic.onerp.fcm.ar.sales.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
@Schema(description = "입력매출 등록 저장 요청")
public class InputSalesRegistSaveRequest {

    @Valid
    @NotNull(message = "헤더 정보는 필수입니다")
    @Schema(description = "매출 헤더 정보", requiredMode = Schema.RequiredMode.REQUIRED)
    private InputSalesRegistHeaderRequest header;

    @Valid
    @Schema(description = "매출 상세 목록")
    private List<InputSalesRegistDetailRequest> detailList;
}
