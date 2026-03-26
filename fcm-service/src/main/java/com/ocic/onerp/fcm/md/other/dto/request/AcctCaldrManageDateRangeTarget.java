/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageDateRangeTarget.java (fcm-service)
 * 설명        : 회계달력 관리 날짜 범위 타겟 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import java.time.LocalDate;
import java.time.Month;

import lombok.Getter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@ToString
@Schema(description = "회계달력 관리 날짜 범위 타겟 DTO")
public class AcctCaldrManageDateRangeTarget {

  @Schema(description = "달력ID")
  private final String transCalendarId;

  @Schema(description = "포함 시작 시각")
  private final LocalDate fromDate;

  @Schema(description = "미포함 종료 시각")
  private final LocalDate toDate;

  public AcctCaldrManageDateRangeTarget(
      String transCalendarId,
      LocalDate fromDate) {
    this.transCalendarId = transCalendarId;
    this.fromDate = fromDate;
    this.toDate = LocalDate
        .of(this.fromDate.getYear(), Month.JANUARY, 1)
        .plusYears(1L);
  }
}
