/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ProjectPeriodResponse.java (fcm-service)
 * 설명        : 프로젝트 기간 정보 응답 DTO
 * 변경이력    :
 * - 2026.03.03 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.ap.evidence.dto.response;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProjectPeriodResponse {
  private LocalDate startDate;
  private LocalDate endDate;
}
