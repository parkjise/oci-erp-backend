/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CompanyUserDetailSaveRequest.java (system-service)
 * 설명        : 회사사용자 상세 저장 요청 DTO (배치 저장)
 * 변경이력    :
 * - 2025.11.24 : ckkim (최초작성)
 */
package com.ocic.onerp.system.org.companyuser.dto.request;

import java.util.List;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;
import com.ocic.onerp.system.org.companyuser.dto.CompanyUserDetailDto;

@Getter
@Setter
@Schema(description = "회사사용자 상세 저장 요청 DTO")
public class CompanyUserDetailSaveRequest {
  @NotEmpty(message = "회사사용자 상세 목록은 필수입니다.")
  @Valid
  @Schema(description = "회사사용자 상세 목록", required = true)
  private List<CompanyUserDetailDto> detailList;
}

