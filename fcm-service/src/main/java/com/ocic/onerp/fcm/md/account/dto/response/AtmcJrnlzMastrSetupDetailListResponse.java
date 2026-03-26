/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupDetailListResponse.java (fcm-service)
 * 설명        : 자동분개마스터셋업 상세 목록 응답 DTO
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;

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
@Schema(description = "자동분개마스터셋업 상세 목록 응답 DTO")
public class AtmcJrnlzMastrSetupDetailListResponse {
  
  @Schema(description = "사무소ID")
  private String officeId;
  
  @Schema(description = "모듈명")
  private String applName;
  
  @Schema(description = "회계유형")
  private String accountingType;
  
  @Schema(description = "GL항목")
  private String glItem;
  
  @Schema(description = "GL분류")
  private String glClass;
  
  @Schema(description = "계정코드")
  private String accountCode;
  
  @Schema(description = "거래처코드")
  private String cusCde;
  
  @Schema(description = "품목코드")
  private String itemCode;

  @Schema(description = "최종수정일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastUpdateDate;
  
  @Schema(description = "최종수정자")
  private String lastUpdatedBy;
}
