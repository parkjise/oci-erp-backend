///*
// * 프로젝트 명  : ONERP
// * 파일 명     : PurchaseVatInterfaceSaveData.java (fcm-service)
// * 설명        : 매입부가세 연동 사용내역 저장 데이터 DTO
// * 변경이력    :
// * - 2026.03.05 : 윤동수 (최초 작성)
// */
//package com.ocic.onerp.fcm.ap.evidence.dto.request;
//
//import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
//
//import com.fasterxml.jackson.annotation.JsonIgnore;
//import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
//
//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.NotNull;
//import jakarta.validation.constraints.Pattern;
//import java.math.BigDecimal;
//import java.time.LocalDateTime;
//import java.time.format.DateTimeFormatter;
//
//import lombok.AllArgsConstructor;
//import lombok.Getter;
//import lombok.NoArgsConstructor;
//import lombok.Setter;
//import lombok.ToString;
//
//import io.swagger.v3.oas.annotations.media.Schema;
//
//@Getter
//@Setter
//@ToString
//@NoArgsConstructor
//@AllArgsConstructor
//@Schema(description = "매입부가세 연동 사용내역 저장 데이터 DTO")
//public class PurchaseVatInterfaceSaveData {
//
//  @Schema(description = "invoiceLineId", example = "12345", requiredMode = Schema.RequiredMode.REQUIRED)
//  @NotNull(message = "invoiceLineId: 필수 입력 항목입니다.")
//  private BigDecimal invoiceLineId;
//
//  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
//  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
//  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
//  private String officeId;
//
//  @Schema(description = "사업장", example = "HO")
//  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
//  private String taxOrgId;
//
//  @Schema(description = "VAT계정코드", example = "11111")
//  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
//  private String relAccCode;
//
//  @Schema(description = "대변귀속부서", example = "111")
//  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
//  private String pssnDept;
//
//  @Schema(description = "비용계정코드", example = "11111")
//  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
//  private String relAccSubCode;
//
//  @Schema(description = "고정자산여부", example = "Y", requiredMode = Schema.RequiredMode.REQUIRED)
//  @NotBlank(message = "assetYn: Y/N 중 하나여야 합니다.")
//  @Pattern(regexp = "^([NY])$", message = "assetYn: Y/N 중 하나여야 합니다.")
//  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
//  private String assetYn;
//
//  @Schema(description = "자산종류", example = "2")
//  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
//  private String assetReason;
//
//  // ---------- 저장 공통 필드 ----------
//
//  @JsonIgnore
//  @Schema(description = "최종변경자ID", example = "ADMIN")
//  private String lastUpdatedBy;
//
//  @JsonIgnore
//  @Schema(description = "작업자IP", example = "127.0.0.1")
//  private String terminalId;
//
//  @JsonIgnore
//  @Schema(description = "최종변경일자", example = "2025-12-01 15:32:41")
//  public LocalDateTime getLastUpdateDate() {
//    return LocalDateTime.now();
//  }
//
//  @JsonIgnore
//  public String getBasicIsoDateStringLastUpdateDate() {
//    return this.getLastUpdateDate().format(DateTimeFormatter.BASIC_ISO_DATE);
//  }
//
//  @JsonIgnore
//  @Schema(description = "프로그램ID", example = "FCM-SERVICE")
//  public String getProgramId() {
//    return "FCM-SERVICE";
//  }
//
//  // ------------------------------
//
//}
