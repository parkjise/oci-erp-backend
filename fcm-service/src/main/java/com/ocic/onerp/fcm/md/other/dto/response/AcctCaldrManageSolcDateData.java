/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageSolcDateData.java (fcm-service)
 * 설명        : 음력일자관리 응답 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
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
@EqualsAndHashCode(of = {"luncDate", "lmonYn"}, callSuper = false)
@Schema(description = "음력일자관리 응답 DTO")
public class AcctCaldrManageSolcDateData {

  /*
    2월 29일 처럼 윤달 관련 날짜가
    음력에는 존재하나 양력에 없는 년도의 경우,
    예외가 발생할 수 있으므로 문자열 그대로를 사용.
   */
  @Schema(description = "음력일자", example = "19901228")
  private String luncDate;

  @Schema(description = "윤달여부", example = "N")
  private String lmonYn;

  @Schema(description = "양력일자", example = "19910212")
  private String solcDate;

  public LocalDate getDateSolcDate() {
    if (this.solcDate == null) {
      return null;
    }
    return LocalDate.parse(this.solcDate, DateTimeFormatter.BASIC_ISO_DATE);
  }
}

