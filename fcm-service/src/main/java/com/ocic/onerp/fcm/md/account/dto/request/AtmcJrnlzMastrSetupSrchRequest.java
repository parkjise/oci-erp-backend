/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupSrchRequest.java (fcm-service)
 * 설명        : 자동분개마스터셋업 검색 요청 DTO
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import jakarta.validation.constraints.NotBlank;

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
@Schema(description = "자동분개마스터셋업 검색 요청 DTO")
public class AtmcJrnlzMastrSetupSrchRequest {
  
  @Schema(description = "사무소ID", example = "OSE")
  private String asOfficeId;
  
  @Schema(description = "모듈명", example = "AP")
  @NotBlank(message = "asApplName: 필수 입력 항목입니다.")
  private String asApplName;
  
  @Schema(description = "회계유형", example = "INVOICE")
  @NotBlank(message = "asAccountingType: 필수 입력 항목입니다.")
  private String asAccountingType;
  
  @Schema(description = "GL항목", example = "BTEXP")
  @NotBlank(message = "asGlItem: 필수 입력 항목입니다.")
  private String asGlItem;
}


