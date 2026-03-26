/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceSaveRequest.java (fcm-service)
 * 설명        : 법인카드 연동 저장 요청 DTO
 * 변경이력    :
 * - 2026.02.11 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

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
@Schema(description = "법인카드 연동 저장 요청 DTO")
public class CorpCardInterfaceSaveRequest {

  @Valid
  @NotEmpty(message = "list: 필수 입력 항목입니다.")
  @Schema(description = "법인카드 연동 목록")
  private List<CorpCardInterfaceSaveData> list;

}
