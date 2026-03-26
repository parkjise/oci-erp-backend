/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ARCodeRegistSaveRequest.java
 * 설명        : 코드등록 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.27 : TO-BE 생성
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
@Schema(description = "코드등록 저장 요청 DTO")
public class ARCodeRegistSaveRequest {

    @Schema(description = "저장할 코드 목록", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotEmpty(message = "저장할 데이터가 없습니다.")
    @Valid
    private List<ARCodeRegistData> data;
}

