/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceSaveRequest.java (system-service)
 * 설명        : 사업장 저장 요청 DTO (배치 저장)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplace.dto.request;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import com.ocic.onerp.system.org.workplace.dto.WorkplaceDto;

@Getter
@Setter
@Schema(description = "사업장 저장 요청 DTO")
public class WorkplaceSaveRequest {
  @NotEmpty(message = "사업장 목록은 필수입니다.")
  @Valid
  @Schema(description = "사업장 목록", required = true)
  private List<WorkplaceDto> workplaceList;
}

