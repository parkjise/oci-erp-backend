/*
 * 프로젝트 명  : ONERP
 * 파일 명     : SlipPostDetailRequest.java (fcm-service)
 * 설명        : 전표 전기 디테일 요청 DTO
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
@Schema(description = "전표 전기 디테일 요청 DTO")
public class SlipPostDetailRequest {

  @Schema(description = "전기여부 (Y: 전기, N: 미전기)", example = "Y")
  private String exptnTgt;

  @Schema(description = "회계전표ID", example = "")
  private String slpHeaderId;

  @Schema(description = "행 순번", example = "0")
  private Integer rowSeq;

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U")
  private String rowStatus;

  @Schema(description = "최종 수정자", example = "SYSTEM")
  private String lastUpdatedBy;

  @Schema(description = "프로그램 ID", example = "FCM-SERVICE")
  private String programId;

  @Schema(description = "터미널 ID", example = "LOCAL")
  private String terminalId;
}

