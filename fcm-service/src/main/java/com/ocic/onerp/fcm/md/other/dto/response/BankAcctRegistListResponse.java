/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankAcctRegistListResponse.java (fcm-service)
 * 설명        : 은행계좌 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 * - 2026.02.02 : BankAcnutRegist → BankAcctRegist 명칭 변경
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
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
@Schema(description = "은행계좌 등록 목록 응답 DTO")
public class BankAcctRegistListResponse {

  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;

  @Schema(description = "은행코드", example = "001")
  private String bankCode;

  @Schema(description = "순번", example = "1")
  private Integer seq;

  @Schema(description = "은행명", example = "한국은행")
  private String bankName;

  @Schema(description = "지점명", example = "본점")
  private String bankRgnName;

  @Schema(description = "계좌(약어) (화면: 계좌번호별칭)", example = "한국_본점_배당_KRW_0000")
  private String accNbr;

  @Schema(description = "계정코드", example = "1111111")
  private String accCode;

  @Schema(description = "계정명", example = "현금")
  private String accName;

  @Schema(description = "은행주소", example = "서울시 중구")
  private String bankAddr;

  @Schema(description = "TR 사용여부", example = "Y")
  private String trAccount;

  @Schema(description = "거래처", example = "00000")
  private String custNo;

  @Schema(description = "계좌약어 (화면: 계좌명)", example = "한국_본점_배당_KRW_0000")
  private String accNbrName;

  @Schema(description = "실계좌번호", example = "123-456-789")
  private String accNbrCode;

  @Schema(description = "화폐", example = "KRW")
  private String currency;

  @Schema(description = "계좌종류(일반/차입금/예적금)", example = "일반")
  private String bkGubun;

  @Schema(description = "수금Default", example = "Y")
  private String receiptDefault;

  @Schema(description = "지급Default", example = "N")
  private String paymentDefault;

  @Schema(description = "사용여부", example = "Y")
  private String useYn;

  @Schema(description = "금융타입(BANK/LIFE INSU/FIRE INSU/STOCK FIRM)", example = "BANK")
  private String bankType;

  @Schema(description = "사업부", example = "HO")
  private String dvs;

  @Schema(description = "사업장", example = "HO")
  private String orgId;

  @Schema(description = "구계정코드", example = "1111111")
  private String oldAccCode;

  @Schema(description = "구계좌번호", example = "123-456-788")
  private String oldAcctNbr;

  @Schema(description = "선수금계정", example = "1111111")
  private String onacctAccCode;

  @Schema(description = "선수금계정명", example = "선수금")
  private String onacctAccName;

  @Schema(description = "예금시제표 표시여부", example = "Y")
  private String attribute10;

  @Schema(description = "최대순번", example = "10")
  private Integer maxSeq;
}
