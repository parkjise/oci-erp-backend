/*
 * 프로젝트 명  : ONERP
 * 파일 명     : RoleMenuWinObjSaveRequest.java (system-service)
 * 설명        : 권한 메뉴 객체(버튼) 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.31 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.access.permission.dto.request;

import com.ocic.onerp.system.pgm.access.permission.dto.RoleMenuWinObjDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * 권한 메뉴 객체(버튼) 저장 요청 DTO
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "권한 메뉴 객체(버튼) 저장 요청 DTO")
public class RoleMenuWinObjSaveRequest {

    @Schema(description = "변경 사유", example = "버튼 권한 추가")
    @NotBlank(message = "변경 사유는 필수 입력 항목입니다.")
    private String description;

    @Schema(description = "저장할 버튼 목록")
    private List<RoleMenuWinObjDto> buttons;
}
