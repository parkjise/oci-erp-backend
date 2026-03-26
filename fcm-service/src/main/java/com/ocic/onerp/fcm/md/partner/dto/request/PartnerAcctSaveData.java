/*
 * 프로젝트 명  : ONERP
 * 파일 명     : PartnerAcctSaveData.java (fcm-service)
 * 설명        : 거래처 계좌 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.02 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.partner.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.hibernate.validator.constraints.Length;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
@Schema(description = "거래처 계좌 등록 데이터 DTO")
public class PartnerAcctSaveData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;
  
  @Schema(description = "거래처코드", example = "000001", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "custno: 필수 입력 항목입니다.")
  private String custno;
  
  @Schema(description = "순번", example = "Number", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "seq: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\d{1,5})$", message = "seq: 최대 5자리 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String seq;
  
  @Schema(description = "계좌번호", example = "110-123-456789")
  private String acctNbr;

  @Schema(description = "은행코드", example = "001")
  private String bankCode;
  
  @Schema(description = "Default 여부", example = "Y")
  @Pattern(regexp = "^([NY])$", message = "defaultYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String defaultYn;
  
  @Schema(description = "가상계좌 여부", example = "N")
  @Pattern(regexp = "^([NY])$", message = "virtualAcctYn: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String virtualAcctYn;
  
  @Schema(description = "예금주", example = "홍길동")
  private String depositor;
  
  @Schema(description = "입출금 구분 (1:입금, 2:출금)", example = "1")
  @Pattern(regexp = "^([12])$", message = "inoutType: 1/2 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String inoutType;
  
  @Schema(description = "비고", example = "")
  private String remark;
  
  @Schema(description = "Swift Code", example = "")
  private String swiftCode;
  
  @Schema(description = "화폐단위", example = "KRW")
  @Length(max = 3, message = "curr: 최대 3자리 문자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String curr;
  
  @Schema(description = "DOC ID", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "docId: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String docId;

  @Schema(description = "EAT KEY", example = "Number")
  @Pattern(regexp = "^(\\d+)$", message = "eatKey: 숫자여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String eatKey;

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
    return Long.parseLong(this.seq);
  }

  @JsonIgnore
  public Long getLongDocId() {
    if (this.docId == null) {
      return null;
    }
    return Long.parseLong(this.docId);
  }

  @JsonIgnore
  public Long getLongEatKey() {
    if (this.eatKey == null) {
      return null;
    }
    return Long.parseLong(this.eatKey);
  }
}




