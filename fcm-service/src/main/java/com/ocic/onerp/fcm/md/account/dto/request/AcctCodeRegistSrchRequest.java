/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcntCodeSrchRequest.java (fcm-service)
 * 설명        : 계정코드 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.08 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@Schema(description = "계정코드 등록 조회 요청 DTO")
public class AcctCodeRegistSrchRequest {

  @Schema(description = "회사코드", example = "OSE")
  private String asOfficeId;

  @Schema(description = "계정코드", example = "1000000")
  private String asAccCode;

  @Schema(description = "사용여부", example = "Y")
  private String asUseYn;

  @Schema(description = "실계정여부(팝업검색용. Y 전용 필터 혹은 전체 조회)", example = "Y")
  private String asAccActYn;

  @Schema(description = "지출결의 표시여부(팝업검색용. Y 전용 필터 혹은 전체 조회)", example = "Y")
  private String asCstPayYn;

  @Schema(description = "계정 LVL", example = "05")
  private String asAccLvl;

  @JsonIgnore
  private String exactAccCode;
}
