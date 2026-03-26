/*
 * 프로젝트 명  : ONERP
 * 파일 명     : FAScodeSaveData.java (fcm-service)
 * 설명        : 고정자산 세부분류 저장 데이터 DTO
 * 변경이력    :
 * - 2026.01.22 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.fa.asset.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.math.BigDecimal;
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
@Schema(description = "고정자산 세부분류 저장 데이터 DTO")
public class FAScodeSaveData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;

  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String officeId;

  @Schema(description = "대분류", example = "A1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "lcode: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String lcode;

  @Schema(description = "세분류", example = "001")
  private String scode;

  @Schema(description = "세분류명", example = "제조20")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String scodeName;

  @Schema(description = "내용월수", example = "240", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "term: 필수 입력 항목입니다.")
  private BigDecimal term;

  @Schema(description = "세법내용월수", example = "240", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "term2: 필수 입력 항목입니다.")
  private BigDecimal term2;

  @Schema(description = "상각율", example = "0.025", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "accRate: 필수 입력 항목입니다.")
  private BigDecimal accRate;

  @Schema(description = "세법상각율", example = "0.025", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotNull(message = "taxRate: 필수 입력 항목입니다.")
  private BigDecimal taxRate;

  @Schema(description = "상각여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "deprnFlag: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "deprnFlag: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String deprnFlag;

  @Schema(description = "상각법 (1: 정액법, 2: 정률법)", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "deprnMethod: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([12])$", message = "deprnMethod: 1/2 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String deprnMethod;

  @Schema(description = "공정필수 여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "costCodeChk: 필수 입력 항목입니다.")
  @Pattern(regexp = "^([NY])$", message = "costCodeChk: Y/N 중 하나여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String costCodeChk;

  @Schema(description = "자산 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCode;

  @Schema(description = "상각비 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeS;

  @Schema(description = "상각누계액 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeG;

  @Schema(description = "손상차손 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeI;

  @Schema(description = "손상차손누계액 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeF;

  @Schema(description = "손상차손환입 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeR;

  @Schema(description = "처분이익 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeP;

  @Schema(description = "처분손실 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeL;

  @Schema(description = "폐기손실 계정", example = "1111111")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String accCodeQ;

  // ---------- 저장 공통 필드 ----------

  @JsonIgnore
  @Schema(description = "최종변경자ID", example = "ADMIN")
  private String lastUpdatedBy;

  @JsonIgnore
  @Schema(description = "작업자IP", example = "127.0.0.1")
  private String terminalId;

  @JsonIgnore
  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
  public LocalDateTime getLastUpdateDate() {
    return LocalDateTime.now();
  }

  @JsonIgnore
  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
  public String getProgramId() {
    return "FCM-SERVICE";
  }

  // ------------------------------

  @JsonIgnore
  private String scodeNameWithLcode;

  @JsonIgnore
  public String getScodeNameWithLcode() {
    if (this.scodeNameWithLcode != null) {
      return this.scodeNameWithLcode;
    }
    return this.scodeName;
  }

  @JsonIgnore
  public BigDecimal getYear() {
    if (this.term == null) {
      return null;
    }
    return this.term.divideToIntegralValue(new BigDecimal(12));
  }

  @JsonIgnore
  public BigDecimal getYear2() {
    if (this.term2 == null) {
      return null;
    }
    return this.term2.divideToIntegralValue(new BigDecimal(12));
  }


}
