/*
 * 프로젝트 명  : ONERP
 * 파일 명     : MyVoucherStatRow.java (fcm-service)
 * 설명        : 나의 전표현황 집계 행 (CODE / NAME / CNT)
 */
package com.ocic.onerp.main.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class MyVoucherStatRow {

  /** T:전체, D:기안중, P:결재대기, C:완료 */
  private String code;

  private String name;

  private Long cnt;
}
