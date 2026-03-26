/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAScodeSaveRequest.java (fcm-service)
 * 설명        : 고정자산 세부분류 저장 요청 DTO
 * 변경이력    :
 * - 2026.01.21 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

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
@Schema(description = "고정자산 세부분류 저장 요청 DTO")
public class FAScodeSaveRequest {

  @Valid
  @NotEmpty(message = "list: 필수 입력 항목입니다.")
  @Schema(description = "고정자산 세부분류 목록")
  private List<FAScodeSaveData> list;

}
