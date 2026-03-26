/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostSaveRequest.java (fcm-service)
 * 설명        : 전표 전기 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import java.util.List;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표 전기 저장 요청 DTO")
public class SlipPostSaveRequest {

  @Valid
  @NotNull
  @Schema(description = "전표 전기 헤더 목록")
  private List<SlipPostHderRequest> headers;

  @Valid
  @NotNull
  @Schema(description = "전표 전기 디테일 목록")
  private List<SlipPostDetailRequest> details;
}



