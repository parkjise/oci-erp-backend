/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupHderPK.java (fcm-service)
 * 설명        : 자동분개마스터셋업 PK DTO
 * 변경이력    :
 * - 2025.12.10 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

@Getter
@ToString
@AllArgsConstructor
@EqualsAndHashCode
@Schema(description = "자동분개마스터셋업 PK DTO")
public class AtmcJrnlzMastrSetupHderPK {

  @Schema(description = "모듈명", example = "UT")
  private final String applName;

  @Schema(description = "회계유형", example = "TEST")
  private final String accountingType;

  @Schema(description = "GL항목", example = "DEV")
  private final String glItem;
}
