/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostHderRequest.java (fcm-service)
 * 설명        : 전표 전기 헤더 요청 DTO
 * 변경이력    :
 * - 2025.12.02 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.slip.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "전표 전기 헤더 요청 DTO")
public class SlipPostHderRequest {

  @Schema(description = "회계전표ID", example = "")
  private String slpHeaderId;

  @Schema(description = "승인자", example = "")
  private String ackPer;

  @Schema(description = "전기여부 (Y: 전기, N: 미전기)", example = "Y")
  private String exptnTgt;

  @Schema(description = "전기일자", example = "2025-12-02")
  private String reference2;

  @Schema(description = "전기취소일자", example = "")
  private String reference4;

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U")
  private String rowStatus;

  @Schema(description = "최종 수정자", example = "SYSTEM")
  private String lastUpdatedBy;

  @Schema(description = "프로그램 ID", example = "FCM-SERVICE")
  private String programId;

  @Schema(description = "터미널 ID", example = "LOCAL")
  private String terminalId;
}

