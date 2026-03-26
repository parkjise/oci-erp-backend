/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctCaldrManageRestdeSaveRequest.java (fcm-service)
 * 설명        : 회계달력 관리 휴일 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.12 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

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
@Schema(description = "회계달력 관리 휴일 저장 요청 DTO")
public class AcctCaldrManageRestdeSaveRequest {

  @Valid
  @NotEmpty(message = "list: 필수 입력 항목입니다.")
  @Schema(description = "휴일 목록")
  private List<AcctCaldrManageRestdeData> list;
}
