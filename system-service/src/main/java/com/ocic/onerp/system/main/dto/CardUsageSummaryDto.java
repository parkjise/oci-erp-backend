/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CardUsageSummaryDto.java (system-service)
 * 설명        : 대시보드 카드 사용 현황 1건 (월 합계 + 최근 1건)
 * 변경이력    :
 * - 2026.03.25 : 최초 작성
 */
package com.ocic.onerp.system.main.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/** 카드 사용 현황 집계 1건 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CardUsageSummaryDto {

  /** 이번달(선택 월) 총 사용금액 */
  private Long approveAmount;

  /** 마지막 사용내역 사용처 */
  private String accName;

  /** 마지막 사용내역 일시(승인일자+시간 문자열) */
  private String recentDatetime;

  /** 마지막 사용내역 금액 */
  private Long recentApproveAmount;
}
