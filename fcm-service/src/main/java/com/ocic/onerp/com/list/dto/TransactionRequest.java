/*
 * 프로젝트 명  : ONERP
 * 파일 명     : TransactionRequest.java (system-service)
 * 설명        : 거래 유형 관련 조회 요청 DTO (공통)
 * 변경이력    :
 * - 2025.11.25 : ckkim (최초작성)
 */
package com.ocic.onerp.com.list.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "거래 유형 관련 조회 요청 DTO")
public class TransactionRequest {
  @Schema(description = "사무실 ID", example = "OFFICE001")
  private String officeId;
  
  @Schema(description = "유형 그룹", example = "TYPE_GROUP001")
  private String typeGroup;
  
  @Schema(description = "거래 유형", example = "TR_TYPE001")
  private String trType;
  
  @Schema(description = "판매 유형", example = "SALE_TYPE001")
  private String saleType;
  
  @Schema(description = "주문 유형", example = "ORD_TYPE001")
  private String ordType;
  
  @Schema(description = "주문 종류", example = "ORD_KIND001")
  private String ordKind;
  
  @Schema(description = "통화", example = "USD")
  private String currency;
  
  @Schema(description = "T 액션 ID", example = "T_ACTION001")
  private String tActionId;
  
  @Schema(description = "T 소스 유형 ID", example = "T_SOURCE_TYPE001")
  private String tSourceTypeId;
  
  @Schema(description = "사용 유형", example = "USE_TYPE001")
  private String useType;
  
  @Schema(description = "사용 가능 여부", example = "Y")
  private String enabledFlag;
}

