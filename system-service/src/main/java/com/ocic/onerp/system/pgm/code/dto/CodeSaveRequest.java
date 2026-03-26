/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CodeSaveRequest.java (system-service)
 * 설명        : 공통코드 저장 요청 DTO (등록/수정/삭제)
 * 변경이력    :
 * - 2025.11.17 : ckkim (최초작성)
 */
package com.ocic.onerp.system.pgm.code.dto;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "공통코드 저장 요청 DTO")
public class CodeSaveRequest {
  @NotEmpty(message = "코드 목록은 필수입니다.")
  @Valid
  @Schema(description = "코드 목록", required = true)
  private List<CodeDto> codeList;
}

