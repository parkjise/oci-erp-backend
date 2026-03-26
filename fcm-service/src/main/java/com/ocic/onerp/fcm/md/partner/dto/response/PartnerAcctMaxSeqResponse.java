/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctMaxSeqResponse.java (fcm-service)
 * 설명        : 거래처 계좌 등록 최대 순번 응답 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.response;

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
@Schema(description = "거래처 계좌 등록 최대 순번 응답 DTO")
public class PartnerAcctMaxSeqResponse {
  
  @Schema(description = "최대 순번", example = "5")
  private Integer seq;
}




