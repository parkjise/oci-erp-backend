/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageSolcDateResponse.java (fcm-service)
 * 설명        : 회계달력 관리 음력일자 응답 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import lombok.AccessLevel;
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
@Schema(description = "회계달력 관리 음력일자 응답 DTO")
public class AcctCaldrManageSolcDateResponse {

  @JsonIgnore
  @Getter(AccessLevel.PRIVATE)
  private String stringSolcDate;

  @Schema(description = "양력일자", example = "2025-12-25")
  @JsonFormat(pattern = "yyyy-MM-dd")
  public LocalDate getSolcDate() {
    if (this.stringSolcDate == null) {
      return null;
    }
    return LocalDate.parse(this.stringSolcDate, DateTimeFormatter.BASIC_ISO_DATE);
  }
}

