/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardInterfaceHistorySrchRequest.java (fcm-service)
 * 설명        : 법인카드 연동 사용 내역 검색 요청 DTO
 * 변경이력    :
 * - 2026.02.23 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.request;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Builder;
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
@Builder
@Schema(description = "법인카드 연동 사용 내역 검색 요청 DTO")
public class CorpCardHistorySrchRequest {

  @Schema(description = "헤더 ACCRD_APV_ID", example = "11111")
  private BigDecimal asAccrdApvId;

  @JsonIgnore
  private BigDecimal asAccrdApvLineId;

}
