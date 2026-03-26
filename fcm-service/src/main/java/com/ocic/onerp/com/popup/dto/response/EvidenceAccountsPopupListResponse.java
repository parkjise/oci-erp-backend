/*
 * 프로젝트 명  : ONERP
 * 파일 명     : EvidenceAccountsPopupListResponse.java (fcm-service)
 * 설명        : 증빙 계정 조회 팝업 목록 응답 DTO
 * 변경이력    :
 * - 2026.02.20 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.popup.dto.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "증빙 계정 조회 팝업 목록 응답 DTO")
public class EvidenceAccountsPopupListResponse {

  @Schema(description = "ORD", example = "0000100002000024310414")
  private String ord;

  @Schema(description = "LVL", example = "3")
  private BigDecimal lvl;

  @Schema(description = "코드", example = "111111")
  private String code;

  @Schema(description = "이름", example = "용역비")
  private String name;

  @Schema(description = "분류여부", example = "N")
  private String summary;

  private String remarkYn;
  private String reasonYn;
  private String payEvidenceYn;
  private String pssnDeptYn;
  private String projectYn;
  private String orgYn;
  private String costCodeYn;
  private String itemGroupYn;
  private String userYn;
  private String attendeeYn;
  private String treatYn;
  private String nonDeductionYn;
  private String carnoYn;
}
