/*
 * 프로젝트 명  : ONERP
 * 파일 명     : LoanScheduleCreateSaveRequest.java (fcm-service)
 * 설명        : 차입금 상세일정 저장 요청 DTO
 * 변경이력    :
 * - 2026.03.13 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.tr.borrowing.borrowing.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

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
@Schema(description = "차입금 상세일정 저장 요청 DTO")
public class LoanScheduleCreateSaveRequest {

  @Valid
  @NotEmpty(message = "list: 필수 입력 항목입니다.")
  @Schema(description = "차입금 상세일정 저장 데이터 목록")
  private List<LoanScheduleCreateSaveData> list;

}
