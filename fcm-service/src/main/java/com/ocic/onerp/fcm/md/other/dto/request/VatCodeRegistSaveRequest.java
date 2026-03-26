/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCodeRegistSaveRequest.java (fcm-service)
 * 설명        : 부가세코드 등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : 박지연 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "부가세코드 등록 저장 요청 DTO")
public class VatCodeRegistSaveRequest {

    @Valid
    @NotEmpty
    @Schema(description = "부가세코드 저장 대상 목록")
    private List<VatCodeRegistData> data;


}