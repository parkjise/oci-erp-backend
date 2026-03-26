/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AutoPostCheckRequest.java (fcm-service)
 * 설명        : 모듈별 자동 Posting 여부 체크 요청 DTO
 * 변경이력    :
 * - 2026.03.20 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.com.closing.dto;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNull;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import io.swagger.v3.oas.annotations.media.Schema;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AutoPostCheckRequest {

  /** 회사코드 */
  @Schema(description = "사무소ID", example = "OSE")
  @StringTrimAndReplcEtyToNull
  private String officeId;

  /** 모듈 (AR, AP, GL, INV 등) */
  @Schema(description = "모듈", example = "AP")
  @StringTrimAndReplcEtyToNull
  private String module;

}
