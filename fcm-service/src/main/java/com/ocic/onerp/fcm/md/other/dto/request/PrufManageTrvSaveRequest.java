/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PrufManageTrvSaveRequest.java (fcm-service)
 * 설명        : 출장비 등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.19 : (최초 작성)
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
@Schema(description = "증빙관리 등록 저장 요청 DTO")
public class PrufManageTrvSaveRequest {

    @Valid
    @NotEmpty
    @Schema(description = "법인카드 저장 대상 목록")
    private List<PrufManageTrvSaveData> data;
}