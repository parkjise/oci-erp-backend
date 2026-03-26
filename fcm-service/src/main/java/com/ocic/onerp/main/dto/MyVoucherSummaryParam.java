/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MyVoucherSummaryParam.java (fcm-service)
 * 설명        : 홈 나의 전표현황(결재 상태별 건수) 조회 파라미터
 */
package com.ocic.onerp.main.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class MyVoucherSummaryParam {

  /** 회계 전표 사업장 (ACACKSLPH.BLT_OFFICE_ID) */
  private final String officeId;

  /** 필터할 사용자 ID (ACACKSLPH.USER_ID). allUsers true 이면 미사용 */
  private final String userId;

  /** true 이면 사용자 조건 없이 사업장·기간만 적용 */
  private final boolean allUsers;
}
