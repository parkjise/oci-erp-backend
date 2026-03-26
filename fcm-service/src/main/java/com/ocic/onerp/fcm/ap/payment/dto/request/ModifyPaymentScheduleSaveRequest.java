/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ModifyPaymentScheduleSaveRequest.java (fcm-service)
 * 설명        : 지급예정자료수정 저장 요청 DTO
 * 변경이력    :
 * - 2026.02.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.payment.dto.request;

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
@Schema(description = "지급예정자료수정 저장 요청 DTO")
public class ModifyPaymentScheduleSaveRequest {

  @Valid
  @NotEmpty(message = "list: 필수 입력 항목입니다.")
  @Schema(description = "지급예정자료수정 목록")
  private List<ModifyPaymentScheduleSaveData> list;

}
