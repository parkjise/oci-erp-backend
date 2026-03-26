/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ApprovalSlipCancelRequest.java (system-service)
 * 설명        : 전표(GL) 승인 취소 요청 DTO (공통 결재 API용)
 * 변경이력    :
 * - 2025.02.03 : 공통 결재 API용 추가
 */
package com.ocic.onerp.system.approve.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표(GL) 승인 취소 요청 DTO")
public class ApprovalCancelRequest {

  @NotBlank(message = "결재문서ID(DOC_ID)는 필수입니다.")
  @Schema(description = "결재문서ID(DOC_ID)", example = "")
  private String docId;

  //@NotBlank(message = "대표사무소는 필수입니다.")
  @Schema(description = "대표사무소", example = "OSE")
  private String office;

  @NotBlank(message = "테이블는 필수입니다.")
  @Schema(description = "회계전표ID", example = "")
  private String asTable;

  @NotBlank(message = "조건는 필수입니다.")
  @Schema(description = "조건", example = "")
  private String asWhereColumn;

  @NotBlank(message = "값은 필수입니다.")
  @Schema(description = "값", example = "")
  private String asWhereValue;

}
