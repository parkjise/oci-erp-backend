/*
 * 프로젝트 명  : ONERP
 * 파일 명     : WorkplaceUserDetailSaveRequest.java (system-service)
 * 설명        : 사업장사용자 상세 저장 요청 DTO (배치 저장)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.workplaceuser.dto.request;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import com.ocic.onerp.system.org.workplaceuser.dto.WorkplaceUserDetailDto;

@Getter
@Setter
@Schema(description = "사업장사용자 상세 저장 요청 DTO")
public class WorkplaceUserDetailSaveRequest {
  @NotEmpty(message = "사업장사용자 상세 목록은 필수입니다.")
  @Valid
  @Schema(description = "사업장사용자 상세 목록", required = true)
  private List<WorkplaceUserDetailDto> detailList;
}

