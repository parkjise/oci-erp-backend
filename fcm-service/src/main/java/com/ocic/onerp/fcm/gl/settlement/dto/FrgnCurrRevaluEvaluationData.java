/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluEvaluationData.java (fcm-service)
 * 설명        : 외화평가 평가자료 DTO (프로시저 내부 사용)
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto;

import java.math.BigDecimal;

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
public class FrgnCurrRevaluEvaluationData {

  private String category;
  private Long invId;
  private String invNo;
  private String glDate;
  private String officeId;
  private String pssnDept;
  private String orgId;
  private String dvs;
  private String custno;
  private String mgmt2;
  private String accCde;
  private String curr;
  private BigDecimal exRate;
  private BigDecimal recAmtFr;
  private BigDecimal recAmtKr;
  private BigDecimal amtFr;
  private BigDecimal amtKr;
  private BigDecimal stdExRate;
  private Integer eCurrPre;
  private Integer eCurrConv;
  private String preYearLastDate;
  private BigDecimal preYearEx;
}

