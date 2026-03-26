/*
 * 프로젝트 명  : ONERP
 * 파일 명     : VatCodeRegistData.java (fcm-service)
 * 설명        : 부가세코드 등록 데이터 DTO (필드 구성: VatCodeRegistListResponse와 동일)
 * 변경이력    :
 * - 2026.01.21 : 박지연 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "부가세코드 등록 데이터 DTO")
public class VatCodeRegistData {

    // ---------- 제어 필드 ----------

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "C")
    @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
    @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String rowStatus;

    // ---------- Key / 주요 필드 (VatCodeRegistListResponse와 동일 구성) ----------

    @Schema(description = "세금코드", example = "T001")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String taxCode;

    @Schema(description = "설명", example = "과세 10%")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String description;

    @Schema(description = "세율", example = "10")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String taxRate;

    @Schema(description = "카테고리1", example = "A")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String category1;

    @Schema(description = "카테고리2", example = "01")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String category2;

    @Schema(description = "카테고리3", example = "001")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String category3;

    @Schema(description = "카테고리4", example = "0001")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String category4;

    @Schema(description = "계정코드", example = "510000")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String accountCode;

    @Schema(description = "계정명(조회용)", example = "부가세예수금")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String accName;

    @Schema(description = "비고", example = "")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String remark;

    @Schema(description = "사업장ID", example = "1000")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String officeId;

    @Schema(description = "세금유형", example = "VAT")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String taxType;

    @Schema(description = "세금명", example = "부가세")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String taxName;

    @Schema(description = "불공제여부(Y/N)", example = "N")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String nonDeduct;

    @Schema(description = "관계사여부(Y/N)", example = "N")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String relCusYn;

    @Schema(description = "전자여부(Y/N)", example = "Y")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String elecYn;

    @Schema(description = "사용여부(Y/N)", example = "Y")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String useYn;

    // 화면에서 쓰는 수정 플래그가 있으면 같이 들고가도 됨(있다면)
    @Schema(description = "수정여부(Y/N)", example = "Y")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String modified;

    // ---------- 저장 공통 필드 (서비스에서 세팅) ----------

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
    public String getProgramId() {
        return (this.programId == null) ? "FCM-SERVICE" : this.programId;
    }
}
