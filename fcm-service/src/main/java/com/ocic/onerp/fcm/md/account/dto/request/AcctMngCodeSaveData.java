/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeSaveData.java (fcm-service)
 * 설명        : 회계관리코드 등록 데이터 DTO
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import com.ocic.onerp.common.util.StringTrimAndReplcEtyToNullDeserializer;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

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
@Schema(description = "회계관리코드 등록 데이터 DTO")
public class AcctMngCodeSaveData {

  @Schema(description = "행 상태 (C: 생성, U: 수정, D: 삭제)", example = "U", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "rowStatus: C/U/D 중 하나여야 합니다.")
  @Pattern(regexp = "^([CDU])$", message = "rowStatus: C/U/D 중 하나여야 합니다.")
  private String rowStatus;
  
  @Schema(description = "사무소ID", example = "OSE", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "officeId: 필수 입력 항목입니다.")
  private String officeId;

  @Schema(description = "모듈", example = "GL", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "module: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String module;
  
  @Schema(description = "타입", example = "ACCMNG", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "type: 필수 입력 항목입니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String type;
  
  @Schema(description = "코드", example = "CUST00", requiredMode = Schema.RequiredMode.REQUIRED)
  @NotBlank(message = "code: 필수 입력 항목입니다.")
  @Pattern(regexp = "^(\\D+\\d{2})$", message = "code: \\D+\\d{2} 형태여야 합니다.")
  @JsonDeserialize(using = StringTrimAndReplcEtyToNullDeserializer.class)
  private String code;
  
  @Schema(description = "명칭1")
  private String name1;
  
  @Schema(description = "명칭설명")
  private String nameDesc;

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
  public String getSegment4() {
    if (this.code == null) {
      return null;
    }
    int length = this.code.length();
    return this.code.substring(0, length - 2);
  }

  @JsonIgnore
  public String getSegment5() {
    if (this.code == null) {
      return null;
    }
    int length = this.code.length();
    return this.code.substring(length - 2);
  }
}
