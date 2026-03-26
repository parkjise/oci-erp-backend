/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AcctMngCodeListResponse.java (fcm-service)
 * 설명        : 회계관리코드 등록 목록 응답 DTO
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
@Schema(description = "회계관리코드 등록 목록 응답 DTO")
public class AcctMngCodeListResponse {
  
  @Schema(description = "사무소ID")
  private String officeId;
  
  @Schema(description = "모듈")
  private String module;
  
  @Schema(description = "타입")
  private String type;
  
  @Schema(description = "코드")
  private String code;
  
  @Schema(description = "명칭1")
  private String name1;
  
  @Schema(description = "명칭설명")
  private String nameDesc;
  
  @Schema(description = "최종수정자")
  private String lastUpdatedBy;

  @Schema(description = "최종수정일시", example = "2025-12-01 15:32:41")
  @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
  private LocalDateTime lastUpdateDate;
}
