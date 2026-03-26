/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageCaldrListResponse.java (fcm-service)
 * 설명        : 회계달력 관리 달력 목록 응답 DTO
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
@Schema(description = "회계달력 관리 달력 목록 응답 DTO")
public class AcctCaldrManageCaldrListResponse {
  
  @Schema(description = "달력ID", example = "1")
  private Integer transCalendarId;

  @Schema(description = "일자", example = "2025-12-25")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate transDate;
  
  @Schema(description = "요일", example = "월")
  private String dayOfWeek;
  
  @Schema(description = "영업일여부", example = "Y")
  private String businessDayFlag;
  
  @Schema(description = "비고", example = "비고")
  private String remark;
}

