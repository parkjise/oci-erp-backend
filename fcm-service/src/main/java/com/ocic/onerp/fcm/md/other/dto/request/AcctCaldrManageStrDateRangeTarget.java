/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageStrDateRangeTarget.java (fcm-service)
 * 설명        : 회계달력 관리 날짜 범위 타겟 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import lombok.Getter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@ToString
@Schema(description = "회계달력 관리 문자열 날짜 범위 타겟 DTO")
public class AcctCaldrManageStrDateRangeTarget {

  @Schema(description = "포함 시작 시각")
  private final String fromDate;

  @Schema(description = "미포함 종료 시각")
  private final String toDate;

  public AcctCaldrManageStrDateRangeTarget(
      int year) {
    this.fromDate = String.format("%04d0101", year);
    this.toDate = String.format("%04d0101", year + 1);
  }
}
