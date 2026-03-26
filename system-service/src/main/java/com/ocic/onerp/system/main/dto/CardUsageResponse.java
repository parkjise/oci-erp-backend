/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CardUsageResponse.java (system-service)
 * 설명        : 대시보드 카드 사용 현황 조회 응답 (dma_cardUsage)
 * 변경이력    :
 * - 2026.03.25 : 최초 작성
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 카드 사용 현황 조회 응답 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CardUsageResponse {

  @JsonProperty("dma_cardUsage")
  private CardUsageSummaryDto dmaCardUsage;
}
