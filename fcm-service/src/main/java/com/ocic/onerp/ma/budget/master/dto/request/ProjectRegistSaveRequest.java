/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectRegistSaveRequest.java
 * 설명        : 프로젝트 등록 저장 요청 DTO
 * AS-IS      : ACAC108E0 (sbm_saveHeader)
 * 변경이력    :
 * - 2026.02.11 : TO-BE 생성
 */
package com.ocic.onerp.ma.budget.master.dto.request;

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
@Schema(description = "프로젝트 등록 저장 요청 DTO")
public class ProjectRegistSaveRequest {

    @Schema(description = "저장할 프로젝트 목록", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "저장할 데이터가 없습니다.")
    @Valid
    private List<ProjectRegistData> list;
}

