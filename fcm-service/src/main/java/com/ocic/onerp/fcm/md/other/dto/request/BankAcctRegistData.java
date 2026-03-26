/*
 * 프로젝트 명  : ONERP
 * 파일 명     : BankAcctRegistData.java (fcm-service)
 * 설명        : 은행계좌 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.16 : 윤동수 (최초 작성)
 * - 2026.02.02 : BankAcnutRegist → BankAcctRegist 명칭 변경
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import java.time.LocalDateTime;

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
@Schema(description = "은행계좌 등록 데이터 DTO")
public class BankAcctRegistData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D:삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;

  @Schema(description = "순번", example = "1")
  @Pattern(regexp = "^(\\d+)$", message = "seq: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String seq;

  @Schema(description = "은행코드", example = "001", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "bankCode: 필수 입력 항목입니다.")
  private String bankCode;

  @Schema(description = "은행명", example = "한국은행")
  private String bankName;

  @Schema(description = "지점명", example = "본점")
  private String bankRgnName;

  @Schema(description = "실계좌번호", example = "123-456-789")
  private String accNbrCode;

  @Schema(description = "계정코드", example = "1111111")
  private String accCode;

  @Schema(description = "선수금계정", example = "1111111")
  private String onacctAccCode;

  @Schema(description = "거래처", example = "00000")
  private String custNo;

  @Schema(description = "금융타입(BANK/LIFE INSU/FIRE INSU/STOCK FIRM)", example = "BANK")
  private String bankType;

  @Schema(description = "사업부", example = "HO")
  private String dvs;

  @Schema(description = "사업장", example = "HO")
  private String orgId;

  @Schema(description = "은행주소", example = "서울시 중구")
  private String bankAddr;

  @Schema(description = "TR 사용여부", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "trAccount: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String trAccount;

  @Schema(description = "예금시제표 표시여부", example = "Y")
  private String attribute10;

  @Schema(
      description = "계좌(약어) (화면: 계좌번호별칭)",
      example = "한국_본점_배당_KRW_0000",
      requiredMode = Schema.RequiredMode.REQUIRED
  )
  @NotBlank(message = "accNbr: 필수 입력 항목입니다.")
  private String accNbr;

  @Schema(description = "계좌약어 (화면: 계좌명)", example = "한국_본점_배당_KRW_0000")
  private String accNbrName;

  @Schema(description = "화폐단위", example = "KRW")
  @Length(max = 3, message = "currency: 최대 3자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String currency;

  @Schema(description = "계좌종류(일반/차입금/예적금)", example = "일반")
  private String bkGubun;

  @Schema(description = "수금 Default", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "receiptDefault: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String receiptDefault;

  @Schema(description = "지급 Default", example = "N")
  @Pattern(regexp = "^([NY])$", message = "paymentDefault: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String paymentDefault;

  @Schema(description = "사용여부", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "useYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String useYn;

  @Schema(description = "구계정코드", example = "1111111")
  private String oldAccCode;

  @Schema(description = "구계좌번호", example = "123-456-788")
  private String oldAcctNbr;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  private String programId = "FCM-SERVICE";

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    if (this.programId == null) {
      return "FCM-SERVICE";
    }
    return this.programId;
  }

  // ------------------------------

  @JsonIgnore
  public Long getLongSeq() {
    if (this.seq == null) {
      return null;
    }
    return Long.valueOf(this.seq);
  }
}
