/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageRestdeListResponse.java (fcm-service)
 * 설명        : 회계달력 관리 휴일 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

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
@Schema(description = "회계달력 관리 휴일 목록 응답 DTO")
public class AcctCaldrManageRestdeListResponse {

  public static final String SOLAR_LUNAR_TYPE___SOLAR = "1";
  public static final String SOLAR_LUNAR_TYPE___LUNAR = "2";

  @Schema(description = "달력ID", example = "1")
  private Integer transCalendarId;

  @Schema(description = "휴무일", example = "2025-12-25")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate offDate;
  
  @Schema(description = "휴무일명", example = "성탄절")
  private String offDateName;

  /*
    2월 29일 처럼 윤달 관련 날짜가
    음력에는 존재하나 양력에 없는 년도의 경우,
    예외가 발생할 수 있으므로 문자열 그대로를 사용.
   */
  @Schema(description = "기초일", example = "2025-12-25")
  private String basicDate;
  
  @Schema(description = "기초양음력(1: 양력 / 2: 음력)", example = "1")
  private String solarLunarType;

  // ------------------------------

  public String getBasicDate() {
    if (basicDate == null) {
      return null;
    }
    return basicDate.substring(0, 10);
  }
}
