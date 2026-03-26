/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctPdRegistListResponse.java (fcm-service)
 * 설명        : 회계기간 등록 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.15 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.other.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnore;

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
@Schema(description = "회계기간 등록 목록 응답 DTO")
public class AcctPdRegistListResponse {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String officeId;
  
  @Schema(description = "회계연도", example = "2025")
  private String accYear;
  
  @Schema(description = "기간순번", example = "0")
  private Integer periodNum;
  
  @Schema(description = "기간명", example = "2025-01")
  private String periodName;
  
  @Schema(description = "회계월도", example = "01")
  private String accMonth;

  // 시작일자. 20250101 -> 2025-01-01
  @JsonIgnore
  private String basicIsoDateF;

  // 종료일자. 20250131 -> 2025-01-31
  @JsonIgnore
  private String basicIsoDateT;
  
  @Schema(description = "결산여부", example = "N")
  private String adjustFlag;
  
  @Schema(description = "실제회계년도", example = "2025")
  private String realYear;
  
  @Schema(description = "실제월도", example = "01")
  private String realMth;
  
  @Schema(description = "분기", example = "1")
  private Integer quarter;
  
  @Schema(description = "반기", example = "1")
  private Integer halfYearly;

  // ------------------------------

  @Schema(description = "시작일자", example = "2025-01-01")
  public String getDateF() {
    if (this.basicIsoDateF == null) {
      return null;
    }
    return this.basicIsoDateF.substring(0, 4) + "-"
        + this.basicIsoDateF.substring(4, 6) + "-"
        + this.basicIsoDateF.substring(6, 8);
  }

  @Schema(description = "종료일자", example = "2025-01-31")
  public String getDateT() {
    if (this.basicIsoDateT == null) {
      return null;
    }
    return this.basicIsoDateT.substring(0, 4) + "-"
        + this.basicIsoDateT.substring(4, 6) + "-"
        + this.basicIsoDateT.substring(6, 8);
  }
}

