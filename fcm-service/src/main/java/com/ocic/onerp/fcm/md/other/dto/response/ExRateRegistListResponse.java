/*
 * 프로젝트 명  : ONERP
 * 파일 명     : ExRateRegistListResponse.java (fcm-service)
 * 설명        : 환율 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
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
@Schema(description = "환율 등록 목록 응답 DTO")
public class ExRateRegistListResponse {
  
  @Schema(description = "환율일자", example = "2025-01-01")
  @JsonFormat(pattern = "yyyy-MM-dd")
  private LocalDate curDate;
  
  @Schema(description = "통화", example = "USD")
  private String cur;
  
  @Schema(description = "환율", example = "1300.50")
  private BigDecimal exchg;
  
  @Schema(description = "환율", example = "1.00")
  private BigDecimal exchgIn;

  @Schema(description = "환율(달러기준)", example = "1.00")
  private BigDecimal antiUsd;

  @Schema(description = "환율변동", example = "0.50")
  private BigDecimal exchgChg;
  
  @Schema(description = "전신환매도율", example = "1305.00")
  private BigDecimal remitOutRate;
  
  @Schema(description = "전신환매입율", example = "1295.00")
  private BigDecimal remitInRate;
  
  @Schema(description = "현찰매도율", example = "1310.00")
  private BigDecimal cashOutRate;
  
  @Schema(description = "현찰매입율", example = "1290.00")
  private BigDecimal cashInRate;
  
  @Schema(description = "일람출금율", example = "1300.00")
  private BigDecimal viewRate;
  
  @Schema(description = "TC매도율", example = "1302.00")
  private BigDecimal tcOutRate;

  @Schema(description = "속성1", example = "")
  private String attribute1;

  @Schema(description = "속성2", example = "")
  private String attribute2;

  @Schema(description = "속성3", example = "")
  private String attribute3;

  @Schema(description = "속성4", example = "")
  private String attribute4;

  @Schema(description = "속성5", example = "")
  private String attribute5;

  @Schema(description = "속성6", example = "")
  private String attribute6;

  @Schema(description = "속성7", example = "")
  private String attribute7;

  @Schema(description = "속성8", example = "")
  private String attribute8;

  @Schema(description = "속성9", example = "")
  private String attribute9;

  @Schema(description = "속성10", example = "")
  private String attribute10;
}
