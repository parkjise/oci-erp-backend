/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FrgnCurrRevaluEvaluationHeader.java (fcm-service)
 * 설명        : 외화평가 헤더 DTO (프로시저 내부 사용)
 * 변경이력    :
 * - 2025.12.03 : LeeSangChan (최초 작성)
 */
package com.ocic.onerp.fcm.gl.settlement.dto;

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
public class FrgnCurrRevaluEvaluationHeader {
  
  private Long frExEvalId;
  private String officeId;
  private String evaluationType;
  private String stdDate;
  private Long slpHeaderId;
  private Long revSlpHeaderId;
  private String description;
  private String createdBy;
  private String programId;
  private String terminalId;
}

