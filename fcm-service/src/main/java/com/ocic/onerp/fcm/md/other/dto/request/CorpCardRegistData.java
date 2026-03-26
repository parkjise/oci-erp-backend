/*
 * 프로젝트 명  : ONERP
 * 파일 명     : CorpCardRegistData.java (fcm-service)
 * 설명        : 법인카드 등록 데이터 DTO
 * 변경이력    :
 * - 2026.01.13 : 박지연 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;
import com.ocic.onerp.fcm.validator.ISODate;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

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
@Schema(description = "법인카드 등록 데이터 DTO")
public class CorpCardRegistData {

    // ---------- 제어 필드 ----------

    @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "C", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
    @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
    private String rowStatus;

    // ---------- Key / 필수 ----------

    @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "officeId: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String officeId;

    @Schema(description = "카드번호", example = "0000-1111-2222-3333", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "cardNbr: 필수 입력 항목입니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String cardNbr;

    @Schema(description = "원카드번호(수정 시 비교용)", example = "0000-1111-2222-3333")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String oriCardNbr;

    // ---------- 카드 기본 정보 ----------

    @Schema(description = "소지자명", example = "홍길동")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String mbrName;

    @Schema(description = "카드사코드", example = "KB")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String cardCo;

    @Schema(description = "발급일자(yyyy-MM-dd)", example = "2025-01-01")
    @ISODate(message = "issueDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String issueDate;

    @Schema(description = "사용여부", example = "Y")
    @Pattern(regexp = "^([NY])$", message = "useYn: Y/N 중 하나여야 합니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String useYn;

    @Schema(description = "공용여부", example = "N")
    @Pattern(regexp = "^([NY])$", message = "commonYn: Y/N 중 하나여야 합니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String commonYn;

    // ---------- 소지자/만료/계정 ----------

    @Schema(description = "소지자(텍스트)", example = "홍길동")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String depositer;

    @Schema(description = "소지자ID(사번)", example = "E12345")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String depositerId;

    @Schema(description = "만료일자(yyyy-MM-dd)", example = "2026-12-31")
    @ISODate(message = "expirationDate: ISO-8601(yyyy-MM-dd) 형식이며, 올바른 날짜여야 합니다.")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String expirationDate;

    @Schema(description = "계정코드", example = "111010")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String accCode;

    @Schema(description = "코스트코드", example = "COST001")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String costCode;

    // ---------- 기타 ----------

    @Schema(description = "차량번호", example = "12가3456")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String carNo;

    @Schema(description = "조직ID", example = "ORG001")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String orgId;

    @Schema(description = "카드관리자 사번", example = "E99999")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String ctrlUser;

    @Schema(description = "카드회사(원천 컬럼)", example = "")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String cardCompany;

    @Schema(description = "유효기간(원천 컬럼)", example = "")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String validity;

    @Schema(description = "결제은행코드", example = "004")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String settingBank;

    @Schema(description = "결제계좌번호", example = "123-456-7890")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String settingAcctno;

    @Schema(description = "전화번호", example = "02-0000-0000")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String tel;

    @Schema(description = "이전카드번호", example = "")
    @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
    private String beforeCard;

    @Schema(description = "문서ID", example = "12345")
    private Long docId;

    @Schema(description = "EAT_KEY(첨부키)", example = "67890")
    private Long eatKey;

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
    @Schema(description = "프로그램ID", example = "FCM-SERVICE")
    public String getProgramId() {
        if (this.programId == null) {
            return "FCM-SERVICE";
        }
        return this.programId;
    }

    // ---------- 날짜 변환 헬퍼 ----------

    @JsonIgnore
    public LocalDate getDateIssueDate() {
        if (this.issueDate == null) {
            return null;
        }
        return LocalDate.parse(this.issueDate, DateTimeFormatter.ISO_LOCAL_DATE);
    }

    @JsonIgnore
    public LocalDate getDateExpirationDate() {
        if (this.expirationDate == null) {
            return null;
        }
        return LocalDate.parse(this.expirationDate, DateTimeFormatter.ISO_LOCAL_DATE);
    }
}
