/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankAcctRegistSrchRequest.java (fcm-service)
 * 설명        : 은행계좌 등록 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 * - 2026.02.02 : BankAcnutRegist → BankAcctRegist 명칭 변경
 */
package com.ocic.onerp.fcm.md.other.dto.request;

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
@Schema(description = "은행계좌 등록 검색 요청 DTO")
public class BankAcctRegistSrchRequest {

  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;

  @Schema(description = "금융타입", example = "BANK")
  private String asBankType;

  @Schema(description = "은행코드", example = "001")
  private String asBankCode;

  @Schema(description = "계좌종류(일반/차입금/예적금)", example = "일반")
  private String asBkGubun;
}
