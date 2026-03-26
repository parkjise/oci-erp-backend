/*
 * 프로젝트 명  : ONERP
 * 파일 명     : AtmcJrnlzMastrSetupSaveRequest.java (fcm-service)
 * 설명        : 자동분개마스터셋업 저장 요청 DTO
 * 변경이력    :
 * - 2025.12.09 : 윤동수 (최초 작성)
 */
package com.ocic.onerp.fcm.md.account.dto.request;

import jakarta.validation.Valid;
import java.util.List;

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
@Schema(description = "자동분개마스터셋업 저장 요청 DTO")
public class AtmcJrnlzMastrSetupSaveRequest {

  @Valid
  @Schema(description = "자동분개마스터셋업 헤더 목록")
  private List<AtmcJrnlzMastrSetupHderData> headerList;

  @Valid
  @Schema(description = "자동분개마스터셋업 상세 목록")
  private List<AtmcJrnlzMastrSetupDetailData> detailList;
}


