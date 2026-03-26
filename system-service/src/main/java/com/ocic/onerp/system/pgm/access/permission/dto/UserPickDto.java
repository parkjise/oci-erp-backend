package com.ocic.onerp.system.pgm.access.permission.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "사용자 추가를 위한 조회 결과 DTO")
public class UserPickDto {
    @Schema(description = "사원번호", example = "20230001")
    private String empCode;

    @Schema(description = "사원명", example = "홍길동")
    private String empName;

    @Schema(description = "부서명", example = "개발팀")
    private String deptName;
}
